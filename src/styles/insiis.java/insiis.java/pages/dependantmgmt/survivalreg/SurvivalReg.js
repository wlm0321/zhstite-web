//survivalRegForm


function doSelected(record){
	var aac001 = record.aac001;
	document.all.aac001.value = record.aac001;
	odin.setSelectValue("aac004",record.aac004);
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
	var aae001 = document.all.aae001.value;
	findPersonInfo(aac001,aae001,findPersonInfoSucc,null);
}


function findPersonInfoSucc(response){
	document.all.aae005.value=response.data.aae005;
	document.all.aae006.value=response.data.aae006;
	document.all.aae007.value=response.data.aae007;
	document.all.eae007.value=response.data.eae007;
	document.all.eae003.value=response.data.eae003;
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	document.all.aaz001.value=response.data.aaz001;
	document.all.aaz159.value=response.data.aaz159;
	
	
	odin.setSelectValue("eac049",response.data.eac049);
	
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.eaz049.value=response.data.eaz049;
	
	document.all.eac015.value=response.data.eac015;
	document.all.eac016.value=response.data.eac016;
}

function query(){
	
}

function save(){
	odin.submit(document.survivalRegForm,saveSucc,null);
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}

function clear(){
	
}

function compute(){
	
}

