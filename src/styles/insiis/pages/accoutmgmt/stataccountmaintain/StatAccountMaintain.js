function getAccInfo(response){
   var aac001=response.aac001;
   document.all.aac001.value=aac001;
   getPersonAccInfo(aac001,getPersonAccInfoSucc,null);   
}
function getPersonAccInfoSucc(response){
     var ic02Store=Ext.getCmp("ic02").store;
	 var ic02Data=new Array(response.data.length);
	 for(var i=0;i<response.data.length;i++){
	  	ic02Data[i]=new Ext.data.Record({});
	  	ic02Data[i].data.aaz117=response.data[i].aaz117;
	  	ic02Data[i].data.aaa119=response.data[i].aaa119;
	  	ic02Data[i].data.aac001=response.data[i].aac001;
	  	ic02Data[i].data.aae001=response.data[i].aae001;
	  	ic02Data[i].data.aic080=response.data[i].aic080;
	  	ic02Data[i].data.aic079=response.data[i].aic079;
	  	}       			
	  	ic02Store.removeAll();
	  	ic02Store.add(ic02Data);  	
}
function clear(){
odin.reset();
}
function save(){
 odin.submit(document.statAccountForm,saveSucc,null);
}
function saveSucc(){
  odin.alert("保存成功",doOther);
}
function doOther(){
  odin.reset();
}
function doubleclick(grid,rowIndex){
 document.all.aac001.value=grid.store.getAt(rowIndex).get('aac001');
 document.all.aaz117.value=grid.store.getAt(rowIndex).get('aaz117');
 odin.setSelectValue("aaa119",grid.store.getAt(rowIndex).get('aaa119'));
 document.all.aae001.value=grid.store.getAt(rowIndex).get('aae001');
 document.all.aic080.value=grid.store.getAt(rowIndex).get('aic080');
 document.all.aic079.value=grid.store.getAt(rowIndex).get('aic079');
}
function query(){}
function compute(){}

