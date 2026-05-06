function query(){
   search();
}
function search(){
      getBlackListInfo(getBlackListInfoSuccess,null);    
}
function getBlackListInfoSuccess(response){
	    var aa08Store=Ext.getCmp("aa08").store;
  		var aa08Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			aa08Data[i]=new Ext.data.Record({});
  			aa08Data[i].data.eaz087=response.data[i].eaz087;//规则参数ID
  			aa08Data[i].data.aaa121=response.data[i].aaa121;//业务类型
  			aa08Data[i].data.aac050=response.data[i].aac050;//变更类型
  			aa08Data[i].data.eaz086=response.data[i].eaz086;//处理顺序号
  			aa08Data[i].data.eaz025=response.data[i].eaz025;//黑名单类型
  			aa08Data[i].data.eaz028=response.data[i].eaz028;//处理类型
  			aa08Data[i].data.eaz084=response.data[i].eaz084;//开始时间类型
  			aa08Data[i].data.eaz085=response.data[i].eaz085;//结束时间类型
  			aa08Data[i].data.eaz026=response.data[i].eaz026;//黑名单状态类型
  		}       			
  		aa08Store.removeAll();
  		aa08Store.add(aa08Data);  	
}
function clear(){
  odin.reset();
}
function save(){
odin.submit(document.blackListParaMaintainForm, saveSucc, null);
}
function saveSucc(response){
 odin.alert("保存成功",doOther);
}
function doOther(response){
  document.all.eaz087.value="0";
  odin.setSelectValue("aaa121","");
  odin.setSelectValue("aac050","");
  document.all.eaz086.value ="";
  odin.setSelectValue("eaz025","");
  odin.setSelectValue("eaz028","");
  odin.setSelectValue("eaz084","");
  odin.setSelectValue("eaz085","");
  odin.setSelectValue("eaz026","");
  getBlackListInfo(getBlackListInfoSuccess,null);   
}
function add(){
  document.all.eaz087.value="0";
  odin.setSelectValue("aaa121","");
  odin.setSelectValue("aac050","");
  document.all.eaz086.value ="";
  odin.setSelectValue("eaz025","");
  odin.setSelectValue("eaz028","");
  odin.setSelectValue("eaz084","");
  odin.setSelectValue("eaz085","");
  odin.setSelectValue("eaz026","");
  getBlackListInfo(getBlackListInfoSuccess,null);   
}
function doubleclick(grid,rowIndex){
  document.all.eaz087.value =grid.store.data.itemAt(rowIndex).get("eaz087");
  odin.setSelectValue("aaa121",grid.store.data.itemAt(rowIndex).get("aaa121"));
  odin.setSelectValue("aac050",grid.store.data.itemAt(rowIndex).get("aac050"));
  document.all.eaz086.value =grid.store.data.itemAt(rowIndex).get("eaz086");
  odin.setSelectValue("eaz025",grid.store.data.itemAt(rowIndex).get("eaz025"));
  odin.setSelectValue("eaz028",grid.store.data.itemAt(rowIndex).get("eaz028"));
  odin.setSelectValue("eaz084",grid.store.data.itemAt(rowIndex).get("eaz084"));
  odin.setSelectValue("eaz085",grid.store.data.itemAt(rowIndex).get("eaz085"));
  odin.setSelectValue("eaz026",grid.store.data.itemAt(rowIndex).get("eaz026"));
}
function compute(){}

