function checkPersonInfo(record){
document.all.aac001.value=record.aac001;
document.all.aac003.value=record.aac003;
	getPersonhk(record.aac001,getPersonhksucc,null);
}
function getPersonhksucc(response){

	
	odin.setSelectValue('eac068',response.data);
}
function query(){
	
}
function clear(){
	
}
function compute(){
	
}
function save(){
	
		odin.submit(document.JblxAlterForm,doSuccess,null);
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}

