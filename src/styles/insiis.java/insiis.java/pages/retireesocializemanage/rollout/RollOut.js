function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	document.all.aac004.value = record.aac004;
	var aac001 = document.all.aac001.value;
	getEab009ByAac001(aac001,getEab009ByAac001Success,getEab009ByAac001Fail);
}

function getEab009ByAac001Success(response){
//	alert(response.data.length);
	if(response.data.length <= 3){
		odin.setSelectValue("eab009",response.data);
	}else{
		alert(response.data);
		odin.reset();
	}
}

function getEab009ByAac001Fail(response){
	odin.showErrorMessage(response);
}

function save(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		alert("请选择人员");
	}
	var eab0092 = document.all.eab0092.value;
	if(eab0092 == null || eab0092 == ""){
		alert("请选择转入镇街道");
	}
	odin.submit(document.rolloutForm,saveSuccess,saveFail);
}

function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}

function changeab009(){
	var eab0092 = document.all.eab0092.value;
	if(eab0092 == "99"){
		document.getElementById("aa").style.display="";
	}
	
	
}

