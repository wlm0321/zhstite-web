
	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;

	var fileNameSim = "供养人员基本档案信息查询";
	var sheetNameSim = "供养人员基本档案信息查询";
	var querySQLSim = "";
	
	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
		
		var sql = "select ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,"
			+"floor(nvl(ac01.aac007,0)/10000)||'-'||floor(mod(nvl(ac01.aac007,0),10000)/100)||'-'||mod(nvl(ac01.aac007,0),100) aac007,"
			+"ac60.eae007,ac60.eae008,ac62.eac049,ac62.aae144,"
			+"(select nvl(sum(ac61.aae019),0) from Ac61 ac61 where ac61.aac001=ac60.aac001 and ac61.aaa036 in (select aa17.aaa036 from Aa17 aa17 where aa17.eae003=ac60.eae003) and "+temp_date+">=ac61.aae041 and ("+temp_date+"<=ac61.aae042 or ac61.aae042 is null)) salary,"
			+"(select a.aac003 from Ac01 a where a.aac001=ac62.aaz253) aaz253,"
			+"ab01.aab001,ae10.aab004,ac01.aae005,ac01.aae006"
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ac62 ac62"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001 and ac60.eae003 in ('90','91','92','93') and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001";	
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=SP",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
    	if(rs == undefined){
    		return;
    	}    
    	
    	var eae031 = rs.eae031;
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
    	
    	querySQLSim = "select ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码," 
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别," 
			+"floor(nvl(ac01.aac007,0)/10000)||'-'||floor(mod(nvl(ac01.aac007,0),10000)/100)||'-'||mod(nvl(ac01.aac007,0),100) 参加工作日期,"
			+"ac60.eae007 享受开始年月,"
			+"ac60.eae008 享受结束年月,"
		//	+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE140' and aa10.aaa102=ac62.aae140) 险种类型,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAC049' and aa10.aaa102=ac62.eac049) 供养类型," 
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE144' and aa10.aaa102=ac62.aae144) 供养关系,"  
			+"(select nvl(sum(ac61.aae019),0) from Ac61 ac61 where ac61.aac001=ac60.aac001 and ac61.aaa036 in (select aa17.aaa036 from Aa17 aa17 where aa17.eae003=ac60.eae003) and "+temp_date+">=ac61.aae041 and ("+temp_date+"<=ac61.aae042 or ac61.aae042 is null)) 退休工资,"
			+"(select a.aac003 from Ac01 a where a.aac001=ac62.aaz253) 死亡人员,"
			+"ab01.aab001 单位编码,ae10.aab004 单位名称,ac01.aae005 联系电话,ac01.aae006 地址"
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ac62 ac62"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001 and ac60.eae003 in ('90','91','92','93') and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 "	
			+"and "
			+eae031
			+" order by ab01.aab001,ac01.eac001";
		
		canSave = true;	
			
	}
	
	function expPersonInfo(){
		
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}

		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	


