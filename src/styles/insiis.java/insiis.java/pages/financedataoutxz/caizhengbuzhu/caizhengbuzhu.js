	var canSave = true;
	var fileNameSim = "城乡居民基本医疗保险财政补助信息导出";
	var sheetNameSim ="城乡居民基本医疗保险财政补助信息导出";
    var querySQLSim = "";
    
    function query(){
	  var aae002=document.all.aae002.value;
	  var sql="";
	  sql="select aab301 aaa027,a.aac003,a.aae135,a.eke045 money, epa002 bzrs,aae013 sm,Nvl((select qhmc from SB_QZSR_XZQH@JXSMK31 where qhdm=b.HJSSQ),HJSSQ)  hjssq,Nvl((select xzmc from SB_QZSR_XZJDDM@JXSMK31 where xzdm=b.Hjssjd),Hjssjd)  hjssjd from ep01 a,v_Jck_Rkjcxx b where 1=1 and a.aac003=b.XM(+) and a.aae135=b.SFZH(+) and a.aaa121='CZZB002' and a.aae002='"+aae002+"'";
	  querySQLSim="select aab301 行政区划编码,a.aac003 姓名,a.aae135 身份证号,a.eke045 补助金额, epa002 补助人数,aae013 说明,Nvl((select qhmc from SB_QZSR_XZQH@JXSMK31 where qhdm=b.HJSSQ),HJSSQ)  户籍所属区, Nvl((select xzmc from SB_QZSR_XZJDDM@JXSMK31 where xzdm=b.Hjssjd),Hjssjd)  户籍所属街道  from ep01 a,v_Jck_Rkjcxx b where 1=1 and a.aac003=b.XM(+) and a.aae135=b.SFZH(+) and a.aaa121='CZZB002' and a.aae002='"+aae002+"'";
	  var params = {};
	  params.querySQL = sql ;
	  params.sqlType = "SQL";
	  odin.loadPageGridWithQueryParams('gird2', params);
    }

function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}

