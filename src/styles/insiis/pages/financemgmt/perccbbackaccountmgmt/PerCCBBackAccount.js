function getPerInfo(response){
	document.all.aac001.value = response.aac001;
	document.all.aac003.value = response.aac003;
	document.all.aae135.value = response.aae135;
	document.all.aae009.value = response.aac003;
	document.all.aae136.value = response.aae135;
	getPerCCBAccount(response.aac001, querySucc, null);
}

function clear(){
	odin.reset();
}

function compute(){};

function query(){
	var aac001 = document.all.aac001.value;
	getPerCCBAccount(aac001, querySucc, null);
}

function querySucc(response){
	if(response.data == null){	//该人员没有建行账户将人员账户ID设为0表示新增
		document.all.aaz304.value = "0";
		//document.all.aae009.value = "";
		document.all.aae010.value = "";
	}
	else{
		document.all.aaz304.value = response.data.aaz304;
		document.all.aae009.value = response.data.aae009;
		document.all.aae136.value = response.data.aae136;
		document.all.aae010.value = response.data.aae010;
	}
}

function save(){
	odin.submit(document.perccbBankAccountForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功！");
	odin.reset();
}

