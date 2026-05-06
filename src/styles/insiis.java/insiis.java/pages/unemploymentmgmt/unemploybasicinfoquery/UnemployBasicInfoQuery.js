
	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;

	var fileNameSim = "失业人员基本档案信息查询";
	var sheetNameSim = "失业人员基本档案信息查询";
	var querySQLSim = "";
	
	function doQuery(){
		
		var sql = "select ac01.aac001,jc10.ejc001,ac01.aae135,ac01.aac003,ac01.aac004,ac01.aac005,"
			+"to_char(to_date(ac01.aac006,'yyyyMMdd'),'yyyy-MM-dd') aac006,ac01.aac009,ac01.aac011,"
			+"jc20.ajc093,ab01.aab001,ae10.aab004,jc10.eab036,to_char(aa50.aae036,'yyyy-MM-dd') aae036,jc10.ajc097,"
			+"substr(to_char(ac60.eae007),1,4)||'-'||substr(to_char(ac60.eae007),5,2) eae007,"
			+"substr(to_char(ac60.eae008),1,4)||'-'||substr(to_char(ac60.eae008),5,2) eae008,"
			+"ac60.aae008,ac60.aae010,ac60.aae005,ac60.aae007,ac60.aae006"
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Jc10 jc10,Jc20 jc20,Aa50 aa50"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=jc10.aac001 and jc10.ejc001=jc20.ejc001 and jc20.aaz308=aa50.aaz308(+) and ac60.eae003='50' and ac60.aae116='0' and " 
			//+SysParam.opym+" between ac60.eae007 and ac60.eae008 and"
			+" ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001";
      	
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=UNEM",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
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
    	
    	querySQL += " order by jc10.ejc001";
	
    	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	
    	querySQLSim = "select jc10.ejc001 手册编号,ac01.aae135 身份证号,ac01.aac003 姓名," 
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别,"
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC005' and aa10.aaa102=ac01.aac005) 民族," 
    		+"to_char(to_date(ac01.aac006,'yyyyMMdd'),'yyyy-MM-dd') 出生日期,"
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC009' and aa10.aaa102=ac01.aac009) 户口性质," 
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC011' and aa10.aaa102=ac01.aac011) 文化程度,"
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AJC093' and aa10.aaa102=jc20.ajc093) 失业原因,"
    		+"ab01.aab001 单位编码,ae10.aab004 用工单位,"
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAB036' and aa10.aaa102=jc10.eab036) 所属街道,"
    		+"to_char(aa50.aae036,'yyyy-MM-dd') 登记日期,jc10.ajc097 合计领取月数,"
    		+"substr(to_char(ac60.eae007),1,4)||'-'||substr(to_char(ac60.eae007),5,2) 领取起始年月,"
			+"substr(to_char(ac60.eae008),1,4)||'-'||substr(to_char(ac60.eae008),5,2) 领取终止年月,"
			+"(select aa10.aaa103 from v_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 发放银行," 
			+"ac60.aae010 银行账号,ac60.aae005 联系电话,ac60.aae007 邮编,ac60.aae006 家庭地址"
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Jc10 jc10,Jc20 jc20,Aa50 aa50"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=jc10.aac001 and jc10.ejc001=jc20.ejc001 and jc20.aaz308=aa50.aaz308 and ac60.eae003='50' and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001"
			+" and "//+SysParam.opym+" between ac60.eae007 and ac60.eae008 and "
			+eae031
			+" order by jc10.ejc001";
		
		canSave = true;
	
	}
	
	function doClick(grid,rowIndex,e){
		
		var benefitListStore=Ext.getCmp("list").store;
		var aac001 = benefitListStore.data.itemAt(rowIndex).get('aac001');
		
	    var tabs=top.main.tabs;
	    var aid="23d9d37da2553af7195ec72967c3fbd4";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){
	  		tabs.remove(tab);
	  	}
    	odin.loadPageInTab("23d9d37da2553af7195ec72967c3fbd4","/pages/unemploymentmgmt/archivesquery/OpenArchivesQueryAction.do?aac001="+aac001,false,"");
	}
	
	function expPersonInfo(){
		
		if(!canSave){
			oidn.alert("请先查询，再导出数据！");
			return;
		}

		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	
	function getSignFromString(str,postion){	
		var pos1 = str.indexOf("ac61.a",postion);
		var pos2 = str.indexOf("rt",postion+1);
		var dto = {};
		if (pos1>=0 && pos2>=0 && pos2>pos1){
			dto.str = str.substring(pos1 + 6, pos2);
			dto.pos = pos2;
		}else{
			dto.str = "";
			dto.pos = pos2;
		}
		return dto;
	}


