

function query(){
 	var sql="";
	var gad002 = document.all.gad002.value;
 	if (gad002!=null&&gad002!="") {
		sql += " and gad002 = '" + gad002 + "'";
	}
	var gad003 = document.all.gad003.value;
	if (gad003!=null&&gad003!="") {
		sql += " and gad003 like '%" + gad003 + "%'";
	}
	var gad006 = document.all.gad006.value;
	if (gad006!=null&&gad006!="") {
		sql += " and gad006 = '" + gad006 + "'";
	}
 	var querySQL=" select * from Gb04 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		 
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gad001.value=ds.itemAt(rowIndex).get("gad001");
		document.all.gad002.value=ds.itemAt(rowIndex).get("gad002");
		document.all.gad003.value=ds.itemAt(rowIndex).get("gad003");
		document.all.gad004.value=ds.itemAt(rowIndex).get("gad004");
		document.all.gad005.value=ds.itemAt(rowIndex).get("gad005");
		document.all.gad006.value=ds.itemAt(rowIndex).get("gad006");
		document.all.gad007.value=ds.itemAt(rowIndex).get("gad007");
		document.all.gad008.value=ds.itemAt(rowIndex).get("gad008");
		document.all.gad009.value=ds.itemAt(rowIndex).get("gad009");
		document.all.gad010.value=ds.itemAt(rowIndex).get("gad010");
		document.all.gad011.value=ds.itemAt(rowIndex).get("gad011");
		document.all.gad012.value=ds.itemAt(rowIndex).get("gad012");
		document.all.gad013.value=ds.itemAt(rowIndex).get("gad013");
		document.all.gad014.value=ds.itemAt(rowIndex).get("gad014");
		document.all.gad015.value=ds.itemAt(rowIndex).get("gad015");
		document.all.gad016.value=ds.itemAt(rowIndex).get("gad016");
		document.all.gad017.value=ds.itemAt(rowIndex).get("gad017");
		document.all.gad018.value=ds.itemAt(rowIndex).get("gad018");
		document.all.gad019.value=ds.itemAt(rowIndex).get("gad019");
		document.all.gad020.value=ds.itemAt(rowIndex).get("gad020");
		document.all.gad021.value=ds.itemAt(rowIndex).get("gad021");
		
	}

function save(){
	 odin.submit(document.all.PhysicianModifyForm,doSuccess,null);
}

function doSuccess(){
	alert("保存成功");
}


