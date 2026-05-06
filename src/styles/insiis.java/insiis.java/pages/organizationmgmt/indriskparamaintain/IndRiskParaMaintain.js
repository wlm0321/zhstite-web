/////////查询///////////
function query(){
  search();
}
function search(){
 getIndRiskInfo(success,null);
}
function success(response){
  var ea05Store=Ext.getCmp("ea05").store;
  var ea05Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
	  	ea05Data[i]=new Ext.data.Record({});
	  	ea05Data[i].data.eaz092=response.data[i].eaz092;//参数ID
	  	ea05Data[i].data.aab022=response.data[i].aab022;//所属行业	
	  	ea05Data[i].data.aaa149=response.data[i].aaa149;//行业风险类别
	  	}       			
	  	ea05Store.removeAll();
	  	ea05Store.add(ea05Data);  	
}
function add(){
  odin.setSelectValue("aab022","");
  odin.setSelectValue("aaa149","");
  document.all.eaz092.value="0";
  getIndRiskInfo(success,null);
}
function clear(){
  odin.reset();
}
function doubleclick(grid,rowIndex){
 document.all.eaz092.value=grid.store.getAt(rowIndex).get('eaz092');
 odin.setSelectValue("aab022",grid.store.getAt(rowIndex).get('aab022'));
 odin.setSelectValue("aaa149",grid.store.getAt(rowIndex).get('aaa149'));
}
function save(){
 odin.submit(document.indRiskParaMaintainForm,Succ,null);
}
function Succ(){
odin.alert("保存成功",doOther);
}
function doOther(){
  odin.setSelectValue("aab022","");
  odin.setSelectValue("aaa149","");
  document.all.eaz092.value="0";
 getIndRiskInfo(success,null);
}
function compute(){}

