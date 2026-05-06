function save(){
	odin.submit(SignatureRegistrationForm,saveSucc,null);
}
function select1(response){
	document.all.eac001.value=response.eac001;
	document.all.aae135.value=response.aae135;
	document.all.aac003.value=response.aac003;
	document.all.aac001.value=response.aac001;
	odin.setSelectValue("aac004",response.aac004);
}
function changeeqz002(){
	var eqz002=document.all.eqz002f.value;
	document.all.eqz002.value=eqz002.replace(/-/g,"");
}
function saveSucc(response){
	alert("保存成功");
	odin.reset();
}
function compute(){
}
function query(){
}
function clear(){
odin.reset();
}

