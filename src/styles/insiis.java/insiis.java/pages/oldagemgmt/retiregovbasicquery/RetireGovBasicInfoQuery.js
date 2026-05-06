
	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;
	var model="0";

	var fileNameSim = "退休基本档案信息查询";
	var sheetNameSim = "退休基本档案信息查询";
	var querySQLSim = "";
	
	function canBenefitPause(response){
		document.all.aac001.value=response.aac001;
	}
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;	
	}
	
	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
		
		//alert(temp_date);
		
		var sql_total = "select aaz001,aab001,aab004,aac001,eac001,aac003,aae135,aac006,aac004,aac007,aic162,aic161,aae042,"
			+"aae008,aae010,aae116,(salary+nvl(lsxff,0)) ffze,salary,lsxff,salary1,A119062tz a119062tz,A119061tz a119061tz,eac152,eic027,month,eae035,"
			+"aae005,aae006,aae007,eaz049,eic090,eic091,eic092,eic033,eic073,eic037,aaa154,aac054,aae013 from (";	
		
		var sql1 = "(select ac60.aaz001,ab01.aab001,ae10.aab004,"
			+" ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,"
			+" floor(ac01.aac006/10000)||'-'||substr(ac01.aac006,5,2) aac006,"
			+" decode(nvl(ac01.aac007,''),'','',floor(nvl(ac01.aac007,0)/10000)||'-'||substr(ac01.aac007,5,2)) aac007,"
			+" to_char(ic10.aic162,'yyyy-MM') aic162,ic10.aic161,"
			+" ac60.aae008,ac60.aae010,ac60.aae116,"
			+" nvl((select floor(max(t.aae042)/100)||'-'||substr(max(t.aae042),5,2) from ic05 t where t.eac044 in ('05','06','11','12') and t.aae140=ic10.aae140 and t.aac001=ic10.aac001 and Rownum=1),'') aae042," 
			+" ac61.txgz salary,"
			+" nvl((select nvl(sum(t.eac046),0) from ac82 t where t.aac001=ac60.aac001 and t.eae003='11' and t.eaz035=0 and t.eae014='1' and t.aae002="+SysParam.pyym+"),0) lsxff,"
			+" ac61.salary1 salary1,"
			+" ac61.A119062tz A119062tz,"
    		+" ac61.A119061tz A119061tz,"
			+" ic10.eac152,"
			+" decode(nvl(ic10.eic027,0),0,'',decode(sign(mod(ic10.eic027,12)-9),1,floor(ic10.eic027/12)||'.'||mod(ic10.eic027,12),floor(ic10.eic027/12)||'.0'||mod(ic10.eic027,12))) eic027,"
			+" decode(nvl((ic10.aae200+ic10.aae201),0),0,'',decode(sign(mod((ic10.aae200+ic10.aae201),12)-9),1,floor((ic10.aae200+ic10.aae201)/12)||'.'||mod((ic10.aae200+ic10.aae201),12),floor((ic10.aae200+ic10.aae201)/12)||'.0'||mod((ic10.aae200+ic10.aae201),12))) month,"
			+" ic10.eae035,ac60.aae005,ac60.aae006,ac60.aae007,ac60.eaz049,"
			+" decode(ic10.eic090,'0','',ic10.eic090) eic090,"
			+" decode(ic10.eic091,'0','',ic10.eic091) eic091,"
			+" decode(ic10.eic092,'0','',ic10.eic092) eic092,"
			+" decode(ic10.eic033,'0','',ic10.eic033) eic033,"
			+" ic10.eic073 eic073,"
			+" ic10.eic037 eic037,"
			+" decode(ic10.aaa154,'000','',ic10.aaa154) aaa154,"
			+" decode(nvl(ic10.aac054,''),'','',to_char(ic10.aac054,'yyyy-MM')) aac054,"
			+" ic10.aae013";
			
		var sql2 = "(select 0 aaz001,'汇总' aab001,'共'||count(ac01.aac001)||'人' aab004,0 aac001,'' eac001,'' aac003,'' aae135,'' aac006,'' aac004,'' aac007,'' aic162,'' aic161,"
			+" '' aae008,'' aae010,'' aae116,'' aae042,sum(ac61.txgz) salary,sum((select nvl(sum(t.eac046),0) from ac82 t where t.aac001=ac60.aac001 and t.eae003='11' and t.eaz035=0 and t.eae014='1' and t.aae002="+SysParam.pyym+")) lsxff,sum(ac61.salary1) salary1,sum(ac61.A119062tz) A119062tz,sum(ac61.A119061tz) A119061tz,"
			+" '' eac152,'' eic027,'' month,'' eae035,'' aae005,'' aae006,'' aae007,'' eaz049,'' eic090,'' eic091,'' eic092,'' eic033,'' eic073,'' eic037,'' aaa154,'' aac054,'' aae013";
			
		var sql=" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10,"
			+" (select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,sum(decode(b.aaa036,'111801',a.aae019,0)) A111801tz,sum(decode(b.aaa036,'111022',a.aae019,0)) A111022tz,sum(decode(b.aaa036,'119061',0,'119062',0,'111801',0,a.aae019)) salary1,sum(decode(b.aaa036,'119062',a.aae019,0)) A119062tz,sum(decode(b.aaa036,'119061',a.aae019,0)) A119061tz "
			+" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='11'"
			+" and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003='11' and ac60.eae003=ic10.aae140 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001"
			+" and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+)";
		
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			sql = sql + " and ac60.aac001="+aac001;
		}	
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 !=null && aaz001 != ""){
			sql = sql + " and ac60.aaz001="+aaz001;
		}
		
		var eic037 = document.all.eic037.value;
		
		if(eic037 != null && eic037 != "")
		{
			
			sql = sql + " and ic10.eic037="+eic037;
		}
	
		var aae116 = document.all.aae116.value;
		if(aae116 !=null && aae116 != ""){
			if(aae116=='0'){
				sql = sql + " and (ac60.aae116='0' or (ac60.aae116='2' and ac60.aac001 in (select t.aac001 from ic05 t where t.aae002="+temp_date+" and t.aae042="+temp_date+" and t.eac044 in ('05','06','11','12'))))";
			}
			if(aae116=='1'){
				sql = sql + " and ac60.aae116='"+aae116+"'";
			}
			if(aae116=='2'){
				sql = sql + " and ac60.aae116='"+aae116+"'";
			}
		}
		
		
		var eae031="";
		if(model=='1'){
			eae031="";
		}else{
			var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=RT1",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
    		if(rs == undefined){
    			return;
    		}    
    	
    		eae031 = rs.eae031;
    		arrayStore = rs.listData;
		}
		
		
		if(eae031==null || eae031==""){
			sql = sql+") ";
		}else{
			sql = sql+" and "+rs.eae031+") ";
		}
		
		var querySQL = sql_total+sql1+sql+" union all "+sql2+sql+")";
    	querySQL += " order by aaz001,eac001";
		
		//odin.alert(querySQL);
    	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	model="0";
    	
    	querySQLSim = "select ab01.aab001 单位编码,ae10.aab004 单位名称,ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码," 
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别,"
    		+" floor(ac01.aac006/10000)||'-'||substr(ac01.aac006,5,2) 出生日期,"
    		+" floor(nvl(ac01.aac007,0)/10000)||'-'||substr(ac01.aac007,5,2) 工作时间,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别,"
    		+" to_char(ic10.aic162,'yyyy-MM') 退休时间,"
    		+" (select aa10.aaa103 from V_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 委托银行,"
    		+" ac60.aae010 银行账号,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE116' and aa10.aaa102=ac60.aae116) 发放状态,"
    		+" nvl((select floor(max(t.aae042)/100)||'-'||substr(max(t.aae042),5,2) from ic05 t where t.eac044 in ('05','06','11','12') and t.aae140=ic10.aae140 and t.aac001=ic10.aac001 and Rownum=1),'') 终止年月," 
    		+" ac61.txgz+nvl((select nvl(sum(t.eac046),0) from ac82 t where t.aac001=ac60.aac001 and t.eae003='11' and t.eaz035=0 and t.eae014='1' and t.aae002="+SysParam.pyym+"),0) 发放总额,"
    		+" ac61.txgz 月基本养老金,"
			+" nvl((select nvl(sum(t.eac046),0) from ac82 t where t.aac001=ac60.aac001 and t.eae003='11' and t.eaz035=0 and t.eae014='1' and t.aae002="+SysParam.pyym+"),0) 临时性发放,"	
    		+" ac61.salary1 去除补贴后养老金,"
    		+" ac61.A119062tz 事业预发补贴450,"
    		+" ac61.A119061tz 嘉人薪2010113号,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAC152' and aa10.aaa102=ic10.eac152) 人员类别,"
			+" decode(nvl(ic10.eic027,0),0,'',decode(sign(mod(ic10.eic027,12)-9),1,floor(ic10.eic027/12)||'.'||mod(ic10.eic027,12),floor(ic10.eic027/12)||'.0'||mod(ic10.eic027,12))) 连续工龄,"
			+" decode(nvl((ic10.aae200+ic10.aae201),0),0,'',decode(sign(mod((ic10.aae200+ic10.aae201),12)-9),1,floor((ic10.aae200+ic10.aae201)/12)||'.'||mod((ic10.aae200+ic10.aae201),12),floor((ic10.aae200+ic10.aae201)/12)||'.0'||mod((ic10.aae200+ic10.aae201),12))) 累计缴费年限,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAE035' and aa10.aaa102=ic10.eae035) 离休二费,"
    		+" ac60.aae005 联系电话,ac60.aae006 家庭地址,ac60.aae007 邮编,ac60.eaz049 异地发放银行,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC090' and aa10.aaa102=ic10.eic090) 行政职务,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC091' and aa10.aaa102=ic10.eic091) 技术职称,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC092' and aa10.aaa102=ic10.eic092) 技术等级,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC033' and aa10.aaa102=ic10.eic033) 市属事业单位离休人员,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC073' and aa10.aaa102=ic10.eic073) 机关工勤人员,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC037' and aa10.aaa102=ic10.eic037) 事改企人员,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='AAA154' and aa10.aaa102=ic10.aaa154) 荣誉级别,"
    		+" decode(nvl(ic10.aac054,''),'','',to_char(ic10.aac054,'yyyy-MM')) 荣誉时间,"
			+" ic10.aae013 备注 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10,"
			+" (select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,sum(decode(b.aaa036,'111801',a.aae019,0)) A111801tz,sum(decode(b.aaa036,'119062',a.aae019,0)) A119062tz,sum(decode(b.aaa036,'119061',a.aae019,0)) A119061tz,sum(decode(b.aaa036,'111022',a.aae019,0)) A111022tz,sum(decode(b.aaa036,'119061',0,'119062',0,'111801',0,a.aae019)) salary1"
			+" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='11'"
			+" and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003='11' and ac60.eae003=ic10.aae140 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+)";
		
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			querySQLSim = querySQLSim + " and ac60.aac001="+aac001;
		}	
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 !=null && aaz001 != ""){
			querySQLSim = querySQLSim + " and ac60.aaz001="+aaz001;
		}
		
		var aae116 = document.all.aae116.value;
		if(aae116 !=null && aae116 != ""){
			if(aae116=='0'){
				querySQLSim = querySQLSim + " and (ac60.aae116='0' or (ac60.aae116='2' and ac60.aac001 in (select t.aac001 from ic05 t where t.aae002="+temp_date+" and t.aae042="+temp_date+" and t.eac044 in ('05','06','11','12'))))";
			}
			if(aae116=='1'){
				querySQLSim = querySQLSim + " and ac60.aae116='"+aae116+"'";
			}
			if(aae116=='2'){
				querySQLSim = querySQLSim + " and ac60.aae116='"+aae116+"'";
			}
		}
		
		if(eae031 != null && eae031 != ""){
			querySQLSim += " and "+rs.eae031;
		}
		
		querySQLSim += " order by ab01.aab001,ac01.eac001";	
		
		//odin.alert(querySQLSim);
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
    	odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_GOV&aac001="+aac001,false,"");
	}
	
	function expPersonInfo(){
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function doQuery1(){
		model="1";
		doQuery();
	}


