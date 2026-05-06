function getPerInfo(response){
	document.all.aac001.value = response.aac001;
	document.all.eac001.value = response.eac001;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	query();
}

function query(){
	var aae135 = document.all.aae135.value;
	var aae001 = document.all.aae001.value;
	if(aae135 == null && aae135 == ""){
		alert("请输入人员信息");
		return false;
	}
	if(aae001 == null && aae001 == ""){
		alert("请输入年度信息");
		return false;
	}
	getPoliceData(aae135, aae001, getSucc, null, true,true);
}

function getSucc(response){
	document.all.eaz089.value = response.data.eaz089;

	odin.setSelectValue('eac093', response.data.eac093);
	odin.setSelectValue('eac094', response.data.eac094);
	odin.setSelectValue('eac095', response.data.eac095);
	odin.setSelectValue('eac096', response.data.eac096);
	odin.setSelectValue('eac097', response.data.eac097);
	odin.setSelectValue('eac098', response.data.eac098);
	odin.setSelectValue('eac048', response.data.eac048);
	odin.setSelectValue('eab009', response.data.eab009);
	odin.setSelectValue('eaz076', response.data.eaz076);
	odin.setSelectValue('eaz077', response.data.eaz077);
	document.all.eaz088.value = response.data.eaz088;
	odin.setSelectValue('eaz079', response.data.eaz079);
	odin.setSelectValue('aaa156', response.data.aaa156);
}

function clear(){
	odin.reset();
}

function compute(){}

function save(){
	odin.submit(document.pertypealertapplyForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功");
	odin.reset();
}

