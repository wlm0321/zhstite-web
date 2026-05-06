	var canSave = true;
	var fileNameSim = "失地农民待遇信息导出";
	var sheetNameSim ="失地农民待遇信息导出";
    var querySQLSim = "";
    
    function query(){
	  var aae002=document.all.aae002.value;
	  var sql="";
	  sql="select c.hjssq aaa027,b.aac003,b.aae135,a.eac046 money, 1 bzrs,'' sm,Nvl((select qhmc from SB_QZSR_XZQH@JXSMK31 where qhdm=c.HJSSQ),HJSSQ)  hjssq,Nvl((select xzmc from SB_QZSR_XZJDDM@JXSMK31 where xzdm=c.Hjssjd),Hjssjd)  hjssjd from ac82 a,ac01 b,v_Jck_Rkjcxx c where a.aac001=b.aac001 and b.aae135 = c.SFZH(+) and b.aac003 = c.XM(+) and a.eae003='13' and a.aae002='"+aae002+"'";
	  querySQLSim="select c.hjssq 行政区划编码,b.aac003 姓名,b.aae135 身份证号,a.eac046 补助金额, 1 补助人数,'' 说明,Nvl((select qhmc from SB_QZSR_XZQH@JXSMK31 where qhdm=c.HJSSQ),HJSSQ) 户籍所属区,Nvl((select xzmc from SB_QZSR_XZJDDM@JXSMK31 where xzdm=c.Hjssjd),Hjssjd) 户籍所属街道 from ac82 a,ac01 b,v_Jck_Rkjcxx c where a.aac001=b.aac001 and b.aae135 = c.SFZH(+) and b.aac003 = c.XM(+) and a.eae003='13' and a.aae002='"+aae002+"'";
	  var params = {};
	  params.querySQL = sql ;
	  params.sqlType = "SQL";
	  odin.loadPageGridWithQueryParams('gird2', params);
    }

function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}

