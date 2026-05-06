function clear(){
	odin.reset();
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
	//alert(aae135+"\\"+aae001);
	getPoliceData(aae135, aae001, getSucc, null, true,true);
}

function getSucc(response){
	document.all.eaz089.value = response.data.eaz089;
	document.all.aac003.value = response.data.aac003;
	odin.setSelectValue('aac004', response.data.aac004);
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
	var eab009 = document.all.eab009_hidden.value; 
	var town_flag = document.all.town_flag.value;
	if(MDParam.param1 == "Town" && town_flag == "1" && eab009 != response.data.eab009){
	  	alert("人员不在您所管辖范围，您无权进行操作！");
		odin.reset();
	}
}

function compute(){}

function save(){
	odin.submit(document.townpertypealertForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功");
	odin.reset();
}

