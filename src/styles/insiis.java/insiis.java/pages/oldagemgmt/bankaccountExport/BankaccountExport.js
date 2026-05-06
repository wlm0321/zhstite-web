	var canSave = false;

	var fileNameSim = "银行开户人员导出";
	var sheetNameSim ="银行开户人员导出";
	var querySQLSim = "";
	var temp = "";
	var bank = "";
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;	
	}
	
	function doQuery(){
		
		bank=document.all.aae008.value;
	
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			temp = "('13')";
		}else if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			temp = "('11')";
		}else{
			alert("模块配置错误!");
			return;
		}
		
		var date=SysParam.pyym; 
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			var sql= "select ab01.aab001 ,ae10.aab004 ,ac01.aac001,ac01.eac001,ac01.aac003,ac01.aac007,ac01.aae135,ac01.aac004,ic10.aic161,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.eae007,ac60.aae008,ac61.txgz " 
				+"from Ac01 ac01,Ac60 ac60,Ic10 ic10,Ic09 ic09,Ab01 ab01,Ae10 ae10 "
				+"(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in "+temp+" group by c.aac001,c.eae003) ac61 "
				+"where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in "+temp+" "
				+"and ac60.aae116=0 and (ac60.aae010 is null or ac60.aae010='') and ac60.aae145='11' " 
				+"and  ab01.aaz001=ae10.aaz001  and  ac60.aaz001=ab01.aaz001  and ac60.eae003=ic10.aae140 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ic09.aae002= "+ date +" and ic09.aac001=ic10.aac001";	
			if(!bank==""){
				sql+=" and ac60.aae008 = "+ bank;					
			}	
			sql += " order by ab01.aab001,ac01.eac001";	
		}else{
			var sql = "select zgy,aab001,aab004,aac001,eac001,aac003,aac007,aae135,aac004,aic161,aic162,eae007,aae008,txgz,aae036 from ("
				+"select decode(ab03.aaz313,'0','张绮、丁莉','1','浦金明、楼灵霞','2','金维佳、黄云龙','3','李斌、舒畅','221土征') zgy,"
				+"ab01.aab001,ae10.aab004,ac01.aac001,ac01.eac001,ac01.aac003,ac01.aac007,ac01.aae135,ac01.aac004,ic10.aic161,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.eae007,ac60.aae008,ac61.txgz ,aa50.aae036 " 
				+"from Ac01 ac01,Ac60 ac60,Ic10 ic10,Ic09 ic09,Ab01 ab01,Ae10 ae10,Ab03 ab03,Aa50 aa50, "
				+"(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in "+temp+" group by c.aac001,c.eae003) ac61 "
				+"where aa50.aaz308=ic09.aaz308 and ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and (ac60.eae003='13' or ic10.eic081 is not null)"
				+"and ac60.aae116=0 and (ac60.aae010 is null or ac60.aae010='') and ac60.aae145='11' " 
				+"and  ab01.aaz001=ae10.aaz001 and ac60.aaz001=ab01.aaz001  and ac60.eae003=ic10.aae140 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ic09.aae002= "+ date +" and ic09.aac001=ic10.aac001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111'"
				+" union all "			
				+"select decode(ab03.aaz313,'0','张绮、丁莉','1','浦金明、楼灵霞','2','金维佳、黄云龙','3','李斌、舒畅','221土征') zgy,"
				+"ab01.aab001,ae10.aab004,ac01.aac001,ac01.eac001,ac01.aac003,ac01.aac007,ac01.aae135,ac01.aac004,'60',ic14.aic162,sbp_common.F_AddMonths(ic14.aic162,1) eae007,ic14.aae008,ic14.eic009 txgz ,aa50.aae036 "
				+"from Ac01 ac01,Ic14 ic14,Ab01 ab01,Ae10 ae10,Ab03 ab03,Aa50 aa50 "
				+"where aa50.aaz308=ic14.aaz308 and ac01.aac001=ic14.aac001 and not exists (select 1 from ac60 where aac001=ic14.aac001 and eae003='13') and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111' "
				+"and ab01.aaz001=ae10.aaz001 and ic14.aaz001=ab01.aaz001 and ic14.aae002="+ date +" AND (ic14.aae010 is null or ic14.aae010='')) where 1=1";
			if(!bank==""){
				sql+=" and aae008 = "+ bank;					
			}	
			
			var aab001 = document.all.aab001.value;
			if(aab001 !=null && aab001 != ""){
				sql = sql + " and aab001='"+aab001+"'";
			}
		
			var aaa111 = document.all.aaa111.value;
			if(aaa111 == "1"){
				sql = sql + " and zgy='张绮、丁莉'";
			}
			if(aaa111 == "2"){
				sql = sql + " and zgy='浦金明、楼灵霞'";
			}
			if(aaa111 == "3"){
				sql = sql + " and zgy='金维佳、黄云龙'";
			}
			if(aaa111 == "4"){
				sql = sql + " and zgy='李斌、舒畅'";
			}
			if(aaa111 == "5"){
				sql = sql + " and zgy='221土征'";
			}
			
			sql += " order by aab001,eac001";
		}
		
		//document.all.aae013.value = sql;
		var querySQL=sql;
	    var params = {};
    	params.querySQL = querySQL;
 	  	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);  
    	
    	
    	if(MDParam.param1 == "RTTRMT_CALC_GOV"){
    		querySQLSim = "select ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 身份证,"
    				+"(select aa10.aaa103 from V_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 银行行号,"
    				+" null  银行账号,"
    				+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别," 
    				+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别," 
    				+"to_char(ic10.aic162,'yyyy-MM-dd') 退休时间,ac60.eae007 待遇时间,ac01.aac007 参加工作时间,"  		
    				+"ac61.txgz 退休工资 " 
					+" from Ac01 ac01,Ac60 ac60,Ic10 ic10,Ic09 ic09,(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in "+temp+" group by c.aac001,c.eae003) ac61"
					+" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in "+temp+" "
					+" and ic09.aac001=ic10.aac001 and ic09.aae002= " + date +"  "
					+" and ac60.aae116=0 and (ac60.aae010 is null or ac60.aae010='') and ac60.aae145='11'" 
					+" and ac60.eae003=ic10.aae140  and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ic09.aae002= "+ date +" and ic09.aac001=ic10.aac001";	
    		if(!bank==""){
				querySQLSim+=" where ac60.aae008 = "+ bank;					
			}	
			querySQLSim += " order by ac01.eac001";	
    	}else{
    		querySQLSim = "select zgy 专管员,aab001 单位编码,aab004 单位名称,eac001 社保编码,aac003 姓名,aae135 身份证,"
				+"(select aa10.aaa103 from V_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=aae008) 银行行号,"
    			+" null  银行账号,"
    			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=aac004) 性别," 
    			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=aic161) 退休类别," 
    			+"aic162 退休时间,eae007 待遇时间,aac007 参加工作时间,txgz 退休工资 ,aae036 经办时间  from (" 
				+"select decode(ab03.aaz313,'0','张绮、丁莉','1','浦金明、楼灵霞','2','金维佳、黄云龙','3','李斌、舒畅','221土征') zgy,"
				+"ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aae135,ac60.aae008,ac01.aac004,ic10.aic161,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.eae007,ac01.aac007,ac61.txgz,aa50.aae036 " 
				+"from Aa50 aa50,Ac01 ac01,Ac60 ac60,Ic10 ic10,Ic09 ic09,Ab01 ab01,Ae10 ae10,Ab03 ab03, "
				+"(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in "+temp+" group by c.aac001,c.eae003) ac61 "
				+"where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and (ac60.eae003='13' or ic10.eic081 is not null)"
				+"and ac60.aae116=0 and (ac60.aae010 is null or ac60.aae010='') and ac60.aae145='11' " 
				+"and ab01.aaz001=ae10.aaz001 and ac60.aaz001=ab01.aaz001 "
				+"and aa50.aaz308=ic09.aaz308 and ac60.eae003=ic10.aae140 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ic09.aae002= "+ date +" and ic09.aac001=ic10.aac001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111'"
				+" union all "			
				+"select decode(ab03.aaz313,'0','张绮、丁莉','1','浦金明、楼灵霞','2','金维佳、黄云龙','3','李斌、舒畅','221土征') zgy,"
				+"ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aae135,ic14.aae008,ac01.aac004,'60',ic14.aic162,sbp_common.F_AddMonths(ic14.aic162,1) eae007,ac01.aac007,ic14.eic009 txgz,aa50.aae036 "
				+"from Ac01 ac01,Ic14 ic14,Ab01 ab01,Ae10 ae10,Ab03 ab03,Aa50 aa50 "
				+"where aa50.aaz308=ic14.aaz308  and ac01.aac001=ic14.aac001 and not exists (select 1 from ac60 where aac001=ic14.aac001 and eae003='13') and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111'"
				+"and ab01.aaz001=ae10.aaz001 and ic14.aaz001=ab01.aaz001 and ic14.aae002="+ date +" AND (ic14.aae010 is null or ic14.aae010='')) where 1=1";
			if(!bank==""){
				querySQLSim+=" and aae008 = "+ bank;					
			}	
			
			var aab001 = document.all.aab001.value;
			if(aab001 !=null && aab001 != ""){
				querySQLSim = querySQLSim + " and aab001='"+aab001+"'";
			}
		
			var aaa111 = document.all.aaa111.value;
			if(aaa111 == "1"){
				querySQLSim = querySQLSim + " and zgy='张绮、丁莉'";
			}
			if(aaa111 == "2"){
				querySQLSim = querySQLSim + " and zgy='浦金明、楼灵霞'";
			}
			if(aaa111 == "3"){
				querySQLSim = querySQLSim + " and zgy='金维佳、黄云龙'";
			}
			if(aaa111 == "4"){
				querySQLSim = querySQLSim + " and zgy='李斌、舒畅'";
			}
			if(aaa111 == "5"){
				querySQLSim = querySQLSim + " and zgy='221土征'";
			}
			
			querySQLSim += " order by eac001";
    	}
		//document.all.aae013.value = sql;
		canSave = true;
	}

	function expPersonInfo(){
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}		
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}	

