

var fileNameSim = "导出体检名单";
var sheetNameSim = "导出体检名单";
var querySQLSim = "";// 导出体检名单

function query(){
	var aae001 = document.all.aae001.value;
	if(aae001==null||aae001==""){
		alert("请输入年度！");
		return;
	}else{
		var eac001 = document.all.eac001.value;
		var aae140 = document.all.aae140.value;
		var aae040 = document.all.aae040.value;
		var aae050 = document.all.aae050.value;
		var aae052 = document.all.aae052.value;
		var aae053 = document.all.aae053.value;
		var aae054 = document.all.aae054.value;
		var aae055 = document.all.aae055.value;
		var bdsftj = document.all.bdsftj.value;
		var ydsftj = document.all.ydsftj.value;
	    var sql="";
	    var sql1="";
	    var sql2="";
	  	sql1 = " select (case when(select count(1) from kc77 where aac001=a.aac001 and aae001=a.aae001 and aka077='0')>0 then '已体检' else '未体检' end) bdsftj, " +
	  		  " (case when(select count(1) from kcid where aac001=a.aac001 and eke054=a.aae001 and aae016 in ('0','1'))>0 then '已体检' else '未体检' end) ydsftj, " +
	  		  " b.aac001,a.aae001,b.eac001,b.aac003,b.aae135,a.aab301,a.eab009,a.aae140,a.aae040,a.aae050,a.aae052,a.aae053,a.aae054,a.aae055,a.aae013 " +
			  " from kc74 a,ac01 b where a.aac001=b.aac001 and a.aae100='1' and a.aae001="+aae001;
	    if(eac001!=null&&eac001!=""){
	    	sql =sql+ " and b.eac001 ='" + eac001 + "'";
	    }
	    if(aae140!=null&&aae140!=""){
	    	sql =sql+ " and a.aae140 ='" + aae140 + "'";
	    }
	    if(aae040!=null&&aae040!=""){
	    	sql =sql+ " and a.aae040 ='" + aae040 + "'";
	    }
	    if(aae050!=null&&aae050!=""){
	    	sql =sql+ " and a.aae050 ='" + aae050 + "'";
	    }
	    if(aae052!=null&&aae052!=""){
	    	sql =sql+ " and a.aae052 ='" + aae052 + "'";
	    }
	    if(aae053!=null&&aae053!=""){
	    	sql =sql+ " and a.aae053 ='" + aae053 + "'";
	    }
	    if(aae054!=null&&aae054!=""){
	    	sql =sql+ " and a.aae054 ='" + aae054 + "'";
	    }
	    if(aae055!=null&&aae055!=""){
	    	sql =sql+ " and a.aae055 ='" + aae055 + "'";
	    }
	    if(bdsftj!=null&&bdsftj!=''&&bdsftj!='undefined'){
		    if(bdsftj=="0"){
		    	sql =sql+ " and not exists(select 1 from kc77 where aac001=a.aac001 and aae001=a.aae001 and aka077='0')";
		    } else if(bdsftj=="1"){
		    	sql =sql+ " and exists(select 1 from kc77 where aac001=a.aac001 and aae001=a.aae001 and aka077='0')";
		    }
	    }
	    if(ydsftj!=null&&ydsftj!=''&&ydsftj!='undefined'){
		    if(ydsftj=="0"){
		    	sql =sql+ " and not exists(select 1 from kcid where aac001=a.aac001 and eke054=a.aae001 and aae016 in ('0','1'))";
		    } else if(ydsftj=="1"){
		    	sql =sql+ " and exists(select 1 from kcid where aac001=a.aac001 and eke054=a.aae001 and aae016 in ('0','1'))";
		    }
	    }
	    sql2 = " select (case when(select count(1) from kc77 where aac001=a.aac001 and aae001=a.aae001 and aka077='0')>0 then '已体检' else '未体检' end) 本地是否体检, " +
	  		  " (case when(select count(1) from kcid where aac001=a.aac001 and eke054=a.aae001 and aae016 in ('0','1'))>0 then '已体检' else '未体检' end) 异地是否体检, " +
	  		  " a.aae001 体检年度,b.eac001 社保编码,b.aac003 姓名,b.aae135 身份证号,sbp_public.f_Get_Codeview('AAB301',a.aab301) 户籍所属区县," +
	  		  " sbp_public.f_Get_Codeview('EAB009',a.eab009) 户籍所属镇街道,sbp_public.f_Get_Codeview('AAE140',a.aae140) 险种类型," +
	  		  " sbp_public.f_Get_Codeview('AAE040',a.aae040) 体检对象,sbp_public.f_Get_Codeview('AAE050',a.aae050) 年龄段," +
	  		  " sbp_public.f_Get_Codeview('AAE052',a.aae052) 体检标准,sbp_public.f_Get_Codeview('AAE053',a.aae053) 是否事业中人," +
	  		  " sbp_public.f_Get_Codeview('AAE054',a.aae054) 是否事业老人,sbp_public.f_Get_Codeview('AAE055',a.aae055) 是否省属单位,a.aae013 备注 " +
			  " from kc74 a,ac01 b where a.aac001=b.aac001 and a.aae100='1' and a.aae001="+aae001;
	 	sql1=sql1+sql;
	 	querySQLSim=sql2+sql;
	 	var params = {};
 		params.querySQL = sql1;
 		params.sqlType = "SQL";
	 	odin.loadPageGridWithQueryParams('grid1', params);
	}
}

function expMyExcelML(){
	fileNameSim = "导出体检名单";
	sheetNameSim = "导出体检名单";
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}



