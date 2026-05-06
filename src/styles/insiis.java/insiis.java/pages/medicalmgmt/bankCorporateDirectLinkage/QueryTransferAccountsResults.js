function queryTransferAccountsResults(){
	
 	var grid1 = Ext.getCmp('grid1').store;
    var orderNo1 = "";
    var count = 0;
    var stu = 0;
	for(var i = 0; i < grid1.getCount(); i++){
		if(grid1.getAt(i).get('check') == true){
			
			if(i == grid1.getCount() - 1){
				orderNo1 = orderNo1 + grid1.getAt(i).get('batchNo');
			}else{
				orderNo1 = orderNo1 + grid1.getAt(i).get('batchNo') + ",";	
			}
			count++;
		}
		if(grid1.getAt(i).get('stateOfPayment') != "处理中"){
			stu = 1;
		}
	}
	
	document.all.orderNo1.value = orderNo1;
	
	if(count > 0){
		
		if(stu == 0){
			odin.submit(document.all.queryTransferAccountsResults,showGrid,null)
		}else{
			alert("只能查询转账状态为处理中的数据！");
		}
		
	}else{
		alert("请先选择需要发送的记录");
	}
}

var canSave = true;
var fileNameSim = "信息导出";
var sheetNameSim ="信息导出";
var querySQLSim = "";
function query(){
	
	var dto = {};
		dto.beginDate = document.all.beginDate.value;
		dto.endDate = document.all.endDate.value;
		dto.stateOfPayment = document.all.stateOfPayment.value;
		dto.username = "";
		dto.money = "";
		
	    querySQLSim="select  t.orderno 企业指令序号,t.payaccount 付款账号,t.payaccountname 付款户名,t.recaccount 收款账号,t.recaccountname 收款户名,t.recaccountopenbank 收款银行名称,decode(t.recbanktype,'0','本行','1','他行','跨行快汇') 收款银行类别,t.payamount 金额,t.payuse 付款用途,t.payrem 备注,t.unionbankno 对方联行号,decode(t.tranmate,'0','个人用户','企业用户') 转账对象,decode(t.stateofpayment,'0','转账成功','1','待转账','2','处理中','转账失账') 转账状态,t.transfertime 处理时间,t.batchno 批次号,t.generatedtime 生成时间,sbp_public.f_Get_Codeview('AAE117',a.aae117)  支付状态"
	    querySQLSim = querySQLSim +" from TRANSFER_DETAILS t join ad11 a on t.ead001 = a.ead001 Where 1=1  "; 
	  if(dto.stateOfPayment==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and t.stateOfPayment='"+dto.stateOfPayment+"'";
	  }
	  if(dto.beginDate==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and to_char(t.GENERATEDTIME,'yyyymmdd')>=to_char(to_date('"+dto.beginDate+"','yyyy-mm-dd'),'yyyymmdd')";
	  }
	  if(dto.endDate==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and to_char(t.GENERATEDTIME,'yyyymmdd')<=to_char(to_date('"+dto.endDate+"','yyyy-mm-dd'),'yyyymmdd')";
	  }
	  //odin.alert(querySQLSim);
		
	if(dto.beginDate != "" && dto.endDate != ""){
		queryTransferAccounts2(dto,showGrid,null);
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
		grid1Data[i].data.aae117=(response.data[i]).aae117;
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
		
		if((response.data[i]).stateOfPayment == "0"){
			grid1Data[i].data.stateOfPayment = "转账成功";
		}else if((response.data[i]).stateOfPayment == "1"){
			grid1Data[i].data.stateOfPayment = "待转账";
		}else if((response.data[i]).stateOfPayment == "2"){
			grid1Data[i].data.stateOfPayment = "处理中";
		}else if((response.data[i]).stateOfPayment == "3"){
			grid1Data[i].data.stateOfPayment = "转账失败";
		}
		
		grid1Data[i].data.transferTime=(response.data[i]).transferTime;
		grid1Data[i].data.batchNo=(response.data[i]).batchNo;
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

function sendBackRequest(){
	
	var grid1 = Ext.getCmp('grid1').store;
    var orderNoStr = "";
    var count = 0;
	for(var i = 0; i < grid1.getCount(); i++){
		if(grid1.getAt(i).get('check') == true){
			
			if(i == grid1.getCount() - 1){
				orderNoStr = orderNoStr + grid1.getAt(i).get('orderNo');
			}else{
				orderNoStr = orderNoStr + grid1.getAt(i).get('orderNo') + ",";	
			}
			count++;
		}
	}
	
	if(count > 0){
		
		sendBack(orderNoStr,sendBackSucceed,null);
		
	}else{
		alert("请先选择需要退回的数据");
	}
	
}

function sendBackSucceed(){
	
	alert("操作成功！");
	query();
}

function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	var i = 0;
	var sum = 0.00;
	var grid = odin.ext.getCmp('grid1');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += grid.store.getAt(j).get('payAmount');
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.count.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
	
}

function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}


