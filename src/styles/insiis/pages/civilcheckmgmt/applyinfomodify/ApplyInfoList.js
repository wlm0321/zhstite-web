var loadSql=""; 
function LoadMe(){
	var aac001 = document.all.aac001.value;
	loadSql="select * from hk01 where aac001="+aac001+" and aae100='1' and hkc001 in "+
			"(select hkc001 from hk25 where aac001 ="+aac001+" and hkc312='1' and "+
			"hkc313='0' and hkc314='1' and functionid in ('58a58c619cb49c2e657e2797fe1fce18'"+
			",'5892bc5592160fc47221a52a0893765a','2e0968b5f07a3dd12571bb3238b414fb'))"+
			"union all select * from hk01 where aac001="+aac001+" and aae100='2' and hkc001 in "+
			"(select hkc001 from hk25 where aac001 ="+aac001+" and hkc312='1' and "+
			"hkc313='1' and hkc314='1' and functionid in ('58a58c619cb49c2e657e2797fe1fce18'"+
			",'5892bc5592160fc47221a52a0893765a','2e0968b5f07a3dd12571bb3238b414fb'))";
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
//		alert("该人员没有可以修改的有效信息!");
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

