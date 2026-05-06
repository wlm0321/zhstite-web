function query(){
	
}

function clear(){
	odin.reset();
}

function compute(){
	
}

function checkPersonInfo(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003_1.value = record.aac003;
	document.all.aae135_1.value = record.aae135;
	
	

	var aac001 = document.all.aac001.value;
	OpinionNotInsuredPerson(aac001,OpinionNotInsuredPersonSuccess,OpinionNotInsuredPersonFail);
	
}
function OpinionNotInsuredPersonSuccess(response){
	if(response.data){
		var aac001 = document.all.aac001.value;
		getACN2(aac001,getACN2Sucsess,getACN2Fail);
	}
}

function OpinionNotInsuredPersonFail(response){
	odin.showErrorMessage(response);
	clear();
}

function getACN2Sucsess(response){
	if(response.data.aac001 == null || response.data.aac001 == ""){
		alert("该人员居民医保信息有误");
	}else{
		document.all.eaz088.value = response.data.eaz088;
		document.all.aae005.value = response.data.aae005;
		document.all.aae006.value = response.data.aae006;
		document.all.aae013.value = response.data.aae013;
		document.all.eac132.value = response.data.eac132;
		document.all.eac138.value = response.data.eac138;
		document.all.eac137.value = response.data.eac137;
		var aaa156=response.data.aaa156;
		var eac133=response.data.eac133;
		var eac134=response.data.eac134;
		var eac135=response.data.eac135;
		var eac130=response.data.eac130;
		var eac131=response.data.eac131;
		var eaz079=response.data.eaz079;
		var eac166=response.data.eac166;
		odin.setSelectValue("aaa156",aaa156);
		odin.setSelectValue("eac133",eac133);
		odin.setSelectValue("eac134",eac134);
		odin.setSelectValue("eac135",eac135);
		odin.setSelectValue("eac130",eac130);
		odin.setSelectValue("eac131",eac131);
		odin.setSelectValue("eaz079",eaz079);
		odin.setSelectValue("eac166",eac166);
		
		if(eac133 != null && eac133 !=""){
			odin.setSelectValue("eac1331",eac133);
		}
		if(eac134 != null && eac134 !=""){
			odin.setSelectValue("eac1341",eac134);
		}
		if(eac135 != null && eac135 !=""){
			odin.setSelectValue("eac1351",eac135);	
		}
		if(eac166 != null && eac166 !=""){	
			odin.setSelectValue("eac1661",eac166);
		}
	}
	
}

function getACN2Fail(response){
	odin.showErrorMessage(response);
	clear();
}

function save(){
	var aac001 = document.all.aac001.value;
	var eac1361 = document.all.eac1361.value;
	if(aac001 == null || aac001 == ""){
		alert("请选择人员");
		return false;
	}
	if(eac1361 == null || eac1361 == ""){
		alert("请选择操作");
		return false;
	}
	odin.submit(document.PersonNotInsuredPersonForm,saveSuccess,saveFail);
}

function saveSuccess(response){
	alert("保存成功");
	clear();
}

function saveFail(response){
	odin.showErrorMessage(response);
	clear();
}

