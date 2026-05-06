function findPersonInfo(response){
     var aac001=response.aac001; 
     getOrgInfoByaac001(aac001,getOrgInfoByaac001Succ,null);
     getCardInfoByaac001(aac001,getCardInfoByaac001Succ,null);
   
}
function getCardInfoByaac001Succ(response){
   var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function getOrgInfoByaac001Succ(response){
   document.all.aae044.value=response.data.aae044;
   document.all.eab001.value=response.data.eab001;
   document.all.aaz001.value=response.data.aaz001;
}

function getOrgInf(){
var aaz001=document.all.aaz001.value;
getCardInfoByAaz001(aaz001,getCardInfoByAaz001Succ,null);
}
function  getCardInfoByAaz001Succ(response){
 var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function clear(){
   odin.reset();
}
function save(){
 odin.ext.getCmp('ab02').stopEditing();
 odin.getGridJsonData("ab02");   
 odin.submit(document.cardRegForm,saveInfoSuccess,null); 
}
function saveInfoSuccess(response){
  odin.alert("保存成功",doOther);
}
function getCardInfo(){
	var eac109=document.all.eac109.value;
	getCardInfoByEac109(eac109,getCardInfoByEac109Success,getCardInfoByEac109Fail,true,true);
}
function getCardInfoByEac109Success(response){
     var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			//ab02Data[i].data.aaz001=response.data[i].aaz001;
  	}  		
  	ab02Store.removeAll();
  	ab02Store.add(ab02Data);	
}
function getCardInfoByEac109Fail(response){
	odin.showErrorMessage(response);
}
function doOther(){
  odin.reset();
}
function query(){
}
function compute(){}

