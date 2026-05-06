function submitTransferAccounts(){
	
    var grid1 = Ext.getCmp('grid1').store;
    var orderNo1 = "'0'";
	var count = 0;
	var aggregateAmount = 0.0;
	for(var i = 0; i < grid1.getCount(); i++){
		if(grid1.getAt(i).get('check') == true){
			aggregateAmount = aggregateAmount + grid1.getAt(i).get('payAmount')
			count = count + 1;
			orderNo1 = orderNo1 + ",'" + grid1.getAt(i).get('orderNo') + "'";
			
		}
	}
	document.all.count.value = Math.round(count*100)/100;
	document.all.aggregateAmount.value = Math.round(aggregateAmount*100)/100;
	document.all.orderNo1.value = orderNo1;
	
	var info = "条数：" + count + "笔，金额：" + Math.round(aggregateAmount*100)/100 + "。是否确认发送？";
	if(count > 0){
		odin.confirm(info,function(btn){     
			if(btn=='ok') {
				odin.submit(document.all.TransferAccounts,succeed,null);
			}else{
				return false;
			}    
		},'提示');
		
	}else{
		alert("请先选择需要发送的记录");
	}
    
}

function query(){
	
	var dto = {};
		dto.beginDate = document.all.beginDate.value;
		dto.endDate = document.all.endDate.value;
		dto.username = document.all.username.value;
		dto.money = document.all.money.value;
		
	if(dto.beginDate != "" && dto.endDate != ""){
		queryTransferAccounts(dto,showGrid,null);
	}else{
		alert("开始时间和结束时间不能为空！");
	}
}

function showGrid(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.orderNo=(response.data[i]).orderNo;
		grid1Data[i].data.EAD001=(response.data[i]).ead001;
		grid1Data[i].data.payAccount=(response.data[i]).payAccount;
		grid1Data[i].data.payAccountName=(response.data[i]).payAccountName;
		grid1Data[i].data.recAccount=(response.data[i]).recAccount;
		grid1Data[i].data.recAccountName=(response.data[i]).recAccountName;
		grid1Data[i].data.orderNo=(response.data[i]).orderNo;
		grid1Data[i].data.recAccountOpenBank=(response.data[i]).recAccountOpenBank;
		if((response.data[i]).recBankType == "0"){
			grid1Data[i].data.recBankType = "本行";
		}else if((response.data[i]).recBankType == "1"){
			grid1Data[i].data.recBankType = "他行";
		}else{
			grid1Data[i].data.recBankType = "跨行快汇";
		}
		grid1Data[i].data.payAmount=(response.data[i]).payAmount;
		grid1Data[i].data.payUse=(response.data[i]).payUse;
		grid1Data[i].data.payRem=(response.data[i]).payRem;
		grid1Data[i].data.generatedTime=(response.data[i]).generatedTime;
		grid1Data[i].data.unionBankNo=(response.data[i]).unionBankNo;
		if((response.data[i]).tranMate == "0"){
			grid1Data[i].data.tranMate="个人用户";
		}else{
			grid1Data[i].data.tranMate="企业用户";
		}
		grid1Data[i].data.stateOfPayment = "待转账";
		grid1Data[i].data.transferTime=(response.data[i]).transferTime;
		grid1Data[i].data.batchNo=(response.data[i]).batchNo;
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function succeed(){
	alert("转账申请提交成功");
	query();
}

function checkBox(){
	var grid1 = Ext.getCmp('grid1').store;
	var count = 0;
	var aggregateAmount = 0.0;
	for(var i = 0; i < grid1.getCount(); i++){
		if(grid1.getAt(i).get('check') == true){
			aggregateAmount = aggregateAmount + grid1.getAt(i).get('payAmount')
			count = count + 1;
		}
	}
	document.all.count.value = Math.round(count*100)/100;
	document.all.aggregateAmount.value = Math.round(aggregateAmount*100)/100;
}

