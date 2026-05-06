	
	
	var fileNameSim = "体检账户明细信息";
	var sheetNameSim = "体检账户明细信息";
	var querySQLSim = "";
	var aac001; 
	var aae001;
	var tab;

	Ext.onReady(function(){
	    aac001 = document.all.aac001.value;
	    var date=SysParam.sysdate;
	    var ym=date.format('Ym');
	    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;
        aae001 = data[0].aae001;
	    document.all.aae001.value = aae001;
	    document.all.eke004.value = aae001;
	});
	
	function getMedicalAccountInfos(){
		aac001 = document.all.aac001.value; 	
		aae001 = document.all.aae001.value;
		if(aac001!=null&&aac001!=""){
			getPersonAccountInfo();
		}
	}
	
	function getPersonAccountInfo(){
		Ext.getCmp("kc75").store.removeAll();
		var sql="";
	    sql = " select aae001,aae140,ekb028,ekb030,ekb028-ekb030 zhye,aae013 " +
			" from kc75 where aae100='1' and aac001= "+aac001+" and aae001="+aae001;
		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
	 	odin.loadPageGridWithQueryParams('kc75', params);
	}
	
	function getMedicalAccountInfo(){
		var eke004 = document.all.eke004.value;
		var aac001 = document.all.aac001.value;
		var aae001 = eke004;
		var aa = document.all.aae036end.value;
    	var aae036end;
    	var aae036beg;
    	if(aa!=""){
        	var bb = aa.split('-');
        	aae036end = bb[0] + bb[1] + bb[2];
    	}
    	var aaa = document.all.aae036beg.value;
    	if(aaa!=""){
        	var bbb = aaa.split('-');
        	aae036beg = bbb[0] + bbb[1] + bbb[2];
    	}
    	if(aac001!=null&&aac001!=""){
			 var sql;
			 var sql1;
			 var sql2;
			 var sql3;
			 var sql4;
			 hql = "select t.aac001,t.aae001,t.aae140,t.aaa127,t.aae019,t.eke011,t.eke012,t.aae011," +
				" to_char(t.aae036,'yyyy-MM-dd hh24:mi:ss') aae036,t.aae013  from kc76 t where t.aac001 = "+aac001;
			if(aae001!=null&&aae001!=""){
				sql1 = " and t.aae001 = '"+aae001+"'";
			}else{
				sql1 = "";
			}
			if(aae036beg!=null&&aae036beg!=""){
				sql2 = " and to_char(t.aae036,'yyyymmdd') >= '"+aae036beg+"'";
			}else{
				sql2 = "";
			}
			if(aae036end!=null&&aae036end!=""){
				sql3 = " and to_char(t.aae036,'yyyymmdd') <= '"+aae036end+"'";
			}else{
				sql3 = "";
			}
			sql4 = " order by aae036 desc";
			sql = hql + sql1 + sql2 + sql3 + sql4;
			var params = {};
		    params.querySQL = sql;
		    params.sqlType = "SQL";
		    odin.loadPageGridWithQueryParams('kc76', params);
    	}
	}
	
	function change(tabPanel,newTab,currentTab){
	  if(newTab.getId()=="tab1"){
        	getPersonAccountInfo();
      } else if(newTab.getId()=="tab2"){
        	getMedicalAccountInfo();
      }
	}
	
	///////////////////////时间控制////////////////////////////////
	function changeAae036beg(obj){
  	  var aae036beg=document.all.aae036beg.value;
  	  if(aae036beg!=""&&controlDate(obj,aae036beg.length)==false){
	  	  document.all.aae036beg.value="";
	  	  return false;
  	  }  	
  	}	
  ///////////////////////时间控制////////////////////////////////
  function changeAae036end(obj){
  	var aae036end=document.all.aae036end.value;
  	if(aae036end!=""&&controlDate(obj,aae036end.length)==false){
  		document.all.aae036end.value="";
  		return false;
  	}
  }  	
	 
	function expExcelData(){
		var eke004 = document.all.eke004.value;
		var aac001 = document.all.aac001.value;
		var aae001 = eke004;
		var aa = document.all.aae036end.value;
    	var aae036end;
    	var aae036beg;
    	if(aa!=""){
        	var bb = aa.split('-');
        	aae036end = bb[0] + bb[1] + bb[2];
    	}
    	var aaa = document.all.aae036beg.value;
    	if(aaa!=""){
        	var bbb = aaa.split('-');
        	aae036beg = bbb[0] + bbb[1] + bbb[2];
    	}
    	var sql="select t.aac001,t.aae001,t.aae140,t.aaa127,t.aae019,t.eke011,t.eke012,t.aae011," +
				" to_char(t.aae036,'yyyy-MM-dd hh24:mi:ss') aae036,t.aae013  from kc76 t where t.aac001 = '"+aac001+"' and t.aae001 = '"+aae001+"' and" +
				" to_char(t.aae036,'yyyymmdd') >='"+aae036beg+"' and to_char(t.aae036,'yyyymmdd') <= '"+aae036end+"'";
		var params = {};
	    params.querySQL = sql;
	    params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('kc76', params);
	    var sql;var sql1;var sql2;var sql3;var sql4;
	    sql = "select t.aac001 人员ID,t.aae001 社保年度,t.aae140 险种类型,select sbp_public.f_Get_Codeview('AAA127',t.aaa127) 账户收支类型,t.aae019 收支金额, " +
	    		" t.eke011 前账户余额,t.eke012 现账户余额,t.aae011 经办人,to_char(t.aae036,'yyyymmdd') 经办时间,t.aae013 备注 from kc76 t " 
		if(aac001!=null&&aac001!=""){
			sql1 = "where t.aac001 = '"+aac001+"'"
		}
		if(aae001!=null&&aae001!=""){
			sql2 = " and t.aae001 = '"+aae001+"'"
		}else{
			sql2 = "";
		}
		if(aae036beg!=null&&aae036beg!=""){
			sql3 = " and to_char(t.aae036,'yyyymmdd') >='"+aae036beg+"'"
		}else{
			sql3 = "";
		}
		if(aae036end!=null&&aae036end!=""){
			sql4 = " and to_char(t.aae036,'yyyymmdd') <= '"+aae036end+"'"
		}else{
			sql4 = "";
		}
		querySQLSim = sql + sql1 + sql2 + sql3 + sql4;
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
    	
	}
	
	function billPrintData(){
		window.print();
	}
	
	function query(){
	}
	function clear(){
	}
	function compute(){
	}
	function save(){
	}
	
	

