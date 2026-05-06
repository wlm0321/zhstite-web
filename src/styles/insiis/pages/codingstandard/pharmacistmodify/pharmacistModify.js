

function query(){
 	var sql="";
	var gac002 = document.all.gac002.value;
 	if (gac002!=null&&gac002!="") {
		sql += " and gac002 = '" + gac002 + "'";
	}
	var gac003 = document.all.gac003.value;
	if (gac003!=null&&gac003!="") {
		sql += " and gac003 like '%" + gac003 + "%'";
	}
	var gac006 = document.all.gac006.value;
	if (gac006!=null&&gac006!="") {
		sql += " and gac006 = '" + gac006 + "'";
	}
 	var querySQL=" select * from Gb03 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		 
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gac001.value=ds.itemAt(rowIndex).get("gac001");
		document.all.gac002.value=ds.itemAt(rowIndex).get("gac002");
		document.all.gac003.value=ds.itemAt(rowIndex).get("gac003");
		document.all.gac004.value=ds.itemAt(rowIndex).get("gac004");
		document.all.gac005.value=ds.itemAt(rowIndex).get("gac005");
		document.all.gac006.value=ds.itemAt(rowIndex).get("gac006");
		document.all.gac007.value=ds.itemAt(rowIndex).get("gac007");
		document.all.gac008.value=ds.itemAt(rowIndex).get("gac008");
		document.all.gac009.value=ds.itemAt(rowIndex).get("gac009");
		document.all.gac010.value=ds.itemAt(rowIndex).get("gac010");
		document.all.gac011.value=ds.itemAt(rowIndex).get("gac011");
		document.all.gac012.value=ds.itemAt(rowIndex).get("gac012");
		document.all.gac013.value=ds.itemAt(rowIndex).get("gac013");
		document.all.gac014.value=ds.itemAt(rowIndex).get("gac014");
		document.all.gac015.value=ds.itemAt(rowIndex).get("gac015");
		document.all.gac016.value=ds.itemAt(rowIndex).get("gac016");
		document.all.gac017.value=ds.itemAt(rowIndex).get("gac017");
		if(ds.itemAt(rowIndex).get("gac018")!=null&&ds.itemAt(rowIndex).get("gac018")!=""){
			document.all.gac018.value=ds.itemAt(rowIndex).get("gac018");
		} else {
			document.all.gac018.value="";
		}
		document.all.gac019.value=ds.itemAt(rowIndex).get("gac019");
		document.all.gac020.value=ds.itemAt(rowIndex).get("gac020");
		document.all.gac021.value=ds.itemAt(rowIndex).get("gac021");
		document.all.gac022.value=ds.itemAt(rowIndex).get("gac022");
		document.all.gac023.value=ds.itemAt(rowIndex).get("gac023");
		
	}

function save(){
	 odin.submit(document.all.PharmacistModifyForm,doSuccess,null);
}

function doSuccess(){
	alert("保存成功");
}


