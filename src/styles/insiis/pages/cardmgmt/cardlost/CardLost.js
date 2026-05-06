
var aac001;
function findPersonInfo(response){
var eac001=response.eac001;
 if(eac001!=""){
   getPersonInfo(eac001,findInfoSuccess,null); 
   aac001=response.aac001; 
   document.all.aac001.value=response.aac001;
   document.all.eac001.value=response.eac001;
 }
}
function findInfoSuccess(response){
document.all.aac003.value=response.data.aac003;
document.all.aaa029.value=response.data.aaa029;
document.all.aae135.value=response.data.aae135;
document.all.alc152.value=response.data.aac003;
document.all.eac058.value=response.data.aae135;
odin.setSelectValue('aac004',response.data.aac004);
odin.setSelectValue('aac005',response.data.aac005);
var birthdata=response.data.aac006.toString();
 if(response.data.aac006==""){
	   document.all.aac006_str.value="";
	}else{
	document.all.aac006_str.value=birthdata.substring(0,4)+"-"+birthdata.substring(4,6)+"-"+birthdata.substring(6,8);
	}
	document.all.aae005.value=response.data.aae005;
	document.all.alc049.value=response.data.aae005;
	document.all.aae006.value=response.data.aae006;
	var aac001=document.all.aac001.value;
	getCardInfo(aac001,getInfoSuccess,null);   
}
function getInfoSuccess(response){
document.all.eac051.value=response.data.eac051;
odin.setSelectValue('eac055',response.data.eac055);
odin.setSelectValue('eac054',response.data.eac054);
}
function clear(){
  odin.reset();
}
function save(){
  var aac001= document.all.aac001.value;
  odin.submit(document.cardLostForm,saveInfoSuccess,null); 
}
function saveInfoSuccess(){
  odin.alert("保存成功",doOther);
}
function doOther(){
	//odin.loadPageInTab("541a652b5cd0ae673e58078a93f588f3","/pages/cardmgmt/repaircard/OpenRepairCardAction.do?aac001="+aac001+"",true,"");
	odin.reset();
}
function query(){
}
function compute(){}

