
	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;

	var fileNameSim = "退休人员基本档案信息查询";
	var sheetNameSim = "退休人员基本档案信息查询";
	var querySQLSim = "";
	
	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
		
		var sql = "select ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,"
			+"floor(nvl(ac01.aac007,0)/10000)||'-'||floor(mod(nvl(ac01.aac007,0),10000)/100)||'-'||mod(nvl(ac01.aac007,0),100) aac007,"
			+"to_char(ic10.aic162,'yyyy-MM-dd') aic162,"
			+"ic10.aic161,ac60.eae007,"
			+"floor((ic10.aae200+ic10.aae201)/12)||'年'||mod((ic10.aae200+ic10.aae201),12)||'月' month,"
			+"ac61.txgz salary,ac61.tcn salary1,"
			+"ab01.aab001,ae10.aab004,ac01.aae005,(Select aac156 From ac10 Where aac155='EAC101' And aac001=ac01.aac001) eac101,ac01.aae006"
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10,"
			+"(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn ";
      		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=RT",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
    	if(rs == undefined){
    		return;
    	}    
    	
    	var sql1="";
    	
    	var eae031 = rs.eae031;
    	arrayStore = rs.listData;
    	
		var dto = getSignFromString(eae031,0);
		while(dto.str != ""){
			sql1 = sql1+",sum(decode(a.aaa036,'"+dto.str+"',a.aae019,0)) a"+dto.str+"rt";
			var pos = dto.pos;
			dto = getSignFromString(eae031,pos);
		}			
       		
		sql1 += " from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in ('10','11','12','13') and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61"	
		sql1 += " where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in ('10','11','12','13') and ac60.eae003=ic10.aae140 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) ";	
		sql += sql1;
		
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
			+"to_char(ic10.aic162,'yyyy-MM-dd') 退休日期,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别," 
			+"ac60.eae007 享受开始年月,"
			+"floor((ic10.aae200+ic10.aae201)/12)||'年'||mod((ic10.aae200+ic10.aae201),12)||'月' 缴费年限,"
			+"ac61.txgz 退休工资,ac61.tcn 统筹内退休工资,"
			+"ab01.aab001 单位编码,ae10.aab004 单位名称,ac01.aae005 联系电话,(Select aac156 From ac10 Where aac155='EAC101' And aac001=ac01.aac001) 手机,ac01.aae006 地址"
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10,"
			+"(select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn "
       		+sql1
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


