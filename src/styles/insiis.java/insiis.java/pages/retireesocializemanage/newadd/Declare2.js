function getgrid1(){
	var aaa100 = document.all.aaa100.value;
	if((aaa100 == null || aaa100 == "")){
		alert("请选择代码项");
		return false;
	}
	 var sql=" select aaa103 aaa103,aaa102 aaa102 from aa10 where aaa100='"+aaa100+"' order by aaa102 " ;
	 var params = {};
	 params.querySQL = sql;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid1', params);

}

function getEab030(){
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

function getgrid2(){
	var eab009 = document.all.eab009.value;
	if((eab009 == null || eab009 == "")){
//		alert("请选择代码项");
		return false;
	}
	 var sql=" select aaa103 aaa103,aaa102 aaa102 from aa10 where aaa100='EAB030' and aaa105='"+eab009+"' order by aaa102 " ;
	 
//	 odin.alert(sql);
	 var params = {};
	 params.querySQL = sql;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid2', params);

}

