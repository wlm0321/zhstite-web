
	var arrayStore = new Array();
	var eae031 = "";
	var canSave = false;

	var fileNameSim = "退休人员本月发放明细查";
	var sheetNameSim = "退休人员本月发放明细查询";
	var querySQLSim = "";

	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
/*		
		var sql = "select ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,ab01.eab001,ae10.aae044,t.eac046,t.eac063,ac01.aac006,ac01.aac007,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.aae008,ac60.aae010 "
				+"from (select aac001,sum(aae019) eac046 ,nvl(sum(decode(eae014,'1',aae019)),0) eac063 "
				+"from (select a.aac001,'0' eae014,sum(b.aae019) aae019 from ac60 a,ac61 b,aa17 c where a.aac001=b.aac001 and a.eae003 in ('12','13') and a.aae116='0' and b.aaa036=c.aaa036 and c.eae003=a.eae003 and a.eae007<="+temp_date+" and (a.eae008>="+temp_date+" or a.eae008 is null) and b.aae041<="+temp_date+" and (b.aae042>="+temp_date+" or b.aae042 is null) group by a.aac001 "
				+"union all select a.aac001,a.eae014,a.eac046 aae019 from ac82 a where a.aae002="+SysParam.pjym+" and a.eae003 in ('12','13') and a.aae145<>'0' and a.eae014='1') group by aac001) t,"
				+"Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10 "
				+"where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and t.aac001=ac01.aac001 and ac60.eae003 in ('12','13') and ac60.eae003=ic10.aae140 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ac60.aae116='0'"
*/
		
		var sql = "select ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,ab01.aab001,ae10.aab004,t.eac046,t.eac063,ac01.aac006,ac01.aac007,t.eae003,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.aae008,ac60.aae010 "
				+"from (select aac001,eae003,sum(aae019) eac046 ,nvl(sum(decode(eae014,'1',aae019)),0) eac063 "
				+"from (select a.aac001,a.eae003,'0' eae014,sum(b.aae019) aae019 from ac60 a,ac61 b,aa17 c where a.aac001=b.aac001 and a.eae003 in ('10','11','12','13','15','91','92','93') and a.aae116='0' and b.aaa036=c.aaa036 and c.eae003=a.eae003 and a.eae007<="+temp_date+" and (a.eae008>="+temp_date+" or a.eae008 is null) and b.aae041<="+temp_date+" and (b.aae042>="+temp_date+" or b.aae042 is null) group by a.aac001,a.eae003 "
				+"union all select a.aac001,a.eae003,a.eae014,a.eac046 aae019 from ac82 a where a.aae002="+SysParam.pjym+" and a.eae003 in ('10','11','12','13','15','91','92','93') and a.aae145<>'0' and a.eae014='1') group by aac001,eae003) t,"
				+"Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,"
				+"(select ic10.aac001,ic10.aae140 eae003,ic10.aae200,ic10.aae201,ic10.aaa152,ic10.aaa154,ic10.aic161,ic10.aic162,ic10.eae028,ic10.eae035 from Ic10 ic10 "
				+"union all select ac62.aac001,'90' eae003,0 aae200,0 aae201,null aaa152,null aaa154,null aic161,null aic162,null eae028,null eae035 from Ac62 ac62) ic10 "
				+"where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and t.aac001=ac01.aac001 and ac60.eae003 in ('10','11','12','13','15','91','92','93') and t.eae003=ac60.eae003 and ic10.eae003=ac60.eae003 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ac60.aae116='0'";
							
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=PAY",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
    	if(rs == undefined){
    		return;
    	}    
    	
    	eae031 = rs.eae031;
    	arrayStore = rs.listData;
    	
    	if(eae031==null || eae031==""){
			var querySQL=sql;
		}else{
			var querySQL=sql+" and "+rs.eae031;
		}
    	
    	querySQL += " order by ab01.aab001,ac01.eac001";
    	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	
    	querySQLSim = " select ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码," 
				+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别," 
				+"ac01.aac006 出生日期,ac01.aac007 参加工作日期,"
				+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAE003' and aa10.aaa102=t.eae003) 待遇类别,"
				+"to_char(ic10.aic162,'yyyy-MM-dd') 离退休日期,t.eac046 发放金额,t.eac063 补发金额," 
				+"(select aa10.aaa103 from v_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 发放银行," 
				+"ac60.aae010 银行帐号,ab01.aab001 单位编码,ae10.aab004 单位名称 "
				+"from (select aac001,eae003,sum(aae019) eac046 ,nvl(sum(decode(eae014,'1',aae019)),0) eac063 "
				+"from (select a.aac001,a.eae003,'0' eae014,sum(b.aae019) aae019 from ac60 a,ac61 b,aa17 c where a.aac001=b.aac001 and a.eae003 in ('10','11','12','13','15','91','92','93') and a.aae116='0' and b.aaa036=c.aaa036 and c.eae003=a.eae003 and a.eae007<="+temp_date+" and (a.eae008>="+temp_date+" or a.eae008 is null) and b.aae041<="+temp_date+" and (b.aae042>="+temp_date+" or b.aae042 is null) group by a.aac001,a.eae003 "
				+"union all select a.aac001,a.eae003,a.eae014,a.eac046 aae019 from ac82 a where a.aae002="+SysParam.pjym+" and a.eae003 in ('10','11','12','13','15','91','92','93') and a.aae145<>'0' and a.eae014='1') group by aac001,eae003) t,"
				+"Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10, "
				+"(select ic10.aac001,ic10.aae140 eae003,ic10.aae200,ic10.aae201,ic10.aaa152,ic10.aaa154,ic10.aic161,ic10.aic162,ic10.eae028,ic10.eae035 from Ic10 ic10 "
				+"union all select ac62.aac001,'90' eae003,0 aae200,0 aae201,null aaa152,null aaa154,null aic161,null aic162,null eae028,null eae035 from Ac62 ac62) ic10 "
				+"where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and t.aac001=ac01.aac001 and ac60.eae003 in ('10','11','12','13','15','91','92','93') and t.eae003=ac60.eae003 and ic10.eae003=ac60.eae003 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ac60.aae116='0' "
				+"and "
				+eae031
				+" order by ab01.aab001,ac01.eac001";
    	
    	canSave = true;
	}
	
	function doClick(grid,rowIndex,e){
		
		var benefitListStore=Ext.getCmp("list").store;
		var aac001 = benefitListStore.data.itemAt(rowIndex).get('aac001');
		
	    var tabs=top.main.tabs;
	    var aid="4028c97d16c1948e0116c20bacc00002";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){
	  		tabs.remove(tab);
	  	}
    	odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?aac001="+aac001,false,"");
	}
	

	function expPersonInfo(){
		
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}
		
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	


