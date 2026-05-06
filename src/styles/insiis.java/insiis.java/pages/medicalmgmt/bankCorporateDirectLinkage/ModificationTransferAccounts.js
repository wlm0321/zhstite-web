function modification(){
	
	odin.confirm("是否确认修改",function(btn){     
		if(btn=='ok') {
			
			odin.submit(document.all.ModificationTransferAccountsForm,succeed,null);
			
		}else{
			return false;
		}    
	},'提示');
}
function succeed(){
	alert("修改成功");
	query();
}
function query(){
	var dto = {};
		dto.beginDate = document.all.beginDate.value;
		dto.endDate = document.all.endDate.value;
		dto.username = document.all.username.value;
		dto.money = document.all.money.value;
		dto.stateOfPayment = "3";
		
	if(dto.beginDate != "" && dto.endDate != ""){
		queryTransferAccounts3(dto,showGrid,null);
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
		grid1Data[i].data.stateOfPayment = "转账失败";
		grid1Data[i].data.transferTime=(response.data[i]).transferTime;
		grid1Data[i].data.batchNo=(response.data[i]).batchNo;
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}
function paddingData(grid,rowIndex,event){
	
	var grid1 = Ext.getCmp('grid1').store;
	
	document.all.recAccount.value = grid1.getAt(rowIndex).get('recAccount');
	document.all.recAccountName.value = grid1.getAt(rowIndex).get('recAccountName');
	document.all.recAccountOpenBank.value = grid1.getAt(rowIndex).get('recAccountOpenBank');
	
	if(grid1.getAt(rowIndex).get('recBankType') == "本行"){
		odin.setSelectValue("recBankType","0");
	}else if(grid1.getAt(rowIndex).get('recBankType') == "他行"){
		odin.setSelectValue("recBankType","1");
	}else if(grid1.getAt(rowIndex).get('recBankType') == "跨行快汇"){
		odin.setSelectValue("recBankType","2");
	}
	
	document.all.unionBankNo.value = grid1.getAt(rowIndex).get('unionBankNo');
	document.all.orderNo.value = grid1.getAt(rowIndex).get('orderNo');
	
}

