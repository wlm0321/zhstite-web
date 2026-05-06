function get(){
	var elc303 = document.all.elc303.value;
	var elc306 = document.all.elc306.value;
	getquery(elc303,elc306,dosucc,dofail);
}
function dosucc(response){
	var lc02ListStore=Ext.getCmp("lc02").store;
  	var lc02ListData=new Array(response.data.length);
  	for(var i=0;i<response.data.length;i++){
  		lc02ListData[i]=new Ext.data.Record({});
  		lc02ListData[i].data.elc303=response.data[i].elc303;//类型
  	    lc02ListData[i].data.elc304=response.data[i].elc304;//起始时间
  	    lc02ListData[i].data.elc305=response.data[i].elc305;//结束时间
  		lc02ListData[i].data.elc306=response.data[i].elc306;//内容
  		lc02ListData[i].data.elc307=response.data[i].elc307;//金额
  		lc02ListData[i].data.elc308=response.data[i].elc308;//序列号
  	}    
  	lc02ListStore.removeAll();   			
  	lc02ListStore.add(lc02ListData);  	
}
function dofail(response){
	alert("查询失败");
	odin.showErrorMessage(response);
	odin.reset();
}
function clear(){
	odin.reset();
}
function save(){
	odin.submit(injuryqueryfrom,succ,fail);
}
function succ(){
	alert("保存成功");
	odin.reset();
}
function fail(){
	alert("保存失败");
}
function doubleclick(){
		var grid = Ext.getCmp('lc02');
 		var response = grid.getSelectionModel().getSelections()[0];
		selectLc02(response.data.elc308,succs,null);
}
function succs(response){
	for(var i=0;i<response.data.length;i++){
		odin.setSelectValue('elc303',response.data[i].elc303);//
		odin.setSelectValue('elc306',response.data[i].elc306);//
		document.all.elc304.value=response.data[i].elc304;//
		document.all.elc305.value=response.data[i].elc305;//
		document.all.elc307.value=response.data[i].elc307;//
	}	
}

