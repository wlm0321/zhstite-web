
	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;
	var model="0";

	var fileNameSim = "预发人员信息查询";
	var sheetNameSim = "预发人员信息查询";
	var querySQLSim = "";
	
	function canBenefitPause(response){
		document.all.aac001.value=response.aac001;
	}
	
//	function doChange(response){
//    	document.all.aaz001.value=response.data.aaz001;	
//	}
	
	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
		
		var sql = "select hz,aac001,aaz001,aab001,aab004,eac001,aac003,aae135,aac004,month,aae116,aic161,aic162,yfje,salary,yzylj,bfje,ffze,eic072,eic071 from (";
				 
		var sql1 ="select '预发人员' hz,ic09.aac001,ab01.aaz001,ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,"
				+" decode(nvl((ic09.aae200+ic09.aae201),0),0,'',decode(sign(mod((ic09.aae200+ic09.aae201),12)-9),1,floor((ic09.aae200+ic09.aae201)/12)||'.'||mod((ic09.aae200+ic09.aae201),12),floor((ic09.aae200+ic09.aae201)/12)||'.0'||mod((ic09.aae200+ic09.aae201),12))) month,"
				+" ac60.aae116,ic09.aic161,to_char(ic09.aic162,'yyyy-MM') aic162,ac61.txgz yfje,0 salary,0 yzylj,0 bfje,0 ffze,ic09.eic072,decode(ic09.eic071,'0','',ic09.eic071) eic071"
				+" from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic09 ic09,Ac60 ac60,"
				+" (select c.aac001,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c,ic09 d where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003='10'"
				+" and c.aac001=d.aac001 and d.aae140='10' and d.eie001='1' and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001) ac61"
				+" where ic09.eie001='1' and ic09.aae140='10' and ic09.aac001=ac01.aac001 and ic09.aae199=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ic09.aac001=ac61.aac001"
				+" and ic09.aac001=ac60.aac001 and ac60.eae003='10' and ic09.aac001 not in (select t.aac001 from ic09 t where t.eie001='0' and t.aae140='10')";
				
		var sql2 =" select '计发未审核' hz,ic09.aac001,ab01.aaz001,ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,"
				+" decode(nvl((ic09.aae200+ic09.aae201),0),0,'',decode(sign(mod((ic09.aae200+ic09.aae201),12)-9),1,floor((ic09.aae200+ic09.aae201)/12)||'.'||mod((ic09.aae200+ic09.aae201),12),floor((ic09.aae200+ic09.aae201)/12)||'.0'||mod((ic09.aae200+ic09.aae201),12))) month,"
				+" ac60.aae116,ic09.aic161,to_char(ic09.aic162,'yyyy-MM') aic162,"
				+" nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia003='1001' and eia004='4050'),0) yfje,"
				+" ic09.eic009 salary,"
				+" (ic09.eic009-nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia003='1001' and eia004='4050'),0)) yzylj,"
				+" ic09.eac063 bfje,(select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia003='1001' and eia004='4130') ffze,ic09.eic072,decode(ic09.eic071,'0','',ic09.eic071) eic071"
				+" from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic09 ic09,Aa50 aa50,Ac60 ac60,Ae02 ae02"
				+" where ic09.eie001='0' and ic09.aae140='10' and ic09.aac001=ac01.aac001 and ic09.aae199=ab01.aaz001 and ab01.aaz001=ae10.aaz001"
				+" and ic09.aac001=ac60.aac001 and ac60.eae003='10' and ic09.aac001 in (select t.aac001 from ic09 t where t.eie001='1' and t.aae140='10') and ic09.aaz308=aa50.aaz308 and aa50.aae016='0'"
				+" and ic09.aaz002=ae02.aaz002 and ae02.aaa121 in ('I10002','I10038')";
			
		var sql3 =" select '计发人员' hz,ic09.aac001,ab01.aaz001,ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,"
				+" decode(nvl((ic09.aae200+ic09.aae201),0),0,'',decode(sign(mod((ic09.aae200+ic09.aae201),12)-9),1,floor((ic09.aae200+ic09.aae201)/12)||'.'||mod((ic09.aae200+ic09.aae201),12),floor((ic09.aae200+ic09.aae201)/12)||'.0'||mod((ic09.aae200+ic09.aae201),12))) month,"
				+" ac60.aae116,ic09.aic161,to_char(ic09.aic162,'yyyy-MM') aic162,"
				+" nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia003='1001' and eia004='4050'),0) yfje,"
				+" ic09.eic009 salary,"
				+" (ic09.eic009-nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia003='1001' and eia004='4050'),0)) yzylj,"
				+" ic09.eac063 bfje,(select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia003='1001' and eia004='4130') ffze,ic09.eic072,decode(ic09.eic071,'0','',ic09.eic071) eic071"
				+" from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic09 ic09,Aa50 aa50,Ac60 ac60,Ae02 ae02"
				+" where ic09.eie001='0' and ic09.aae140='10' and ic09.aac001=ac01.aac001 and ic09.aae199=ab01.aaz001 and ab01.aaz001=ae10.aaz001"
				+" and ic09.aac001=ac60.aac001 and ac60.eae003='10' and ic09.aac001 in (select t.aac001 from ic09 t where t.eie001='1' and t.aae140='10') and ic09.aaz308=aa50.aaz308 and aa50.aae016='1'"
				+" and ic09.aaz002=ae02.aaz002 and ae02.aaa121='I10002'"; 
						
			
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			sql1 = sql1 + " and ac01.aac001="+aac001;
			sql2 = sql2 + " and ac01.aac001="+aac001;
			sql3 = sql3 + " and ac01.aac001="+aac001;
		}
		
		
		var aae001 = document.all.aae001.value;
		if(aae001 !=null && aae001 != ""){
			sql1 = sql1 + " and to_char(ic09.aic162,'yyyy')='"+aae001+"'";
			sql2 = sql2 + " and to_char(ic09.aic162,'yyyy')='"+aae001+"'";
			sql3 = sql3 + " and to_char(ic09.aic162,'yyyy')='"+aae001+"'";
		}
			
		
//		var aaz001 = document.all.aaz001.value;
//		if(aaz001 !=null && aaz001 != ""){
//			sql1 = sql1 + " and ab01.aaz001="+aaz001;
//			sql2 = sql2 + " and ab01.aaz001="+aaz001;
//			sql3 = sql3 + " and ab01.aaz001="+aaz001;
//		}
		
		var aaa111 = document.all.aaa111.value;
		if(aaa111 != null && aaa111 != ""){
			sql1 = sql1 + " and ab01.aaz001 in (select aaz001 from ab03 ab03 where ab03.aaz312='AAA111' and aaz313='"+aaa111+"')";
			sql2 = sql2 + " and ab01.aaz001 in (select aaz001 from ab03 ab03 where ab03.aaz312='AAA111' and aaz313='"+aaa111+"')";
			sql3 = sql3 + " and ab01.aaz001 in (select aaz001 from ab03 ab03 where ab03.aaz312='AAA111' and aaz313='"+aaa111+"')";
			
		}
//		if(aaa111 == "1"){
//			sql1 = sql1 + " and ab01.eab009 in ('16','07','08','02','15','103','108')";
//			sql2 = sql2 + " and ab01.eab009 in ('16','07','08','02','15','103','108')";
//			sql3 = sql3 + " and ab01.eab009 in ('16','07','08','02','15','103','108')";
//		}
//		if(aaa111 == "2"){
//			sql1 = sql1 + " and (ab01.eab009 in ('17','09','03','20','10','04','100','105','201','11','06','01','101','202') or ae10.aab301='330403')";
//			sql2 = sql2 + " and (ab01.eab009 in ('17','09','03','20','10','04','100','105','201','11','06','01','101','202') or ae10.aab301='330403')";
//			sql3 = sql3 + " and (ab01.eab009 in ('17','09','03','20','10','04','100','105','201','11','06','01','101','202') or ae10.aab301='330403')";
//		}
//		if(aaa111 == "3"){
//			sql1 = sql1 + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202')))";
//			sql2 = sql2 + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202')))";
//			sql3 = sql3 + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202')))";
//		}
		
		
		var querySQL = sql+sql1+" union all "+sql2+" union all "+sql3+")";
    	querySQL += " order by aaz001,eac001";
	
    	var params = {};
    	params.querySQL = querySQL;
//    	odin.alert(querySQL);
    	//
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	
    	querySQLSim = "select hz 人员类型,aab001 单位编码,aab004 单位名称,eac001 社保编码,aac003 姓名,aae135 证件号码," 
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=aac004) 性别,"
    		+" month 累计缴费年限,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE116' and aa10.aaa102=aae116) 发放状态,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=aic161) 退休类别,"
    		+" aic162 退休时间,"
    		+" yfje 预发金额,salary 计发金额,yzylj 月增养老金,bfje 补发金额,ffze 特殊工种一次性补贴,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC072' and aa10.aaa102=eic072) 人员类别,"
    		+" (select decode(aa10.aaa103,'正常','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC071' and aa10.aaa102=eic071) 低保标志 from (";
		
		
		querySQLSim = querySQLSim+sql1+" union all "+sql2+" union all "+sql3+") order by hz,aab001,eac001";
	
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
    	odin.loadPageInTab("4028c97d16c1948e0116c20bacc00002","/pages/oldagemgmt/archivesquery/OpenArchivesQueryAction.do?method=RTTRMT_CALC_CORP&aac001="+aac001,false,"");
	}
	
	function expPersonInfo(){
		
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}

		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}


