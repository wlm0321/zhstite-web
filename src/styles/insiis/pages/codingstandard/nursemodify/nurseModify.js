

function query(){
 	var sql="";
	var gae002 = document.all.gae002.value;
 	if (gae002!=null&&gae002!="") {
		sql += " and gae002 = '" + gae002 + "'";
	}
	var gae003 = document.all.gae003.value;
	if (gae003!=null&&gae003!="") {
		sql += " and gae003 like '%" + gae003 + "%'";
	}
	var gae006 = document.all.gae006.value;
	if (gae006!=null&&gae006!="") {
		sql += " and gae006 = '" + gae006 + "'";
	}
 	var querySQL=" select * from GB05 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		 
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gae001.value=ds.itemAt(rowIndex).get("gae001");
		document.all.gae002.value=ds.itemAt(rowIndex).get("gae002");
		document.all.gae003.value=ds.itemAt(rowIndex).get("gae003");
		document.all.gae004.value=ds.itemAt(rowIndex).get("gae004");
		document.all.gae005.value=ds.itemAt(rowIndex).get("gae005");
		document.all.gae006.value=ds.itemAt(rowIndex).get("gae006");
		document.all.gae007.value=ds.itemAt(rowIndex).get("gae007");
		document.all.gae008.value=ds.itemAt(rowIndex).get("gae008");
		document.all.gae009.value=ds.itemAt(rowIndex).get("gae009");
		document.all.gae010.value=ds.itemAt(rowIndex).get("gae010");
		document.all.gae011.value=ds.itemAt(rowIndex).get("gae011");
		document.all.gae012.value=ds.itemAt(rowIndex).get("gae012");
		document.all.gae013.value=ds.itemAt(rowIndex).get("gae013");
		document.all.gae014.value=ds.itemAt(rowIndex).get("gae014");
		document.all.gae015.value=ds.itemAt(rowIndex).get("gae015");
		document.all.gae016.value=ds.itemAt(rowIndex).get("gae016");
		document.all.gae017.value=ds.itemAt(rowIndex).get("gae017");
		document.all.gae018.value=ds.itemAt(rowIndex).get("gae018");
		 
	}

function save(){
	 odin.submit(document.all.NurseModifyForm,doSuccess,null);  
}

function doSuccess(){
	alert("保存成功");
}


