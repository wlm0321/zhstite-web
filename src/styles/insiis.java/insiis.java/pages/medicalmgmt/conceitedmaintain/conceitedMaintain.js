Ext.onReady(function(){
	query2();		
});
function query2(){
	var oiDTO = {};
  	query(oiDTO,query2Success,null); 
}	
function query2Success(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz093=(response.data[i]).aaz093;
		grid1Data[i].data.aaa102=(response.data[i]).aaa102;
		grid1Data[i].data.aaa103=(response.data[i]).aaa103;
		grid1Data[i].data.aaa105=(response.data[i]).aaa105;
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}	

function doNew(){
	document.all.aaz093.value = "";
	document.all.aaa102.value = "";
	document.all.aaa103.value = "";
	document.all.aaa105.value = "";
	document.all.sxsj.disabled = true;
}

function doSave(){
	odin.submit(document.ConceitedMaintainForm,doSaveSuccess,null);
}

function doSaveSuccess(){
	alert("保存成功！");
	query2();
	document.all.sxsj.disabled = true;
}
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aaz093.value = ds.itemAt(rowIndex).get("aaz093");
	document.all.aaa102.value = ds.itemAt(rowIndex).get("aaa102");
	document.all.aaa103.value = ds.itemAt(rowIndex).get("aaa103");
	document.all.aaa105.value = ds.itemAt(rowIndex).get("aaa105");
	document.all.sxsj.disabled = false;
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function doEffective(){
	if(document.all.sxsj.value =="" || document.all.sxsj.value == null){
		alert("请输入生效时间！");
		document.all.sxsj.focus();
		return false;
	}
	odin.submit(document.ConceitedMaintainForm,doSaveSuccess,null);
}

