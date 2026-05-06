function query(){
	
	odin.submit(document.all.queryTheDetail,querySuccess,null);
	
}

function querySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.accountNo=(response.data[i]).accountNo;
		grid1Data[i].data.transferDate=(response.data[i]).spmTransferDate;
		grid1Data[i].data.transferFlowNo=(response.data[i]).transferFlowNo;
		grid1Data[i].data.subTranFlow=(response.data[i]).subTranFlow;
		grid1Data[i].data.currencyType=(response.data[i]).currencyType;
		if((response.data[i]).cashFlag == "1"){
			grid1Data[i].data.cashFlag="现钞";
		}else{
			grid1Data[i].data.cashFlag="现汇";
		}
		if((response.data[i]).loanFlag == "1"){
			grid1Data[i].data.loanFlag="借或表外收";
		}else{
			grid1Data[i].data.loanFlag="贷或表外付";
		}
		grid1Data[i].data.transferSum=(response.data[i]).transferSum;
		grid1Data[i].data.balance=(response.data[i]).balance;
		grid1Data[i].data.vouchersNo=(response.data[i]).vouchersNo;
		grid1Data[i].data.otherAccNo=(response.data[i]).otherAccNo;
		grid1Data[i].data.recAccountName=(response.data[i]).recAccountName;
		grid1Data[i].data.transferTime=(response.data[i]).transferTimeDate;
		grid1Data[i].data.tranChannel=(response.data[i]).tranChannel;
		grid1Data[i].data.remark=(response.data[i]).remark;
		grid1Data[i].data.remarkCode=(response.data[i]).remarkCode;

	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}

