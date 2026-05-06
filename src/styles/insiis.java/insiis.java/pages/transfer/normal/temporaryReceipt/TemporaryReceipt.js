
function setInfo(response){   
	document.all.aac003.value=response.aac003;
	document.all.aac002.value=response.aae135;
	document.all.aac001.value=response.eac001;
	odin.setSelectValue("aac004",response.aac004);
	//odin.setSelectValue("aae140",response.aae140);
	seleInfo(response.aac001,response.aae135,bestinfoSucc,null);
} 
function bestinfoSucc(response){
	document.all.aae270.value=response.data.aae270;
	document.all.aac003.value=response.data.aac003;
	document.all.aac002.value=response.data.aac002;
	document.all.aac001.value=response.data.aac001;
	odin.setSelectValue("aac004",response.data.aac004);
	odin.setSelectValue("aab301",response.data.aab299);
	odin.setSelectValue("aab299",response.data.aab301);
}
function changeaae036(){
	var aae=document.all.aae036f.value;
	document.all.aae036.value=aae.replace(/-/g,"");
}
function save(){
odin.submit(TemporaryReceiptForm,saveSucc,saveFail);
}
function saveSucc(response){
	alert(response.data);
}
function saveFail(){
	alert("保存失败");
}
function clear(){
odin.reset();
}
function query(){
} 
function compute(){
}

