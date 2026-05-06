    
function setInfo(response){   
	document.all.aac003.value=response.aac003;
	document.all.aac002.value=response.aae135;
	document.all.aac001.value=response.eac001;
	document.all.eac001.value=response.aac001;
	odin.setSelectValue("aac004",response.aac004);
	//odin.setSelectValue("aae140",response.aae140);
	bestinfo(response.aac001,bestinfoSucc,bestinfoFail);
} 
function bestinfoFail(response){
	alert("该人没有企业养老"); 
	odin.reset();	
}
function bestinfoSucc(response){
	if(response.data.aac010!=null&&response.data.aac010!=""&&response.data.aac010!="undefined")
	document.all.aac010.value=response.data.aac010;
}
function changeaae036(){
	var aae=document.all.aae036f.value;
	document.all.aae036.value=aae.replace(/-/g,"");
}
function save(){
odin.submit(IC89From,saveSucc,null);
}
function saveSucc(response){
	alert("保存成功");
}
function saveFail(response){
	alert(response.data);
	if(response.data=="该人没有企业养老")
	odin.reset();	
}
function clear(){
odin.reset();
}
function query(){
} 
function compute(){
}

