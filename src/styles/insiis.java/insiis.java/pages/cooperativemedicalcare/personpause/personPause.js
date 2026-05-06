var canSave = false;
function query(){
	
}

function compute(){
	
}

  	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.eac178.value=data;
//	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}

function checkPersonInfo(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	document.all.eac001.value = record.eac001;
	var aac001=document.all.aac001.value;
	var eac177=document.all.eac177.value;
	checkPerson(aac001,eac177,checkPersonSuccess,checkPersonFail);
}

function checkPersonSuccess(response){
	canSave = true;
	var aac001 = document.all.aac001.value;
	getPersonInsurance(aac001,getPersonInsuranceSuccess,getPersonInsuranceFail);
}

function getPersonInsuranceSuccess(response){
	if(response.data != null && response.data == true){
		alert("该人员参加了职保");
	}
}

function getPersonInsuranceFail(response){
	
}


function checkPersonFail(response){
	odin.showErrorMessage(response);
}

function clear(){
	odin.reset();
}

 function checkaae035(){
 	var time = document.all.eac178.value;
 	var time1=time.replace(/\s|\-/g, "");//去掉所有空格及"-"
 	document.all.eac178.value=time1;
 }

function save(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ''){
		alert("请选择人员后再保存");
		return false;
	}
	if(canSave){
		 odin.submit(document.personPauseForm,saveSuccess,saveFail);
	}
}

function saveSuccess(response){
	alert('保存成功');	
    odin.reset();
}

function saveFail(response){
    odin.showErrorMessage(response);
    odin.reset();
}

function checkyuany(){
	var eac136 = document.all.eac136.value;
	if(eac136 !=null && eac136 == '06'){
	    odin.setDateReadOnly('eac179',false);
	}
}


