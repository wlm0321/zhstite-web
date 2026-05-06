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
		grid1Data[i].data.eke029=(response.data[i])[0];
		grid1Data[i].data.eke030=(response.data[i])[1];
		grid1Data[i].data.aae030=(response.data[i])[2];
		grid1Data[i].data.aae031=(response.data[i])[3];
		grid1Data[i].data.aae100=(response.data[i])[4];
	}  		
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}	
function doDbClick_g1(grid,rowIndex,event){
	var ds=grid.store.data;
	var queryDTO ={};
	queryDTO.eke029 = ds.itemAt(rowIndex).get("eke029");
	queryInfo(queryDTO,queryInfoSuccess,null);
}
function queryInfoSuccess(response){
	var grid2Store=Ext.getCmp("grid2").store;
	var grid2Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid2Data[i]=new Ext.data.Record({});
		grid2Data[i].data.check = false;
		grid2Data[i].data.eke028 = (response.data[i]).eke028;
        grid2Data[i].data.eke029 = (response.data[i]).eke029;
        grid2Data[i].data.eke030 = (response.data[i]).eke030;
		grid2Data[i].data.eae020 = (response.data[i]).eae020;
		grid2Data[i].data.akc021 = (response.data[i]).akc021;
		grid2Data[i].data.aka130 = (response.data[i]).aka130;
		grid2Data[i].data.aae030 = (response.data[i]).aae030;
		grid2Data[i].data.aae031 = (response.data[i]).aae031;
		grid2Data[i].data.aae100 = (response.data[i]).aae100;
		grid2Data[i].data.aae013 = (response.data[i]).aae013;
	}
	grid2Store.removeAll();
  	grid2Store.add(grid2Data);
}
function doDbClick_g2(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.eke028.value = ds.itemAt(rowIndex).get("eke028");
	document.all.eke029.value = ds.itemAt(rowIndex).get("eke029");
	document.all.eke030.value = ds.itemAt(rowIndex).get("eke030");
	odin.setSelectValue("eae020",ds.itemAt(rowIndex).get("eae020"));
	odin.setSelectValue("akc021",ds.itemAt(rowIndex).get("akc021"));
	odin.setSelectValue("aka130",ds.itemAt(rowIndex).get("aka130"));
	odin.setSelectValue("aae100",ds.itemAt(rowIndex).get("aae100"));
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");	
	document.all.flag.value= "2";
}

function doNew(){
	document.all.eke028.value = "";
	odin.setSelectValue("eae020","");
	odin.setSelectValue("akc021","");
	odin.setSelectValue("aka130","");
	odin.setSelectValue("aae100","");
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";	
	document.all.flag.value= "1";
}
function doSave(){
	odin.submit(document.TreatAlgorithmMatchForm,doSaveSuccess,null);
}
function doSaveSuccess(){
	alert("保存成功！");
	document.all.eke028.value = "";
	odin.setSelectValue("eae020","");
	odin.setSelectValue("akc021","");
	odin.setSelectValue("aka130","");
	odin.setSelectValue("aae100","");
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";	
	document.all.flag.value= "1";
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
	if(obj.value<document.all.aae030.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

