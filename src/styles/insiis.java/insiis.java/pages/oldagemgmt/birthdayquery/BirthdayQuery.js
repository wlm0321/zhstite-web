
	var cansave=false;
	function doQuery(){
		
		
		var querySQL = "select rownum, b.aac001, b.aae135, b.aac003, b.aac006, a.aic334  from ic10 a, ac01 b,ac60 c" +
				" where a.aac001 = b.aac001 and a.aac001=c.aac001  and c.eae003='10'  and a.aae140 = '10' " +
				" and c.aae116='0' and a.aic334 <> b.aac006 and substr(a.aic334,1,4)<>substr(b.aac006,1,4)";
	
    	var params = {};

    	//odin.alert(querySQL);
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	cansave=true;
	}
	
	function expPersonInfo(){
		
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}
		
		///odin.alert(querySQLSim);
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function doQuery1(){
		doQuery();
	}


