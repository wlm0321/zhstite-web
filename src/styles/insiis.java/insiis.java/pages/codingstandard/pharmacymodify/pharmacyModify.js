

function query(){
 	var sql="";
	var gab002 = document.all.gab002.value;
 	if (gab002!=null&&gab002!="") {
		sql += " and gab002 like '%" + gab002 + "%'";
	}
	var gab003 = document.all.gab003.value;
	if (gab003!=null&&gab003!="") {
		sql += " and gab003 like '%" + gab003 + "%'";
	}
 	var querySQL=" select * from GB02 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		 
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gab001.value=ds.itemAt(rowIndex).get("gab001");
		document.all.gab002.value=ds.itemAt(rowIndex).get("gab002");
		document.all.gab003.value=ds.itemAt(rowIndex).get("gab003");
		document.all.gab004.value=ds.itemAt(rowIndex).get("gab004");
		document.all.gab005.value=ds.itemAt(rowIndex).get("gab005");
		document.all.gab006.value=ds.itemAt(rowIndex).get("gab006");
		document.all.gab007.value=ds.itemAt(rowIndex).get("gab007");
		document.all.gab008.value=ds.itemAt(rowIndex).get("gab008");
		document.all.gab009.value=ds.itemAt(rowIndex).get("gab009");
		document.all.gab010.value=ds.itemAt(rowIndex).get("gab010");
		document.all.gab011.value=ds.itemAt(rowIndex).get("gab011");
		document.all.gab012.value=ds.itemAt(rowIndex).get("gab012");
		document.all.gab013.value=ds.itemAt(rowIndex).get("gab013");
		document.all.gab014.value=ds.itemAt(rowIndex).get("gab014");
		document.all.gab015.value=ds.itemAt(rowIndex).get("gab015");
		document.all.gab016.value=ds.itemAt(rowIndex).get("gab016");
		document.all.gab017.value=ds.itemAt(rowIndex).get("gab017");
		document.all.gab018.value=ds.itemAt(rowIndex).get("gab018");
		document.all.gab019.value=ds.itemAt(rowIndex).get("gab019");
		document.all.gab020.value=ds.itemAt(rowIndex).get("gab020");
		document.all.gab021.value=ds.itemAt(rowIndex).get("gab021");
		document.all.gab022.value=ds.itemAt(rowIndex).get("gab022");
		document.all.gab023.value=ds.itemAt(rowIndex).get("gab023");
		document.all.gab024.value=ds.itemAt(rowIndex).get("gab024");
		document.all.gab025.value=ds.itemAt(rowIndex).get("gab025");
		
	}

function save(){
	 odin.submit(document.all.PharmacyModifyForm,doSuccess,null);  
}

function doSuccess(){
	alert("保存成功");
}


