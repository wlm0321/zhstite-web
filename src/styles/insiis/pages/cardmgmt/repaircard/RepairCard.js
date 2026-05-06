function findPersonInfo(response){
 var eac001=response.eac001;
 if(eac001!=""){
   getPersonInfo(eac001,findInfoSuccess,null);   
   document.all.aac001.value=response.aac001;
   document.all.eac001.value=response.eac001;
  }
}
function findInfoSuccess(response){
    document.all.aac003.value=response.data.aac003;
	document.all.aaa029.value=response.data.aaa029;
	document.all.aae135.value=response.data.aae135;
	odin.setSelectValue('aac004',response.data.aac004);
	odin.setSelectValue('aac005',response.data.aac005);
	var birthdata=response.data.aac006.toString();
    if(response.data.aac006==""){
	   document.all.aac006_str.value="";
	}else{
	document.all.aac006_str.value=birthdata.substring(0,4)+"-"+birthdata.substring(4,6)+"-"+birthdata.substring(6,8);
	}
	document.all.aae005.value=response.data.aae005;
	document.all.aae006.value=response.data.aae006;
	var aac001=document.all.aac001.value;
	getRepairCardInfo(aac001,getInfoSuccess,getInfoFail);  
}
function getInfoFail(response){
  odin.showErrorMessage(response);
  odin.reset();
}
function getInfoSuccess(response){
	document.all.eac051.value=response.data.eac051;
	odin.setSelectValue('eac055',response.data.eac055);
	odin.setSelectValue('eac054',response.data.eac054);
}
function save(){
   odin.submit(document.repairCardForm,saveInfoSuccess,null);
}
function saveInfoSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
   //odin.loadPageInTab("7378b3b414c2a9c13316b9e7a924f11f","/pages/cardmgmt/madecard/OpenMadeCardAction.do?aac001="+aac001+"",true,"");
   odin.reset();
}
function query(){}
function compute(){}
function clear() {}


function produce(){
	producecard();
}
	

