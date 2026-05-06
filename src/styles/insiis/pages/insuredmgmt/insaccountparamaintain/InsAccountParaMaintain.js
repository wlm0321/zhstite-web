function query(){
   search();
}
function search(){
  getInsAccInfo(getInsAccInfoSuccess,null);
}
function getInsAccInfoSuccess(response){
 	    var aa04Store=Ext.getCmp("aa04").store;
  		var aa04Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			aa04Data[i]=new Ext.data.Record({});
  			aa04Data[i].data.aae140=response.data[i].aae140;
  			aa04Data[i].data.eac086=response.data[i].eac086;
  			aa04Data[i].data.eac102=response.data[i].eac102;
  		}       			
  		aa04Store.removeAll();
  		aa04Store.add(aa04Data);  	
  		}	
function clear(){
  odin.reset();
}
function save(){
 odin.submit(document.insAccountParaMaintainForm, saveSucc, null);
}
function saveSucc(response){
 odin.alert("保存成功",doOther);
}
function doOther(response){
 odin.setSelectValue("aae140","");
 odin.setSelectValue("eac086","");
 document.all.eac102.value="";
 getInsAccInfo(getInsAccInfoSuccess,null);
}
function doubleclick(grid,rowIndex){
odin.setSelectValue("aae140",grid.store.data.itemAt(rowIndex).get("aae140"));
odin.setSelectValue("eac086",grid.store.data.itemAt(rowIndex).get("eac086"));
document.all.eac102.value =grid.store.data.itemAt(rowIndex).get("eac102");
}
function compute(){}

