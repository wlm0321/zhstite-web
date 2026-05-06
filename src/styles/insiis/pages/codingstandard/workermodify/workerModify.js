

function query(){
 	var sql=" select * from GB06 ";
	var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		 
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gaf001.value=ds.itemAt(rowIndex).get("gaf001");
		document.all.gaf002.value=ds.itemAt(rowIndex).get("gaf002");
		document.all.gaf003.value=ds.itemAt(rowIndex).get("gaf003");
		document.all.gaf004.value=ds.itemAt(rowIndex).get("gaf004");
		document.all.gaf005.value=ds.itemAt(rowIndex).get("gaf005");
		document.all.gaf006.value=ds.itemAt(rowIndex).get("gaf006");
		document.all.gaf007.value=ds.itemAt(rowIndex).get("gaf007");
		document.all.gaf008.value=ds.itemAt(rowIndex).get("gaf008");
		document.all.gaf009.value=ds.itemAt(rowIndex).get("gaf009");
		document.all.gaf010.value=ds.itemAt(rowIndex).get("gaf010");
		document.all.gaf011.value=ds.itemAt(rowIndex).get("gaf011");
		document.all.gaf012.value=ds.itemAt(rowIndex).get("gaf012");
		document.all.gaf013.value=ds.itemAt(rowIndex).get("gaf013");
		document.all.gaf014.value=ds.itemAt(rowIndex).get("gaf014");
		document.all.gaf015.value=ds.itemAt(rowIndex).get("gaf015");
		document.all.gaf016.value=ds.itemAt(rowIndex).get("gaf016");
		document.all.gaf017.value=ds.itemAt(rowIndex).get("gaf017");
		
}

function save(){
	 odin.submit(document.all.WorkerModifyForm,doSuccess,null);  
}

function doSuccess(){
	alert("保存成功");
}


