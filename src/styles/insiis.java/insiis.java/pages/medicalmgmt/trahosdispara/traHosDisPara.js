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
		grid1Data[i].data.check = false;
		grid1Data[i].data.eke028 = (response.data[i]).eke028;
        grid1Data[i].data.akc021 = (response.data[i]).akc021;
        grid1Data[i].data.eae020 = (response.data[i]).eae020;
		grid1Data[i].data.eke065 = (response.data[i]).eke065;
		grid1Data[i].data.eka013 = (response.data[i]).eka013;
		grid1Data[i].data.aae100 = (response.data[i]).aae100;
		grid1Data[i].data.aae030 = (response.data[i]).aae030;
		grid1Data[i].data.aae031 = (response.data[i]).aae031;
		grid1Data[i].data.aae013 = (response.data[i]).aae013;
	}
	grid1Store.removeAll();
  	grid1Store.add(grid1Data);
}


function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.eke028.value = ds.itemAt(rowIndex).get("eke028");
	document.all.akc021.value = ds.itemAt(rowIndex).get("akc021");
	document.all.eae020.value = ds.itemAt(rowIndex).get("eae020");
	odin.setSelectValue("aae100",ds.itemAt(rowIndex).get("aae100"));
	document.all.eke065.value = ds.itemAt(rowIndex).get("eke065");
	document.all.eka013.value = ds.itemAt(rowIndex).get("eka013");
	document.all.aae030.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031.value = ds.itemAt(rowIndex).get("aae031");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");	
	document.all.flag.value= "2";
}

function doNew(){
	document.all.eke028.value = "";
	document.all.akc021.value = "";
	document.all.eae020.value = "";
	odin.setSelectValue("aae100","");
	document.all.eke065.value = "";
	document.all.eka013.value = "";
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";	
	document.all.flag.value= "1";
}

function doSave(){
	odin.submit(document.TraHosDisParaForm,doSaveSuccess,null);
}

function doSaveSuccess(){
	alert("保存成功！");
	document.all.eke028.value = "";
	document.all.akc021.value = "";
	document.all.eae020.value = "";
	odin.setSelectValue("aae100","");
	document.all.eke065.value = "";
	document.all.eka013.value = "";
	document.all.aae030.value = "";
	document.all.aae031.value = "";
	document.all.aae013.value = "";	
	document.all.flag.value= "1";
	query2();
}

