

function query(){
	var sql="";
	var gag001 = document.all.gag001.value;
 	if (gag001!=null&&gag001!="") {
		sql += " and gag001 = '" + gag001 + "'";
	}
	var gag002 = document.all.gag002.value;
	if (gag002!=null&&gag002!="") {
		sql += " and gag002 = '" + gag002 + "'";
	}
	var gag003 = document.all.gag003.value;
	if (gag003!=null&&gag003!="") {
		sql += " and gag003 like '%" + gag003 + "%'";
	}
 	var querySQL=" select * from GB07 where 1=1 "+sql;
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}

function doDbClick(grid,rowIndex,event){
		
		var grid=Ext.getCmp('list');
		var ds=grid.store.data;
 		document.all.gag001.value=ds.itemAt(rowIndex).get("gag001");
		document.all.gag002.value=ds.itemAt(rowIndex).get("gag002");
		document.all.gag003.value=ds.itemAt(rowIndex).get("gag003");
		document.all.gag004.value=ds.itemAt(rowIndex).get("gag004");
		document.all.gag005.value=ds.itemAt(rowIndex).get("gag005");
		document.all.gag006.value=ds.itemAt(rowIndex).get("gag006");
		document.all.gag007.value=ds.itemAt(rowIndex).get("gag007");
		document.all.gag008.value=ds.itemAt(rowIndex).get("gag008");
		document.all.gag009.value=ds.itemAt(rowIndex).get("gag009");
		document.all.gag010.value=ds.itemAt(rowIndex).get("gag010");
		document.all.gag011.value=ds.itemAt(rowIndex).get("gag011");
		document.all.gag012.value=ds.itemAt(rowIndex).get("gag012");
		document.all.gag013.value=ds.itemAt(rowIndex).get("gag013");
		document.all.gag014.value=ds.itemAt(rowIndex).get("gag014");
		document.all.gag015.value=ds.itemAt(rowIndex).get("gag015");
		document.all.gag016.value=ds.itemAt(rowIndex).get("gag016");
		document.all.gag017.value=ds.itemAt(rowIndex).get("gag017");
		
	}

function save(){
	 odin.submit(document.all.DaySurgeryModifyForm,doSuccess,null);  
}

function doSuccess(){
	alert("保存成功");
}


