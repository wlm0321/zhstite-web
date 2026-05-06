function getOrgFloatFee(){
  var aaz001 = document.all.aaz001.value;
  getFloatFeeByAaz001(aaz001,getFloatFeeSuccess,null);
}
function getFloatFeeSuccess(response){
   	 var ab04Store=Ext.getCmp("ab04").store;
	 var ab04Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
	  	ab04Data[i]=new Ext.data.Record({});
	  	ab04Data[i].data.eab020=response.data[i].eab020;//浮动费率ID
	  	ab04Data[i].data.aaz001=response.data[i].aaz001;//组织ID
	  	ab04Data[i].data.eab015=response.data[i].eab015;//浮动费率
	  	ab04Data[i].data.aae030=odin.Ajax.formatDate(response.data[i].aae030);//开始时间
	  	ab04Data[i].data.aae031=odin.Ajax.formatDate(response.data[i].aae031);//结束时间
	  	}       			
	  	ab04Store.removeAll();
	  	ab04Store.add(ab04Data);  	
}
function query(){
  getOrgFloatFee();
}
function fail(response){
odin.alert("未找到单位浮动费率参数信息");
document.all.flag.value="0";
}
function clear(){
   odin.reset();
}
function add(){
   document.all.flag.value="0";
   getOrgFloatFee();
}
function save(){
 var eab020=document.all.eab020.value;
 if(eab020==0){
  document.all.flag.value="0";
 }else{
  document.all.flag.value="1";
 }
 odin.submit(document.orgFloatFeeMaintainForm, Succ, null);
}
function Succ(){
 odin.alert("保存成功",doOther);
}
function doOther(){

 odin.reset();
 //getOrgFloatFeeInfo(getInfoSucc,fail);
}
function doubleclick(grid,rowIndex){
 document.all.eab020.value =grid.store.data.itemAt(rowIndex).get("eab020");
 document.all.aaz001.value =grid.store.data.itemAt(rowIndex).get("aaz001");
 document.all.eab015.value =grid.store.data.itemAt(rowIndex).get("eab015");
 document.all.aae030.value =grid.store.data.itemAt(rowIndex).get("aae030");
 document.all.aae031.value =grid.store.data.itemAt(rowIndex).get("aae031");
 var aaz001=document.all.aaz001.value;
 load(aaz001,success,null);
}
function success(response){
document.all.eab001.value=response.data.eab001;
document.all.aae044.value=response.data.aae044;
}
function compute(){}

