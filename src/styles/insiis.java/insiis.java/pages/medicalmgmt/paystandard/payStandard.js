Ext.onReady(function(){
	query2();		
});
function query2(){
	var queryDTO = {};
  	query(queryDTO,doQuerySuccess,null); 
}	

function doQuerySuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.aaz156 = (response.data[i]).aaz156;
        grid1Data[i].data.akc021 = (response.data[i]).akc021;
		grid1Data[i].data.eae020 = (response.data[i]).eae020;
		grid1Data[i].data.aka043 = (response.data[i]).aka043;
		grid1Data[i].data.aka151 = (response.data[i]).aka151;
		grid1Data[i].data.eka013 = (response.data[i]).eka013;
		grid1Data[i].data.aka044 = (response.data[i]).aka044;
		grid1Data[i].data.aae030 = (response.data[i]).aae030;
		grid1Data[i].data.aae031 = (response.data[i]).aae031;
		grid1Data[i].data.aae013 = (response.data[i]).aae013;
	}
	grid1Store.removeAll();
  	grid1Store.add(grid1Data);
}

function doSave(){
	odin.submit(document.PayStandardForm,doSaveSuccess,null);
}

function doSaveSuccess(){
	alert("保存成功！");
	document.all.aaz156.value = "";
	odin.setSelectValue("akc021","");
	odin.setSelectValue("eae020","");
	odin.setSelectValue("aka044","");
	document.all.aka043.value = "";
	document.all.aka151.value = "";
	document.all.eka013.value = "";
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";
	document.all.flag.value= "1";
	query2();
}
function doNew(){
	document.all.aaz156.value = "";
	odin.setSelectValue("akc021","");
	odin.setSelectValue("eae020","");
	odin.setSelectValue("aka044","");
	document.all.aka043.value = "";
	document.all.aka151.value = "";
	document.all.eka013.value = "";
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";
	document.all.flag.value= "1";
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aaz156.value = ds.itemAt(rowIndex).get("aaz156");
	odin.setSelectValue("akc021",ds.itemAt(rowIndex).get("akc021"));
	odin.setSelectValue("eae020",ds.itemAt(rowIndex).get("eae020"));
	odin.setSelectValue("aka044",ds.itemAt(rowIndex).get("aka044"));
	document.all.aka043.value = ds.itemAt(rowIndex).get("aka043");
	document.all.aka151.value = ds.itemAt(rowIndex).get("aka151");
	document.all.eka013.value = ds.itemAt(rowIndex).get("eka013");
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");	
	document.all.flag.value= "2";
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

