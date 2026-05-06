function sendtax(){
	var aae002 = document.all.aae002.value;
	var grid = odin.getGridJsonData("ad10list");
	sendTax(aae002,grid,sendtaxSucc,null);
}

function sendtaxSucc(){
	alert("发送成功");
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
     	return false;
    }
}

function query(){
	var aaz001 = document.all.aaz001.value;
	var aae002 = document.all.aae002.value;
	if(aaz001 == null || aaz001 == ""){
		alert("请输入单位");
		return false;
	}
	getFinanceData(aaz001,aae002,getFinanceDataSucc,null);
}

function getFinanceDataSucc(response){
	var ad10Store = Ext.getCmp("ad10list").store;
	if (response.data != null && response.data !='') {
		var ad10Data = Array(response.data.length);
		for (var i = 0; i < response.data.length; i++) {
			ad10Data[i] = new Ext.data.Record({});
			ad10Data[i].data.check = true;
			ad10Data[i].data.ead001 = response.data[i].ead001;
			ad10Data[i].data.aae002 = response.data[i].aae002;
			ad10Data[i].data.aae140 = response.data[i].aae140;
			ad10Data[i].data.aaa121 = response.data[i].aaa121;
			ad10Data[i].data.aab033 = response.data[i].aab033;
			ad10Data[i].data.aae020 = response.data[i].aae020;
			ad10Data[i].data.aae022 = response.data[i].aae022;
			ad10Data[i].data.total = response.data[i].aae020 + response.data[i].aae022;
			ad10Data[i].data.ead168 = response.data[i].ead168;
			ad10Data[i].data.ead169 = response.data[i].ead169;
		}
		ad10Store.removeAll();
		ad10Store.add(ad10Data);
	}else{
		odin.alert('没有财务数据');
		ad10Store.removeAll();	
	}
}

function clear(){}

function compute(){}

function save(){}

function doOption(value, params, record,rowIndex,colIndex,ds){
    return '<a href="#" onclick="doReSend('+rowIndex+');">重发</a>';
}

function doReSend(rowIndex){
	var ead001 = Ext.getCmp('ad10list').store.getAt(rowIndex).get('ead001');
	resend(ead001,resendSucc,null);
}

function resendSucc(){
	alert("重发成功");
}

