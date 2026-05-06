

function query(){
	var sql="";
	var gaa002 = document.all.gaa002.value;
 	if (gaa002!=null&&gaa002!="") {
		sql += " and gaa002 like '%" + gaa002 + "%'";
	}
	var gaa003 = document.all.gaa003.value;
	if (gaa003!=null&&gaa003!="") {
		sql += " and gaa003 like '%" + gaa003 + "%'";
	}
 	var querySQL=" select * from GB01 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gaa001.value=ds.itemAt(rowIndex).get("gaa001");
		document.all.gaa002.value=ds.itemAt(rowIndex).get("gaa002");
		document.all.gaa003.value=ds.itemAt(rowIndex).get("gaa003");
		document.all.gaa004.value=ds.itemAt(rowIndex).get("gaa004");
		document.all.gaa005.value=ds.itemAt(rowIndex).get("gaa005");
		document.all.gaa006.value=ds.itemAt(rowIndex).get("gaa006");
		document.all.gaa007.value=ds.itemAt(rowIndex).get("gaa007");
		document.all.gaa008.value=ds.itemAt(rowIndex).get("gaa008");
		document.all.gaa009.value=ds.itemAt(rowIndex).get("gaa009");
		document.all.gaa010.value=ds.itemAt(rowIndex).get("gaa010");
		document.all.gaa011.value=ds.itemAt(rowIndex).get("gaa011");
		document.all.gaa012.value=ds.itemAt(rowIndex).get("gaa012");
		document.all.gaa013.value=ds.itemAt(rowIndex).get("gaa013");
		document.all.gaa014.value=ds.itemAt(rowIndex).get("gaa014");
		document.all.gaa015.value=ds.itemAt(rowIndex).get("gaa015");
		document.all.gaa016.value=ds.itemAt(rowIndex).get("gaa016");
		document.all.gaa017.value=ds.itemAt(rowIndex).get("gaa017");
		document.all.gaa018.value=ds.itemAt(rowIndex).get("gaa018");
		document.all.gaa019.value=ds.itemAt(rowIndex).get("gaa019");
		document.all.gaa020.value=ds.itemAt(rowIndex).get("gaa020");
		document.all.gaa021.value=ds.itemAt(rowIndex).get("gaa021");
		document.all.gaa022.value=ds.itemAt(rowIndex).get("gaa022");
		document.all.gaa023.value=ds.itemAt(rowIndex).get("gaa023");
		document.all.gaa024.value=ds.itemAt(rowIndex).get("gaa024");
		document.all.gaa025.value=ds.itemAt(rowIndex).get("gaa025");
		document.all.gaa026.value=ds.itemAt(rowIndex).get("gaa026");
		document.all.gaa027.value=ds.itemAt(rowIndex).get("gaa027");
		document.all.gaa028.value=ds.itemAt(rowIndex).get("gaa028");
		document.all.gaa029.value=ds.itemAt(rowIndex).get("gaa029");
		
	}

function save(){
	 odin.submit(document.all.HospitalModifyForm,doSuccess,null);  
}

function doSuccess(){
	alert("保存成功");
}


