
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
		
		var sql_total = "select zgy,aab301,aaz001,aab001,aab004,dweab009,aac001,eac001,aac003,aae135,aac006,aac004,aic334,aac007,aic162,aic161,aae042, "
			+"aae008,aae010,aae116,eae003,aaz289,eic020,month,eic016,eic017,aic165,aic167,"
			+"aae005,aae006,aae007,eaz049,eab009,eab030,eic112,yjbylj,salary,bfje,(nvl(salary,0)+nvl(bfje,0)) ffze,eic072,eic071,aac014,eic026,aaa154,aac054,aac020,aaa152,eic024,eic025, eic028,eic034,eic035,eic036,aae013,eic081,eac304,eic083,eac310,eic097,tda002 from (";	
		
		//var sql1 = "(select decode(sbp_benefitpay.F_getZGY(ab01.aaz001),'1','张绮、王牡红','2','浦金明、楼灵霞','章寿发、金维佳') zgy,ac60.aaz001,ab01.aab001,ae10.aab004,"
		var sql1 = "(select decode(ab03.aaz313,'0','张绮、丁莉','1','浦金明、楼灵霞','2','金维佳、黄云龙','3','李斌、舒畅','221土征') zgy,ae10.aab301 aab301, ac60.aaz001,ab01.aab001,ae10.aab004,sbp_public.f_get_codeview('EAB009',ab01.eab009) dweab009,"
			+" ac01.aac001,ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,to_char(ac01.aac006) aac006,"
			//+" floor(ac01.aac006/10000)||'-'||substr(ac01.aac006,5,2) aac006," 
			//+" decode(nvl(ac01.aac006,''),'','',to_char(to_date(ac01.aac006,'yyyyMMdd'),'yyyyMMdd')) aac006,"
			+" decode(nvl(ic10.aic334,''),'','',floor(ic10.aic334/10000)||'-'||substr(ic10.aic334,5,2)) aic334,"
			+" decode(nvl(ac01.aac007,''),'','',floor(nvl(ac01.aac007,0)/10000)||'-'||substr(ac01.aac007,5,2)) aac007,"
			+" to_char(ic10.aic162,'yyyyMMdd') aic162,ic10.aic161,"
			+" nvl((select floor(max(t.aae042)/100)||'-'||substr(max(t.aae042),5,2) from ic05 t where t.eac044 in ('05','06','11','12') and t.aae140=ic10.aae140 and t.aac001=ic10.aac001 and Rownum=1),'') aae042," 
			+" ac60.aae008,ac60.aae010,ac60.aae116,ac60.eae003,ic10.eic019 aaz289,"
			+" decode(nvl(ic10.eic020,0),0,'',decode(sign(mod(ic10.eic020,12)-9),1,floor(ic10.eic020/12)||'.'||mod(ic10.eic020,12),floor(ic10.eic020/12)||'.0'||mod(ic10.eic020,12))) eic020,"
			//+" decode(nvl((ic10.aae200+ic10.aae201),0),0,'',decode(sign(mod((ic10.aae200+ic10.aae201),12)-9),1,floor((ic10.aae200+ic10.aae201)/12)||'.'||mod((ic10.aae200+ic10.aae201),12),floor((ic10.aae200+ic10.aae201)/12)||'.0'||mod((ic10.aae200+ic10.aae201),12))) month,"
			+" decode(nvl((ic10.eic022),0),0,'',decode(sign(mod((ic10.eic022),12)-9),1,floor((ic10.eic022)/12)||'.'||mod((ic10.eic022),12),floor((ic10.eic022)/12)||'.0'||mod((ic10.eic022),12))) month, "

			+" decode(nvl(ic10.eic016,0),0,'',decode(sign(mod(ic10.eic016,12)-9),1,floor(ic10.eic016/12)||'.'||mod(ic10.eic016,12),floor(ic10.eic016/12)||'.0'||mod(ic10.eic016,12))) eic016,"
			+" decode(ic10.eic071,'0','',ic10.eic017)||'' eic017,ic10.aic165||'' aic165,round(ic10.aic165*ic10.aic167,2)||'' aic167,"
			+" ac60.aae005,ac60.aae006,ac60.aae007,ac60.eaz049,ac60.eab009,ac60.eab030,ic10.eic112,"
			+" decode(ic10.aic161,'10',decode(sign(ac61.eac046-119),-1,0,ac61.eac046-119)+nvl((select aae019 from lxry where aac001=ac01.aac001),0),'28',decode(sign(ac61.eac046-110.5),-1,0,ac61.eac046-110.5)+nvl((select aae019 from lxry where aac001=ac01.aac001),0),ac61.yjbylj) yjbylj,"
			+" ac61.txgz salary,"
			//+" (select nvl(sum(a.eac046),0) from Ac82 a where a.aac001=ac60.aac001 and a.eae003=ac60.eae003 and a.eae014='1' and a.aae145='11' and a.aae002="+temp_date+") bfje," 
			+" nvl(x.bfje,0) bfje,"
			+" ic10.eic072,decode(ic10.eic071,'0','',ic10.eic071) eic071,"
			+" decode(ic10.aac014,'0','',ic10.aac014) aac014,"
			+" ic10.eic026,"
			+" decode(ic10.aaa154,'000','',ic10.aaa154) aaa154,"
			+" decode(nvl(ic10.aac054,''),'','',to_char(ic10.aac054,'yyyy-MM')) aac054,"
			+" decode(ic10.aac020,'0','',ic10.aac020) aac020,"
			+" decode(ic10.aaa152,'00','',ic10.aaa152) aaa152,"
			+" decode(ic10.eic024,'0','',ic10.eic024) eic024,"
			+" decode(ic10.eic081,'0','',ic10.eic081) eic081,"
			+" decode(ic10.eic025,'0','',ic10.eic025) eic025,"
			+" decode(ic10.eic028,'0','',ic10.eic028) eic028,"
			+" decode(ic10.eic034,'0','',ic10.eic034) eic034,"
			+" decode(ic10.eic035,'0','',ic10.eic035) eic035,"
			+" decode(ic10.eic036,'0','',ic10.eic036) eic036,"
			+" ic10.aae013,"
			+" decode(nvl((ic10.eic083),0),0,'',decode(sign(mod((ic10.eic083),12)-9),1,floor((ic10.eic083)/12)||'.'||mod((ic10.eic083),12),floor((ic10.eic083)/12)||'.0'||mod((ic10.eic083),12))) eic083, "
			+" decode(nvl((ic10.eac304),0),0,'',decode(sign(mod((ic10.eac304),12)-9),1,floor((ic10.eac304)/12)||'.'||mod((ic10.eac304),12),floor((ic10.eac304)/12)||'.0'||mod((ic10.eac304),12))) eac304, "
			+" ic10.eac310,"
			+" decode(nvl((ic10.eic097),0),0,'',decode(sign(mod((ic10.eic097),12)-9),1,floor((ic10.eic097)/12)||'.'||mod((ic10.eic097),12),floor((ic10.eic097)/12)||'.0'||mod((ic10.eic097),12))) eic097,ic10.tda002 "
			;
			
		var sql2 = "(select '' zgy,'' aab301,0 aaz001,'汇总' aab001,'共'||count(ac01.aac001)||'人' aab004,'' eab009,0 aac001,'' eac001,'' aac003,'' aae135,'' aac006,'' aac004,'' aic334,'' aac007,'' aic162,'' aic161,'' aae042,"
			+" '' aae008,'' aae010,'' aae116,'' eae003,'' aaz289,'' eic020,'' month,'' eic016,'' eic017,'' aic165,'' aic167,"
			+" '' aae005,'' aae006,'' aae007,'' eaz049,'' eab009,'' eab030,Sum(ic10.Eic112) eic112," 
			+" sum(decode(ic10.aic161,'10',decode(sign(ac61.eac046-119),-1,0,ac61.eac046-119)+nvl((select aae019 from lxry where aac001=ac01.aac001),0),'28',decode(sign(ac61.eac046-110.5),-1,0,ac61.eac046-110.5)+nvl((select aae019 from lxry where aac001=ac01.aac001),0),ac61.yjbylj)) yjbylj,"
			+" sum(ac61.txgz) salary,nvl(sum(x.bfje),0) bfje,"
			+" '' eic072,'' eic071,'' aac014,'' eic026,'' aaa154,'' aac054,'' aac020,'' aaa152,'' eic024,'' eic025,'' eic028,'' eic034,'' eic035,'' eic036,'' aae013,'' eic081 ,'' eic083,'' eac304,'' eac310,'' eic097,'' tda002";
			
		var sql=" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10,Ab03 ab03,"
			+" (select a.aac001,a.eae003,nvl(sum(a.eac046),0) bfje from Ac82 a,Aa62 b where a.aae002=b.aae002 and a.eae003 in ('10','13','16') and a.eae014='1'  and a.eaz035=0 and a.aae145='11' and a.aae002="+temp_date+" group by a.aac001,a.eae003) x,"
			+" (select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,sum(decode(b.eae050,'1',a.aae019,0)) eac046,"
			+" sum(decode(b.aaa036,'101131',0,'101132',0,'101334',0,'102064',0,'102065',0,'105042',0,'101345',0,'102076',0,a.aae019)) yjbylj"
			+" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in ('10','13','16')"
			+" and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in ('10','13','16') and ac60.eae003=ic10.aae140 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111'"
			+" and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aac001=x.aac001(+) and ac60.eae003=x.eae003(+)";
		
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			sql = sql + " and ac60.aac001="+aac001;
		}	
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 !=null && aaz001 != ""){
			sql = sql + " and ac60.aaz001="+aaz001;
		}
		
		var aae116 = document.all.aae116.value;
		if(aae116 !=null && aae116 != ""){
			if(aae116=='0'){
				sql = sql + " and (ac60.aae116='0' or (ac60.aae116='2' and (ac60.aac001,ac60.aaz159) in (select t.aac001,t.aaz159 from ic05 t where t.aae002="+temp_date+" and t.aae042="+temp_date+" and t.eac044 in ('05'))))";
			}
			if(aae116=='1'){
				sql = sql + " and ac60.aae116='"+aae116+"'";
			}
			if(aae116=='2'){
				sql = sql + " and ac60.aae116='"+aae116+"'";
			}
		}
		
		var aaa111 = document.all.aaa111.value;
		if(aaa111 == "1"){
			//sql = sql + " and ab01.eab009 in ('16','07','08','02','15','103','108')";
			sql = sql + " and ab03.aaz313='0'";
		}
		if(aaa111 == "2"){
			//sql = sql + " and (ab01.eab009 in ('17','09','03','20','10','04','100','105','201','11','06','01','101','202') or ae10.aab301='330403' or ab01.aaz001=4860)";
			sql = sql + " and ab03.aaz313='1'";
		}
		if(aaa111 == "3"){
			//sql = sql + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202','16','17') and ab01.aaz001<>4860))";
			sql = sql + " and ab03.aaz313='2'";
		}
		if(aaa111 == "4"){
			//sql = sql + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202','16','17') and ab01.aaz001<>4860))";
			sql = sql + " and ab03.aaz313='3'";
		}
		if(aaa111 == "5"){
			//sql = sql + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202','16','17') and ab01.aaz001<>4860))";
			sql = sql + " and ab03.aaz313='4'";
		}
		
		var aab301 = document.all.aab301.value;
		if(aab301 !=null && aab301 != ""){ 
			sql = sql + " and ac60.aaz001 in (select aaz001 from ae10 where aab301="+aab301+") ";
		}
		
		var eae031="";
		if(model=='1'){
			eae031="";
		}else{
			var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=RT",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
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
	
    	var params = {};

    	//odin.alert(querySQL);
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	model="0";
    	
    	//querySQLSim = "select decode(sbp_benefitpay.F_getZGY(ab01.aaz001),'1','张绮、王牡红','2','浦金明、楼灵霞','章寿发、金维佳') 专管员,ab01.aab001 单位编码,ae10.aab004 单位名称,ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码," 
    	querySQLSim = "select decode(ab03.aaz313,'0','张绮、丁莉','1','浦金明、楼灵霞','2','金维佳、黄云龙','3','李斌、舒畅','221土征') 专管员,(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAB301' and aa10.aaa102=ae10.aab301) 行政区,ab01.aab001 单位编码,ae10.aab004 单位名称,sbp_public.f_get_codeview('EAB009',ab01.eab009) 单位街道,ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码," 
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别,to_char(ac01.aac006) 出生日期,"
    		//+" floor(ac01.aac006/10000)||'-'||substr(ac01.aac006,5,2) 出生日期,"
    		//+ "decode(nvl(ac01.aac006,''),'','',to_char(to_date(ac01.aac006,'yyyyMMdd'),'yyyyMMdd')) 出生日期,"
    		+" floor(ic10.aic334/10000)||'-'||substr(ic10.aic334,5,2) 档案记载时间,"
    		+" floor(nvl(ac01.aac007,0)/10000)||'-'||substr(ac01.aac007,5,2) 工作时间,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别,"
    		+" to_char(ic10.aic162,'yyyyMMdd') 退休时间,"
    		+" (select aa10.aaa103 from V_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 委托银行,"
    		+" ac60.aae010 银行账号,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE116' and aa10.aaa102=ac60.aae116) 发放状态,"
    		+" nvl((select floor(max(t.aae042)/100)||'-'||substr(max(t.aae042),5,2) from ic05 t where t.eac044 in ('05','06','11','12') and t.aae140=ic10.aae140 and t.aac001=ic10.aac001),'') 终止时间," 
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAE003' and aa10.aaa102=ac60.eae003) 险种,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAZ289' and aa10.aaa102=ic10.eic019) 缴费类型,"
    		+" decode(nvl(ic10.eic020,0),0,'',decode(sign(mod(ic10.eic020,12)-9),1,floor(ic10.eic020/12)||'.'||mod(ic10.eic020,12),floor(ic10.eic020/12)||'.0'||mod(ic10.eic020,12))) 土保缴费月数,"
			//+" decode(nvl((ic10.aae200+ic10.aae201),0),0,'',decode(sign(mod((ic10.aae200+ic10.aae201),12)-9),1,floor((ic10.aae200+ic10.aae201)/12)||'.'||mod((ic10.aae200+ic10.aae201),12),floor((ic10.aae200+ic10.aae201)/12)||'.0'||mod((ic10.aae200+ic10.aae201),12))) 累计缴费年限,"
			+" decode(nvl((ic10.eic022),0),0,'',decode(sign(mod((ic10.eic022),12)-9),1,floor((ic10.eic022)/12)||'.'||mod((ic10.eic022),12),floor((ic10.eic022)/12)||'.0'||mod((ic10.eic022),12))) 累计缴费年限,"
			+" decode(nvl(ic10.eic016,0),0,'',decode(sign(mod(ic10.eic016,12)-9),1,floor(ic10.eic016/12)||'.'||mod(ic10.eic016,12),floor(ic10.eic016/12)||'.0'||mod(ic10.eic016,12))) 低保缴费年限,"
    		+" decode(ic10.eic071,'0','',ic10.eic017) 缴费系数,ic10.aic165 退休个人账户储存额,round(ic10.aic165*ic10.aic167,2) 退休个人账户个人部分储存额,"
    		+" ac60.aae005 联系电话,ac60.aae006 家庭地址,ac60.aae007 邮编,ac60.eaz049 异地发放银行,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAB009' and aa10.aaa102=ac60.eab009) 街道,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EAB030' and aa10.aaa102=ac60.eab030) 社区, ic10.eic112 退休时核定养老金,"
    		+" decode(ic10.aic161,'10',decode(sign(ac61.eac046-119),-1,0,ac61.eac046-119)+nvl((select aae019 from lxry where aac001=ac01.aac001),0),'28',decode(sign(ac61.eac046-110.5),-1,0,ac61.eac046-110.5)+nvl((select aae019 from lxry where aac001=ac01.aac001),0),ac61.yjbylj) 月基本养老金,"
    		+" ac61.txgz 退休工资总额,"
    		//+" (select nvl(sum(a.eac046),0) from Ac82 a where a.aac001=ac60.aac001 and a.eae003=ac60.eae003 and a.aae145='11' and a.eae014='1' and a.aae002="+temp_date+") 补发金额," 
    		+" nvl(x.bfje,0) 补发金额,"
    		+" (nvl(x.bfje,0)+ac61.txgz) 发放总额,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC072' and aa10.aaa102=ic10.eic072) 人员类别,"
    		+" (select decode(aa10.aaa103,'正常','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC071' and aa10.aaa102=ic10.eic071) 低保标志,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='AAC014' and aa10.aaa102=ic10.aac014) 技术职称,"
    		+" (select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC026' and aa10.aaa102=ic10.eic026) 技术职务,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='AAA154' and aa10.aaa102=ic10.aaa154) 荣誉级别,"
    		+" decode(nvl(ic10.aac054,''),'','',to_char(ic10.aac054,'yyyy-MM')) 荣誉时间,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='AAC020' and aa10.aaa102=ic10.aac020) 行政职务,"
    		+" (select decode(aa10.aaa103,'无','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='AAA152' and aa10.aaa102=ic10.aaa152) 军转级别,"
    		+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC024' and aa10.aaa102=ic10.eic024) 军转干部,"
    		+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC081' and aa10.aaa102=ic10.eic081) 人员类型221文件,"
    		+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC025' and aa10.aaa102=ic10.eic025) 五三年前入伍,"
    		+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC028' and aa10.aaa102=ic10.eic028) 国企职教幼教,"
    		+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC034' and aa10.aaa102=ic10.eic034) 政改企退休人员,"
    		+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC035' and aa10.aaa102=ic10.eic035) 工商业者身份,"
			+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EIC036' and aa10.aaa102=ic10.eic036) 五三年前参加工作,"
			+" (select decode(aa10.aaa103,'否','',aa10.aaa103) from Aa10 aa10 where aa10.aaa100='EAC310' and aa10.aaa102=ic10.eac310) 是否221延缴人员,"
			+" decode(nvl((ic10.eic097),0),0,'',decode(sign(mod((ic10.eic097),12)-9),1,floor((ic10.eic097)/12)||'.'||mod((ic10.eic097),12),floor((ic10.eic097)/12)||'.0'||mod((ic10.eic097),12))) 被征地10年转15年年限,"
			+" ic10.aae013 备注,"
			+" decode(nvl((ic10.eac304),0),0,'',decode(sign(mod((ic10.eac304),12)-9),1,floor((ic10.eac304)/12)||'.'||mod((ic10.eac304),12),floor((ic10.eac304)/12)||'.0'||mod((ic10.eac304),12))) 知青下乡年限,"
			+" decode(nvl((ic10.eic083),0),0,'',decode(sign(mod((ic10.eic083),12)-9),1,floor((ic10.eic083)/12)||'.'||mod((ic10.eic083),12),floor((ic10.eic083)/12)||'.0'||mod((ic10.eic083),12))) 补缴年限221文件 "
			+" from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ae10 ae10,Ic10 ic10,Ab03 ab03,"
			+" (select a.aac001,a.eae003,nvl(sum(a.eac046),0) bfje from Ac82 a,Aa62 b where a.aae002=b.aae002 and a.eae003 in ('10','13','16') and a.eaz035=0 and a.eae014='1' and a.aae145='11' and a.aae002="+temp_date+" group by a.aac001,a.eae003) x,"
			+" (select c.aac001,c.eae003,sum(a.aae019) txgz,sum(decode(b.eae005,'0',a.aae019,0)) tcn,sum(decode(b.eae050,'1',a.aae019,0)) eac046,"
			+" sum(decode(b.aaa036,'101131',0,'101132',0,'101334',0,'102064',0,'102065',0,'105042',0,'101345',0,'102076',0,a.aae019)) yjbylj"
			+" from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and b.eae003=c.eae003 and c.eae003 in ('10','13','16')"
			+" and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in ('10','13','16') and ac60.eae003=ic10.aae140 and ac60.aaz001=ab01.aaz001 and ab01.aaz001=ae10.aaz001 and ab01.aaz001=ab03.aaz001 and ab03.aaz312='AAA111'"
			+" and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) and ac60.aac001=x.aac001(+) and ac60.eae003=x.eae003(+)";
		
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			querySQLSim = querySQLSim + " and ac60.aac001="+aac001;
		}	
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 !=null && aaz001 != ""){
			querySQLSim = querySQLSim + " and ac60.aaz001="+aaz001;
		}
		
		var aab301 = document.all.aab301.value;
		if(aab301 !=null && aab301 != ""){ 
			querySQLSim = querySQLSim + " and ac60.aaz001 in (select aaz001 from ae10 where aab301="+aab301+")";
		}
		
		var aae116 = document.all.aae116.value;
		if(aae116 !=null && aae116 != ""){
			if(aae116=='0'){
				querySQLSim = querySQLSim + " and (ac60.aae116='0' or (ac60.aae116='2' and (ac60.aac001,ac60.aaz159) in (select t.aac001,t.aaz159 from ic05 t where t.aae002="+temp_date+" and t.aae042="+temp_date+" and t.eac044 in ('05'))))";
			}
			if(aae116=='1'){
				querySQLSim = querySQLSim + " and ac60.aae116='"+aae116+"'";
			}
			if(aae116=='2'){
				querySQLSim = querySQLSim + " and ac60.aae116='"+aae116+"'";
			}
		}
		
		var aaa111 = document.all.aaa111.value;
		if(aaa111 == "1"){
			//querySQLSim = querySQLSim + " and ab01.eab009 in ('16','07','08','02','15','103','108')";
			querySQLSim = querySQLSim + " and ab03.aaz313='0'";
		}
		if(aaa111 == "2"){
			//querySQLSim = querySQLSim + " and (ab01.eab009 in ('17','09','03','20','10','04','100','105','201','11','06','01','101','202') or ae10.aab301='330403' or ab01.aaz001=4860)";
			querySQLSim = querySQLSim + " and ab03.aaz313='1'";
		}
		if(aaa111 == "3"){
			//querySQLSim = querySQLSim + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202','16','17') and ab01.aaz001<>4860))";
			querySQLSim = querySQLSim + " and ab03.aaz313='2'";
		}
		if(aaa111 == "4"){
			//querySQLSim = querySQLSim + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202','16','17') and ab01.aaz001<>4860))";
			querySQLSim = querySQLSim + " and ab03.aaz313='3'";
		}
		if(aaa111 == "5"){
			//querySQLSim = querySQLSim + " and (ab01.eab009 in ('106','107','104') or (ae10.aab301='330411' and ab01.EAB009 NOT IN ('11','06','01','101','202','16','17') and ab01.aaz001<>4860))";
			querySQLSim = querySQLSim + " and ab03.aaz313='4'";
		}
		
		if(eae031 != null && eae031 != ""){
			querySQLSim += " and "+rs.eae031;
		}
		
		
		
		querySQLSim += " order by ab01.aab001,ac01.eac001";	
		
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
		
		//odin.alert(querySQLSim);
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function doQuery1(){
		model="1";
		doQuery();
	}


