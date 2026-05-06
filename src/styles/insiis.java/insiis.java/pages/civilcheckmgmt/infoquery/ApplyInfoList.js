var loadSql="";
function LoadMe(){
	var aac001 = document.all.aac001.value;
	loadSql="select * from hk01 where aac001="+aac001+" and aae100='1'";
	var params = {};
	params.querySQL = loadSql;
	params.sqlType = "SQL";
	odin.commonQuery(params,loadSucc,loadFail,null);
}

function loadSucc(rs){
//	odin.alert(loadSql+"\n"+rs.data.totalCount);
	if(rs.data.totalCount!=""){
//		alert("可以获取");
		odin.loadPageGridWithQueryParams("grid1",{querySQL:loadSql,sqlType:"SQL"});
	}else{
		window.returnValue=null;
		window.close();
	}
}

function loadFail(rs){
	odin.showErrorMessage(rs.mainMessage);
}

function setValue(grid,rowIndex,e){
	var benefitListStore=Ext.getCmp("grid1").store;
	var hkc001 = benefitListStore.data.itemAt(rowIndex).get('hkc001');
	var hkc142 = benefitListStore.data.itemAt(rowIndex).get('hkc142');
	document.all.hkc001.value=hkc001;
	document.all.hkc142.value=hkc142;
//	alert(hkc001+"=="+hkc142);
	doExec();
}

