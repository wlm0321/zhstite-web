function clear(){}
function query(){}
function compute(){}
function save(){
	var aae008 = document.all.aae008.value;
	var aae002 = document.all.aae002.value;
	if(aae008==null || aae008==""){
		alert("请选择银行！");
		return false;
	}
	if(aae002==null || aae002==""){
		alert("请选择支付时间！");
		return false;
	}
	sendbank(aae008,aae002,saveSucc,saveFail)
}

function saveSucc(response){
	alert("支付完成！");
	odin.reset();
}

function saveFail(response){
	alert("支付失败！");
}

function queryBankInfo(){
	queryBankInfo2();
	queryBankInfo1();
}

function queryBankInfo1(){
	var aae008 = document.all.aae008.value;
	var aae002 = document.all.aae002.value;
	getBankInfoSum(aae008,aae002,getBankInfoSumSucess,null);
}

function queryBankInfo2(){
	var aae008 = document.all.aae008.value;
	var aae002 = document.all.aae002.value;
	odin.loadPageGridWithQueryParams("queryList",{aae008:aae008,aae002:aae002});
}
//
function getBankInfoSumSucess(response){
	document.all.sumpeople.value=response.data.sumpeople;
	document.all.summoney.value=response.data.summoney;
}

function aa(){
	
	odin.addGridRowData('queryList',{AAC001:'111',AAC003:'222',AAE135:'333',AAE008:'444',EAD052:'5555',EAZ049:'666',AAE010:'777',AAE009:'888',EAC046:'999',EAD057:'10101',EAD058:'1111'});
}


