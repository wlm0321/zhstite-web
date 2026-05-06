function checkPersonInfo(record){
document.all.aac001.value=record.aac001;
document.all.aac003.value=record.aac003;
	getPersonhk(record.aac001,getPersonhksucc,null);
}
function getPersonhksucc(response){

	
	odin.setSelectValue('aac013',response.data);
}
function query(){
	
}
function clear(){
	
}
function compute(){
	
}
function save(){
	
		odin.submit(document.ygxzchangeform,doSuccess,null);
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}

