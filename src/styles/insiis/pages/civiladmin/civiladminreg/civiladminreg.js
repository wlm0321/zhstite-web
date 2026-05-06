function save(){
	var aac001 = document.all.aac001.value;
	if(aac001!=""&&aac001!=null){
		odin.submit(document.civilAdminRegForm,saveSuccess,null);
	}
}
function saveSuccess(response){
	odin.alert("保存成功",doOther);
}
function doOther(){
	odin.reset();
}
function clear(){
	odin.reset();
}
function checkRetrieAdminAudit(response){
	document.all.aac001.value = response.aac001;
}
function getEae020Info(){
	var akc021 = document.all.akc021.value;
	if(akc021=="51"||akc021=="52"||akc021=="53"||akc021=="54"){
		odin.setSelectValue("eae020","61");
	}else{
		odin.setSelectValue("eae020","62");
	}
}
	

