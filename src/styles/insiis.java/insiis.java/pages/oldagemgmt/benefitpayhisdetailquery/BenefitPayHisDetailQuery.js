
	var arrayStore = new Array();
	var eae031 = "";
	var canSave = false;

	var fileNameSim = "退休人员支付明细查询";
	var sheetNameSim = "退休人员支付明细查询";
	var querySQLSim = "";

	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
/*		
		var sql = "select ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,acd8.eac046,acd8.eac063,acd8.aae145,acd8.aae008,acd8.aae010,ab01.eab001,ae10.aae044 "
				+"from Acd8 acd8,Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic10 ic10 "
				+"where acd8.aac001=ac01.aac001 and acd8.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and acd8.aae145<>'0' and acd8.eae003 in ('10','11') and acd8.aac001=ic10.aac001 and ic10.aae140 in ('10','11')";
*/
		
		var sql = "select ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,acd8.eae003,acd8.aae002,acd8.eac046,acd8.eac063,acd8.aae145,acd8.aae008,acd8.aae010,ab01.aab001,ae10.aab004 "
				+"from (select ic10.aac001,ic10.aae140 eae003,ic10.aae200,ic10.aae201,ic10.aaa152,ic10.aaa154,ic10.aic161,ic10.aic162,ic10.eae028,ic10.eae035 from Ic10 ic10 "
				+"union all select ac62.aac001,'90' eae003,0 aae200,0 aae201,null aaa152,null aaa154,null aic161,null aic162,null eae028,null eae035 from Ac62 ac62) ic10," 
				+"Acd8 acd8,Ac01 ac01,Ab01 ab01,Ae10 ae10 "	
				+"where acd8.aac001=ac01.aac001 and acd8.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and acd8.aae145<>'0' and acd8.aac001=ic10.aac001 and ic10.eae003=acd8.eae003 and ic10.eae003 in ('10','11','12','13','91','92','93') ";

		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=HISPAY",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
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
    	
    	querySQLSim = " select acd8.aae002 业务期,ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码,"
    			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAE003' and aa10.aaa102=acd8.eae003) 待遇类别,"
    			+"acd8.eac046 支付总额,acd8.eac063 其中补发金额," 
				+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE145' and aa10.aaa102=acd8.aae145) 支付方式," 
				+"(select aa10.aaa103 from v_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=acd8.aae008) 发放银行," 
				+"acd8.aae010 银行帐号,ab01.aab001 单位编码,ae10.aab004 单位名称 "
				+"from (select ic10.aac001,ic10.aae140 eae003,ic10.aae200,ic10.aae201,ic10.aaa152,ic10.aaa154,ic10.aic161,ic10.aic162,ic10.eae028,ic10.eae035 from Ic10 ic10 "
				+"union all select ac62.'90' eae003,0 aae200,0 aae201,null aaa152,null aaa154,null aic161,null aic162,null eae028,null eae035 from Ac62 ac62) ic10," 
				+"Acd8 acd8,Ac01 ac01,Ab01 ab01,Ae10 ae10 "
				+"where acd8.aac001=ac01.aac001 and acd8.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and acd8.aae145<>'0' and acd8.aac001=ic10.aac001 and ic10.eae003=acd8.eae003 and ic10.eae003 in ('10','11','12','13','91','92','93') "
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
	


