	
	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;
	
	var fileNameSim = "待遇增减统计";
	var sheetNameSim = "待遇增减统计";
	var querySQLSim = "";
	
	
	function canBenefitPause(response){
		document.all.aac001.value=response.aac001;
	}
	function scsj(){
		var aae002 = document.all.aae002.value;
		ylzsjt(aae002,scsjSucc,null);
	}
	function scsjSucc(){
		alert("数据生成成功");
	}
	function doQuery1(){
		//alert(0);
		var aae002 = document.all.aae002.value;
		if(aae002==null || aae002==""){
			alert("请先输入统计年月！");
			return;
		}
		
		var ffny = Date.addMonthYM(SysParam.pjym,1);
		
		
		var sql_total = "select aaz001,aae011,aab001,aab004,aac001,eac001,aac003,aac004,aae135,aac007,eic022,aic162,aic161,aae008,eaz049,aae010,"	
		    +"round(yylj,2) yylj,round(zjtxgz,2) zjtxgz,round(yzjylj,2) yzjylj,round(bfje,2) bfje,zjrs,eic030,aae042,round(aic249,2) aic249,round(aic250,2) aic250,round(grzh,2) grzh,round(eic015,2) eic015,round(eac046,2) eac046,round(jstxgz,2) jstxgz,jsrs,eic031,aae036 from (";	
		var sql1 = "(select ac01.aac001,acd7.aaz001,aa50.aae011,ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,"
			+"decode(nvl(ac01.aac007,0),0,'',floor(ac01.aac007/10000)||'-'||substr(ac01.aac007,5,2)) aac007,"
			//+"floor((ic10.aae200+ic10.aae201)/12)||'年'||mod((ic10.aae200+ic10.aae201),12)||'月' eic022,"
			+"floor((ic10.eic022)/12)||'年'||mod((ic10.eic022),12)||'月' eic022,"
			+"to_char(ic10.aic162,'yyyy-MM') aic162,ic10.aic161,ac60.aae008,ac60.eaz049,ac60.aae010,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz+acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz-acd7.yylj,'09',ac61.txgz-acd7.yylj,'11',0,'12',0,acd7.yylj) yylj,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz,'09',ac61.txgz,'11',0,'12',0,'03',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009) zjtxgz,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',acd7.yylj*(-1),'08',acd7.yylj,'09',acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'11',0,'12',0,'03',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009-acd7.yylj) yzjylj,"
			+"acd7.bfje,acd7.zjrs,acd7.eic030,decode(nvl(acd7.aae042,0),0,'',floor(acd7.aae042/100)||'-'||substr(acd7.aae042,5,2)) aae042,"
			+"acd7.aic249,acd7.aic250,(acd7.eic007+acd7.eic008) grzh,acd7.eic015,acd7.eac046,decode(acd7.jsrs,1,decode(acd7.eic031,'05',acd7.yylj,ac61.txgz),0) jstxgz,acd7.jsrs,acd7.eic031,to_char(aa50.aae036,'yyyy-MM-dd') aae036";
		
		
		var sql2 = "(select 0 aac001,0 aaz001,'' aae011,'' aab001,'共'||count(ac01.aac001)||'人' aab004,'' eac001,'' aac003,'' aac004,'' aae135,'' aac007,'' eic022,'' aic162,'' aic161,'' aae008,'' eaz049,'' aae010,"
			+"sum(decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz+acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz-acd7.yylj,'09',ac61.txgz-acd7.yylj,'02',acd7.yylj,'11',0,'12',0)) yylj,"
			+"sum(decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz,'09',ac61.txgz,'11',0,'12',0,'03',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009)) zjtxgz,"
			+"sum(decode(nvl(acd7.eic030,''),'',0,'10',acd7.yylj*(-1),'08',acd7.yylj,'09',acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'11',0,'12',0,'03',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009-acd7.yylj)) yzjylj,sum(bfje) bfje,sum(zjrs) zjrs,"
			+"'' eic030,'' aae042,sum(aic249) aic249,sum(aic250) aic250,sum((acd7.eic007+acd7.eic008)) grzh,sum(eic015) eic015,sum(eac046) eac046,sum(decode(acd7.jsrs,1,decode(acd7.eic031,'05',acd7.yylj,ac61.txgz),0)) jstxgz,sum(jsrs) jsrs,'' eic031,'汇总' aae036";
		
		var sql = " from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic10 ic10,Ac60 ac60,ylzsjtdy ac61,ylzsjt acd7"
//			+"(select ac60.aac001,ac60.eae003,sum(ac61.aae019) txgz from Ac61 ac61,Aa17 aa17,Ac60 ac60"
//			+" where ac61.aaa036=aa17.aaa036 and ac61.aac001=ac60.aac001 and aa17.eae003=ac60.eae003"
//			+" and ac60.eae003 in ('10','13','16') and "+ffny+">=ac61.aae041 and ("+ffny+"<=ac61.aae042 or ac61.aae042 is null) group by ac60.aac001,ac60.eae003) ac61,"
//			+"(select ic09.aaz308,ic09.aac001,ic09.aae199 aaz001,ic09.aae140 eae003,nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia004='4050'),0)+nvl((select to_number(eia008) from iaa2 a,ic11 b where b.aac001=ic09.aac001 and b.aae002 = ic09.aae002 and a.aaz308=b.aaz308 and a.eia003='1002' and a.eia004='4050'),0) yylj,"
//			+"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.eaz035 <> 4379787 and a.aac001=ic09.aac001 and b.aaz002=ic09.aaz002 and b.aaz309='ACD1' and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,"
//			+"decode(ic09.eie002,'1',0,1) zjrs,decode(ic09.aae140,'10',decode(ic09.eie002,'1','02',decode(ic09.eic081,'06','13','07','13','08','13','01')),'13',decode(ic09.eac115,'1','03','04'),'05') eic030,"
//			+"null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Ic09 ic09 where ic09.aae140 in ('10','13','16') and ic09.aae002="+aae002
//			//待遇恢复
//			+" union all select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=acd7.aac001 and t.aaa036=a.aaa036 " +
//					" and a.aaa036 Not In (Select aaa036 From ac78 ac78,ac79 ac79 Where ac78.aaz308=ac79.aaz308 And ac78.aae002=acd7.aae002 And ac78.aac001=acd7.aac001) and a.eae003=acd7.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj," +
//			"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.eaz035 <> 4379787 and a.aac001=acd7.aac001 and b.aaz002=acd7.aaz002 and b.aaz309='ACD1' "
//			+"and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,1 zjrs,'06' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Acd7 acd7 where acd7.eae003 in ('10','13','16') and acd7.eac059='1002' and acd7.aae002="+aae002
//			
//			//单位增加
//			+" union all select acd3.aaz308,acd3.aac001,ac60.aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,1 zjrs,'07' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select acd5.aaz308,acd5.aac001,acd5.aaz001,acd5.eae003,"
//			+"(select sum(ac79.aae019-ac79.eae019) from Ac78 ac78,Ac79 ac79 where ac78.aaz002=acd5.aaz002 and ac78.aaz308=ac79.aaz308) yylj,"
//			+"acd5.eac046 bfje,0 zjrs,'08' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd5 acd5 where acd5.eae003 in ('10','13','16') and acd5.aae002="+aae002
////////////////// 张剑修改		
//			//政策调资
////			+" union all select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
////			+"nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj,"
////			+"sum(nvl(decode(ac82.eaz035,0,ac83.aae019,0),0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
////			+"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308 "
////			+"and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+) and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101962' "
////		    +"GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,ace2.aaa036,ace3.eae034"
//			+" union all select ace2.aaz308, ac60.aac001, ac60.aaz001, ac60.eae003, nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036 = aa17.aaa036  and aa17.eae004 = '0'),"
//			+" 0) yylj, sum(nvl(decode(TZZH.eaz035, 0, TZZH.aae019, 0), 0)) bfje, 0 zjrs, '09' eic030, null aae042, 0 aic249, 0 aic250, 0 eic007, 0 eic008, 0 eic015,"
//	        +" 0 eac046,  0 jsrs, '' eic031 from Ace2 ace2, Ace3 ace3, Ac60 ac60, (select ac82.aac001, ac82.eaz035, ac83.aaa036, ac83.aae019"
//	        +" from Ac82 ac82, Ac83 ac83 where ac82.eaz047 = ac83.eaz047 and ac82.aaz308 in (select aaz308 from ace2 where eae003 in ('10', '13', '16')"
//	        +" and aae002 ="+aae002+" and ace2.aaa036 <> '101962')) TZZH where ace2.eae003 in ('10', '13', '16') and ace2.aae002 = "+aae002+" and ace2.aaz308 = ace3.aaz308"
//	        +" and ace2.eae003 = ac60.eae003 and ace3.aac001 = ac60.aac001  and ace3.aac001 = TZZH.aac001(+) and ace2.aaa036 <> '101962' GROUP BY ace2.aaz308,"
//			+" ac60.aac001, ac60.aaz001, ac60.eae003, ace2.aaa036, ace3.eae034"
/////////////////////////////			
////	        +" union all select AAZ308,AAC001,AAZ001,EAE003,sum(YYLJ),sum(BFJE),ZJRS," +
////	        		"EIC030,AAE042,AIC249,AIC250,EIC007,EIC008,EIC015,EAC046,JSRS,EIC031 " +
////	        		"from ( select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,nvl(" +
////	        		"(select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj, " +
////	        		"  sum(nvl(ac83.aae019,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008," +
////	        		"0 eic015,0 eac046,0 jsrs,'' eic031   " +
////	        		"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 " +
////	        		"where ace2.eae003 in ('10','13','16')   and ace2.aae002="+aae002+"  and ace2.aaz308=ace3.aaz308    " +
////	        		" and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+)    " +
////	        		" and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101451'    " +
////	        		" GROUP BY ace2.aaz308, ace2.aaa036, ace3.eae034,ac60.aac001,ac60.aaz001,ac60.eae003)   " +
////	        		"group by  AAZ308,AAC001,AAZ001,EAE003,ZJRS,EIC030,AAE042,AIC249,AIC250,EIC007," +
////	        		"EIC008,EIC015,EAC046,JSRS,EIC031 " 		
////			
//
//			//+"select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
//			//+"sum(nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0)) yylj,"
//			//+"sum(nvl(ace3.eae034,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			//+"from (select a.eaz047,a.aac001,a.aaz308,b.aae019 from ac83 b,ac82 a where a.eaz047=b.eaz047 )  ac83,Ac60 ac60,Ace3 ace3,Ace2 ace2  where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308  and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac83.aaz308(+)  and ace3.aac001=ac83.aac001(+)  and ace2.aaa036<>'101451' GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003"
//			//调资死亡扣回
//			+" union all  select ac82return.aaz308back,ac82return.aac001,ac82return.aaz001,ac82return.eae003,0 yylj,sum(ac83return.aae019) bfje,0 zjrs,'11' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from AC82RETURN ac82return ,AC83RETURN ac83return   where ac83return.eaz047=ac82return.eaz047 and ac82return.aae002="+aae002+"   and ac82return.eaz035 <> 4379787  and   ac82return.eae003 in ('10','13','16')  group by ac82return.aaz308back ,ac82return.aac001,ac82return.aaz001,ac82return.eae003 "
//			//小病包干
//			+" union all  select ic15.aaz308old,ic15.aac001,ac60.aaz001,ac60.eae003,0 yylj,  ic15.eac046  bfje,0 zjrs,'12' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from Ic15 ic15 ,Ac60 ac60,Aa50 aa50,Ae02 ae02 where ic15.aaz308old=aa50.aaz308 and aa50.aaz002=ae02.aaz002 and ae02.aae002="+aae002+" and ac60.aac001=ic15.aac001 and ic15.aae100='1' "
//			
//			+" union all "
//			+"select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,0 yylj,0 bfje,0 zjrs,'' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,decode(acd7.eac059,'1001','01','06') eic031 "
//			+"from Acd7 acd7,Ae02 ae02 where acd7.aaz002=ae02.aaz002 and acd7.eae003 in ('10','13','16') and (acd7.eac059='1001' OR (acd7.eac059='1003' and acd7.eac060='100305') ) and ae02.aae284="+aae002
//			+" union all select ic05.aaz308,ic05.aac001,ic05.aaz001,ic05.aae140 eae003,0 yylj,0 bfje,0 zjrs,'' eic030,ic05.aae042,ic05.aic249,ic05.aic250,ic05.eic007,ic05.eic008,ic05.eic015,ic05.eac046,decode(nvl(ic05.aae116,'0'),'0',1,0) jsrs,'02' eic031 "
//			+"from Ic05 ic05,Ae02 ae02 where ic05.aae140 in ('10','13','16') and ic05.eac044 in ('05','06','11','12') and ic05.aaz002=ae02.aaz002"
//			+" and ((ic05.aae002="+aae002+" and ic05.aae042<"+aae002+") or (ic05.aae002="+Date.addMonthYM(aae002,-1)+" and ic05.aae042="+Date.addMonthYM(aae002,-1)+"))"
//			
//			//单位减少
//			+" union all select acd3.aaz308,acd3.aac001,to_number(acd4.eae017) aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,0 zjrs,'' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,'05' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select a.aaz308,a.aac001,ac60.aaz001,ac60.eae003,a.bytfje yylj,0 bfje,0 zjrs,'10' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Ac60 ac60,(select ac60.aac001,ac60.eae003,max(ac78.aaz308) aaz308,sum(ac61.aae019) bytfje from Ac61 ac61,Ac60 ac60,Aa17 aa17,Ac78 ac78,Ac79 ac79 where ac61.aac001=ac60.aac001 AND ac78.aaz308=ac79.aaz308 AND ac79.aae019=ac61.aae019 AND ac79.aae042=ac61.aae042 AND ac78.aac001=ac61.aac001 "
//			+"and (ac60.aae116='0' or (ac60.aae116='2' and ac60.aac001 in (select t.aac001 from ic05 t where t.aae002="+aae002+" and t.aae042="+aae002+" and t.eac044 in ('05','06','11','12')))) "
//			+"and ac60.eae003 in ('10','13','16') AND aa17.aaa036=ac61.aaa036 and ac60.eae003=aa17.eae003 AND aa17.eae003 IN ('10','13','16') and ac61.aae042=sbp_common.F_AddMonths("+aae002+",-1) group by ac60.aac001,ac60.eae003) a where ac60.aac001=a.aac001 and ac60.eae003=a.eae003 and ac60.eae003 in ('10','13','16')"
//			
//			+") acd7" 
			+",Aa50 aa50 where ac01.aac001=acd7.aac001 and ac01.aac001=ic10.aac001 and ac01.aac001=ac60.aac001 and acd7.eae003=ac60.eae003"
			+" and ic10.aae140=ac60.eae003 and ac60.eae003 in ('10','13','16') and acd7.aaz001=ab01.aaz001 and acd7.aaz001=ae10.aaz001 and acd7.aac001=ac61.aac001(+) and acd7.eae003=ac61.eae003(+) and acd7.aaz308=aa50.aaz308 and aa50.aae016='1'";
		
		
		querySQLSim = "select (select aa10.aaa103 from V_aa10 aa10 where aa10.aaa100='AAE011' AND aa10.aaa102=aa50.aae011) 操作员,"
			+"ab01.aab001 单位编码,ae10.aab004 单位名称,ac01.eac001 社保编码,ac01.aac003 姓名,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别,"
			+"ac01.aae135 证件号码,"
			+"decode(nvl(ac01.aac007,0),0,'',floor(ac01.aac007/10000)||'-'||substr(ac01.aac007,5,2)) 工作时间,"
			//+"floor((ic10.aae200+ic10.aae201)/12)||'年'||mod((ic10.aae200+ic10.aae201),12)||'月' 累计缴费年限,"
			+"floor((ic10.eic022)/12)||'年'||mod((ic10.eic022),12)||'月' 累计缴费年限,"
			+"to_char(ic10.aic162,'yyyy-MM') 退休日期,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别,"
			+"(select aa10.aaa103 from V_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 委托银行,"
			+"ac60.eaz049 异地发放银行,ac60.aae010 银行账号,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz+acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz-acd7.yylj,'09',ac61.txgz-acd7.yylj,'11',0,'12',0,acd7.yylj) 原养老金,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz,'09',ac61.txgz,'11',0,'12',0,'03',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009) 月养老金,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',acd7.yylj*(-1),'08',acd7.yylj,'09',acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'11',0,'12',0,'03',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009-acd7.yylj) 月增加养老金,"
			+"acd7.bfje 补发金额,acd7.zjrs 增加人数,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC030' and aa10.aaa102=acd7.eic030) 增加原因,"
			+"decode(nvl(acd7.aae042,0),0,'',floor(acd7.aae042/100)||'-'||substr(acd7.aae042,5,2)) 死亡日期,"
			+"acd7.aic249 丧葬费,acd7.aic250 抚恤金,(acd7.eic007+acd7.eic008) 个人帐专户额,acd7.eic015 扣款金额,acd7.eac046 支付金额,decode(acd7.jsrs,1,decode(acd7.eic031,'05',acd7.yylj,ac61.txgz),0) 月养老金,acd7.jsrs 减少人数,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC031' and aa10.aaa102=acd7.eic031) 减少原因,"
			+"aa50.aae036 操作时间"
			+" from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic10 ic10,Ac60 ac60,ylzsjtdy ac61,ylzsjt acd7"
//			+"(select ac60.aac001,ac60.eae003,sum(ac61.aae019) txgz from Ac61 ac61,Aa17 aa17,Ac60 ac60"
//			+" where ac61.aaa036=aa17.aaa036 and ac61.aac001=ac60.aac001 and aa17.eae003=ac60.eae003"
//			+" and ac60.eae003 in ('10','13','16') and "+ffny+">=ac61.aae041 and ("+ffny+"<=ac61.aae042 or ac61.aae042 is null) group by ac60.aac001,ac60.eae003) ac61,"
//			+"(select ic09.aaz308,ic09.aac001,ic09.aae199 aaz001,ic09.aae140 eae003,nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia004='4050'),0)+nvl((select to_number(eia008) from iaa2 a,ic11 b where b.aac001=ic09.aac001 and b.aae002 = ic09.aae002 and a.aaz308=b.aaz308 and a.eia003='1002' and a.eia004='4050'),0) yylj,"
//			+"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.eaz035 <> 4379787 and a.aac001=ic09.aac001 and b.aaz002=ic09.aaz002 and b.aaz309='ACD1' and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,"
//			+"decode(ic09.eie002,'1',0,1) zjrs,decode(ic09.aae140,'10',decode(ic09.eie002,'1','02',decode(ic09.eic081,'06','13','07','13','08','13','01')),'13',decode(ic09.eac115,'1','03','04'),'05') eic030,"
//			+"null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Ic09 ic09 where ic09.aae140 in ('10','13','16') and ic09.aae002="+aae002
//			
//			//待遇恢复
//			+" union all select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=acd7.aac001 and t.aaa036=a.aaa036 and a.eae003=acd7.eae003 " +
//					" and a.aaa036 Not In (Select aaa036 From ac78 ac78,ac79 ac79 Where ac78.aaz308=ac79.aaz308 And ac78.aae002=acd7.aae002 And ac78.aac001=acd7.aac001) and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj," +
//			"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.aac001=acd7.aac001 and b.aaz002=acd7.aaz002 and b.aaz309='ACD1' "
//			+"and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,1 zjrs,'06' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Acd7 acd7 where acd7.eae003 in ('10','13','16') and acd7.eac059='1002' and acd7.aae002="+aae002
//			
//			//单位增加
//			+" union all select acd3.aaz308,acd3.aac001,ac60.aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,1 zjrs,'07' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select acd5.aaz308,acd5.aac001,acd5.aaz001,acd5.eae003,"
//			+"(select sum(ac79.aae019-ac79.eae019) from Ac78 ac78,Ac79 ac79 where ac78.aaz002=acd5.aaz002 and ac78.aaz308=ac79.aaz308) yylj,"
//			+"acd5.eac046 bfje,0 zjrs,'08' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd5 acd5 where acd5.eae003 in ('10','13','16') and acd5.aae002="+aae002
////////////////// 张剑修改				
////			+" union all select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
////			+"nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj,"
////			+"sum(nvl(decode(ac82.eaz035,0,ac83.aae019,0),0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
////			+"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308 "
////			+"and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+) and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101962' "
////		    +"GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,ace2.aaa036,ace3.eae034"
//			+" union all select ace2.aaz308, ac60.aac001, ac60.aaz001, ac60.eae003, nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036 = aa17.aaa036  and aa17.eae004 = '0'),"
//			+" 0) yylj, sum(nvl(decode(TZZH.eaz035, 0, TZZH.aae019, 0), 0)) bfje, 0 zjrs, '09' eic030, null aae042, 0 aic249, 0 aic250, 0 eic007, 0 eic008, 0 eic015,"
//	        +" 0 eac046,  0 jsrs, '' eic031 from Ace2 ace2, Ace3 ace3, Ac60 ac60, (select ac82.aac001, ac82.eaz035, ac83.aaa036, ac83.aae019"
//	        +" from Ac82 ac82, Ac83 ac83 where ac82.eaz047 = ac83.eaz047 and ac82.aaz308 in (select aaz308 from ace2 where eae003 in ('10', '13', '16')"
//	        +" and aae002 ="+aae002+" and ace2.aaa036 <> '101962')) TZZH where ace2.eae003 in ('10', '13', '16') and ace2.aae002 = "+aae002+" and ace2.aaz308 = ace3.aaz308"
//	        +" and ace2.eae003 = ac60.eae003 and ace3.aac001 = ac60.aac001  and ace3.aac001 = TZZH.aac001(+) and ace2.aaa036 <> '101962' GROUP BY ace2.aaz308,"
//			+" ac60.aac001, ac60.aaz001, ac60.eae003, ace2.aaa036, ace3.eae034"
///////////////
//			
//			
////			 +" union all select AAZ308,AAC001,AAZ001,EAE003,sum(YYLJ),sum(BFJE),ZJRS," +
////	        		"EIC030,AAE042,AIC249,AIC250,EIC007,EIC008,EIC015,EAC046,JSRS,EIC031 " +
////	        		"from ( select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,nvl(" +
////	        		"(select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj, " +
////	        		"  sum(nvl(ac83.aae019,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008," +
////	        		"0 eic015,0 eac046,0 jsrs,'' eic031   " +
////	        		"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 " +
////	        		"where ace2.eae003 in ('10','13','16')   and ace2.aae002="+aae002+"  and ace2.aaz308=ace3.aaz308    " +
////	        		" and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+)    " +
////	        		" and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101451'    " +
////	        		" GROUP BY ace2.aaz308, ace2.aaa036, ace3.eae034,ac60.aac001,ac60.aaz001,ac60.eae003)   " +
////	        		"group by  AAZ308,AAC001,AAZ001,EAE003,ZJRS,EIC030,AAE042,AIC249,AIC250,EIC007," +
////	        		"EIC008,EIC015,EAC046,JSRS,EIC031 " 	
//			
//			//+" union all " 
//			//+"select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
//			//+"sum(nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0)) yylj,"
//			//+"sum(nvl(ace3.eae034,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			//+"from (select a.eaz047,a.aac001,a.aaz308,b.aae019 from ac83 b,ac82 a where a.eaz047=b.eaz047 )  ac83,Ac60 ac60,Ace3 ace3,Ace2 ace2  where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308  and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac83.aaz308(+)  and ace3.aac001=ac83.aac001(+)  and ace2.aaa036<>'101451' GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003"
//			//调资死亡扣回
//			+" union all  select ac82return.aaz308back,ac82return.aac001,ac82return.aaz001,ac82return.eae003,0 yylj,sum(ac83return.aae019) bfje,0 zjrs,'11' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from AC82RETURN ac82return ,AC83RETURN ac83return   where ac83return.eaz047=ac82return.eaz047  and ac82return.eaz035 <> 4379787  and ac82return.aae002="+aae002+"  and   ac82return.eae003 in ('10','13','16')  group by ac82return.aaz308back ,ac82return.aac001,ac82return.aaz001,ac82return.eae003"
//			//小病包干
//			+" union all  select ic15.aaz308old,ic15.aac001,ac60.aaz001,ac60.eae003,0 yylj,  ic15.eac046  bfje,0 zjrs,'12' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from Ic15 ic15 ,Ac60 ac60,Aa50 aa50,Ae02 ae02 where ic15.aaz308old=aa50.aaz308 and aa50.aaz002=ae02.aaz002 and ae02.aae002="+aae002+" and ac60.aac001=ic15.aac001 and ic15.aae100='1' "
//			
//			+" union all " 
//			+"select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,0 yylj,0 bfje,0 zjrs,'' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,decode(acd7.eac059,'1001','01','06') eic031 "
//			+"from Acd7 acd7,Ae02 ae02 where acd7.aaz002=ae02.aaz002 and acd7.eae003 in ('10','13','16') and (acd7.eac059='1001' OR (acd7.eac059='1003' and acd7.eac060='100305') ) and ae02.aae284="+aae002
//			+" union all select ic05.aaz308,ic05.aac001,ic05.aaz001,ic05.aae140 eae003,0 yylj,0 bfje,0 zjrs,'' eic030,ic05.aae042,ic05.aic249,ic05.aic250,ic05.eic007,ic05.eic008,ic05.eic015,ic05.eac046,decode(nvl(ic05.aae116,'0'),'0',1,0) jsrs,'02' eic031 "
//			+"from Ic05 ic05,Ae02 ae02 where ic05.aae140 in ('10','13','16') and ic05.eac044 in ('05','06','11','12') and ic05.aaz002=ae02.aaz002"
//			+" and ((ic05.aae002="+aae002+" and ic05.aae042<"+aae002+") or (ic05.aae002="+Date.addMonthYM(aae002,-1)+" and ic05.aae042="+Date.addMonthYM(aae002,-1)+"))"
//			
//			//单位减少
//			+" union all select acd3.aaz308,acd3.aac001,to_number(acd4.eae017) aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,0 zjrs,'' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,'05' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select a.aaz308,a.aac001,ac60.aaz001,ac60.eae003,a.bytfje yylj,0 bfje,0 zjrs,'10' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Ac60 ac60,(select ac60.aac001,ac60.eae003,max(ac78.aaz308) aaz308,sum(ac61.aae019) bytfje from Ac61 ac61,Ac60 ac60,Aa17 aa17,Ac78 ac78,Ac79 ac79 where ac61.aac001=ac60.aac001 AND ac78.aaz308=ac79.aaz308 AND ac79.aae019=ac61.aae019 AND ac79.aae042=ac61.aae042 AND ac78.aac001=ac61.aac001 "
//			+"and (ac60.aae116='0' or (ac60.aae116='2' and ac60.aac001 in (select t.aac001 from ic05 t where t.aae002="+aae002+" and t.aae042="+aae002+" and t.eac044 in ('05','06','11','12')))) "
//			+"and ac60.eae003 in ('10','13','16') AND aa17.aaa036=ac61.aaa036 and ac60.eae003=aa17.eae003 AND aa17.eae003 IN ('10','13','16') and ac61.aae042=sbp_common.F_AddMonths("+aae002+",-1) group by ac60.aac001,ac60.eae003) a where ac60.aac001=a.aac001 and ac60.eae003=a.eae003 and ac60.eae003 in ('10','13','16')"
//			
//			+") acd7" 
			+",Aa50 aa50 where ac01.aac001=acd7.aac001 and ac01.aac001=ic10.aac001 and ac01.aac001=ac60.aac001 and acd7.eae003=ac60.eae003"
			+" and ic10.aae140=ac60.eae003 and ac60.eae003 in ('10','13','16') and acd7.aaz001=ab01.aaz001 and acd7.aaz001=ae10.aaz001 and acd7.aac001=ac61.aac001(+) and acd7.eae003=ac61.eae003(+) and acd7.aaz308=aa50.aaz308 and aa50.aae016='1'";
		
		
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			sql = sql + " and acd7.aac001="+aac001;
			querySQLSim = querySQLSim + " and acd7.aac001="+aac001;
		}	
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 !=null && aaz001 != ""){
			sql = sql + " and acd7.aaz001="+aaz001;
			querySQLSim = querySQLSim + " and acd7.aaz001="+aaz001;
		}
		
		var aab301 = document.all.aab301.value;
		if(aab301 !=null && aab301 != ""){
			sql = sql + " and ae10.aab301="+aab301;
			querySQLSim = querySQLSim + " and ae10.aab301="+aab301;
		}
		
		var aae011 = document.all.aae011.value;
		if(aae011 !=null && aae011 != ""){
//			if(aae011 == '221007' || aae011 == '13800075'){
//				sql = sql + " and (aa50.aae011='"+aae011+"' or acd7.aaz001 in (47224,47225,47226))";
//				querySQLSim = querySQLSim + " and (aa50.aae011='"+aae011+"' OR acd7.aaz001 in (47224,47225,47226))";
//			}else{
//				sql = sql + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//			}
			
//			if(aae011 == 'tz'){
//				sql = sql + " and acd7.aaz001 in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and acd7.aaz001 in (47224,47225,47226)";
//			}else{
//				sql = sql + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//			}

			sql = sql + " and aa50.aae011='"+aae011+"'";
			querySQLSim = querySQLSim + " and aa50.aae011='"+aae011+"'";	
		}
		
		var aae036 = document.all.aae036.value;
		if(aae036 !=null && aae036 != ""){
			sql = sql + " and to_char(aa50.aae036,'yyyy-MM-dd')='"+aae036+"'";
			querySQLSim = querySQLSim + " and to_char(aa50.aae036,'yyyy-MM-dd')='"+aae036+"'";
		}
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/AdjustPolicyQuery.jsp?eae003=ZJBD",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
    	  
    	if(rs == undefined){
    		return;
    	}    
    	
    	var eae031 = rs.eae031;
    	arrayStore = rs.listData;
    		
    	if(eae031 != null && eae031 != ""){
//    		var pos = eae031.indexOf("221007");
//    		var pos1 = eae031.indexOf("13800075");
//    		var pos2 = eae031.indexOf("aae011");
//    		if(pos!=-1 || pos1!=-1){
//    			sql = sql+" and ("+rs.eae031+" or acd7.aaz001 in (47224,47225,47226))";
//				querySQLSim = querySQLSim + " and ("+rs.eae031+" or acd7.aaz001 in (47224,47225,47226))";
//    		}else{
//    			if(pos2!=-1){
//    				sql = sql+" and "+rs.eae031+" and acd7.aaz001 not in (47224,47225,47226)";
//					querySQLSim = querySQLSim + " and "+rs.eae031+" and acd7.aaz001 not in (47224,47225,47226)";
//    			}else{
//    				sql = sql+" and "+rs.eae031;
//					querySQLSim = querySQLSim + " and "+rs.eae031;
//    			}	
//    		}

//    		var pos = eae031.indexOf("aae011");
//    		if(pos != -1){
//    			sql = sql+" and "+rs.eae031+" and acd7.aaz001 not in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and "+rs.eae031+" and acd7.aaz001 not in (47224,47225,47226)";
//    		}else{
//    			sql = sql+" and "+rs.eae031;
//				querySQLSim = querySQLSim + " and "+rs.eae031;	
//    		}
    		
    		sql = sql+" and "+rs.eae031;
			querySQLSim = querySQLSim + " and "+rs.eae031;	
		}
		
		sql = sql+") ";
		
		var querySQL = sql_total+sql1+sql+" union all "+sql2+sql+")";
    	querySQL += " order by aae036 desc";
		querySQLSim += " order by aa50.aae036 desc";
		
		//odin.alert(querySQLSim);
    	
    	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);	
	
		canSave = true;
	}
	
	
	function doQuery(){
		//alert(2);
		var aae002 = document.all.aae002.value;
		if(aae002==null || aae002==""){
			alert("请先输入统计年月！");
			return;
		}
		
		var ffny = Date.addMonthYM(SysParam.pjym,1);
		
		var sql_total = "select aaz001,aae011,aab001,aab004,aac001,eac001,aac003,aac004,aae135,aac007,eic022,aic162,aic161,aae008,eaz049,aae010,"
			+"round(yylj,2) yylj,round(zjtxgz,2) zjtxgz,round(yzjylj,2) yzjylj,round(bfje,2) bfje,zjrs,eic030,aae042,round(aic249,2) aic249,round(aic250,2) aic250,round(grzh,2) grzh,round(eic015,2) eic015,round(eac046,2) eac046,round(jstxgz,2) jstxgz,jsrs,eic031,aae036 from (";	
			
		
		var sql1 = "(select ac01.aac001,acd7.aaz001,aa50.aae011,ab01.aab001,ae10.aab004,ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,"
			+"decode(nvl(ac01.aac007,0),0,'',floor(ac01.aac007/10000)||'-'||substr(ac01.aac007,5,2)) aac007,"
			//+"floor((ic10.aae200+ic10.aae201)/12)||'年'||mod((ic10.aae200+ic10.aae201),12)||'月' eic022,"
			+"floor((ic10.eic022)/12)||'年'||mod((ic10.eic022),12)||'月' eic022,"
			+"to_char(ic10.aic162,'yyyy-MM') aic162,ic10.aic161,ac60.aae008,ac60.eaz049,ac60.aae010,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz+acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz-acd7.yylj,'09',ac61.txgz-acd7.yylj,'02', acd7.yylj,'11',0,'12',0) yylj,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz,'09',ac61.txgz,'11',0,'12',0,'03',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009) zjtxgz,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',acd7.yylj*(-1),'08',acd7.yylj,'09',acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'11',0,'12',0,'03',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009-acd7.yylj) yzjylj,"
			+"acd7.bfje,acd7.zjrs,acd7.eic030,decode(nvl(acd7.aae042,0),0,'',floor(acd7.aae042/100)||'-'||substr(acd7.aae042,5,2)) aae042,"
			+"acd7.aic249,acd7.aic250,(acd7.eic007+acd7.eic008) grzh,acd7.eic015,acd7.eac046,decode(acd7.jsrs,1,decode(acd7.eic031,'05',acd7.yylj,ac61.txgz),0) jstxgz,acd7.jsrs,acd7.eic031,to_char(aa50.aae036,'yyyy-MM-dd') aae036";
		
		
		var sql2 = "(select 0 aac001,0 aaz001,'' aae011,'' aab001,'共'||count(ac01.aac001)||'人' aab004,'' eac001,'' aac003,'' aac004,'' aae135,'' aac007,'' eic022,'' aic162,'' aic161,'' aae008,'' eaz049,'' aae010,"
			+"sum(decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz+acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz-acd7.yylj,'09',ac61.txgz-acd7.yylj,'02',acd7.yylj,'11',0,'12',0)) yylj,"
			+"sum(decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz,'09',ac61.txgz,'11',0,'12',0,'03',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009)) zjtxgz,"
			+"sum(decode(nvl(acd7.eic030,''),'',0,'10',acd7.yylj*(-1),'08',acd7.yylj,'09',acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'11',0,'12',0,'03',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009-acd7.yylj)) yzjylj,sum(bfje) bfje,sum(zjrs) zjrs,"
			+"'' eic030,'' aae042,sum(aic249) aic249,sum(aic250) aic250,sum((acd7.eic007+acd7.eic008)) grzh,sum(eic015) eic015,sum(eac046) eac046,sum(decode(acd7.jsrs,1,decode(acd7.eic031,'05',acd7.yylj,ac61.txgz),0)) jstxgz,sum(jsrs) jsrs,'' eic031,'汇总' aae036";
		
		var sql = " from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic10 ic10,Ac60 ac60,ylzsjtdy ac61,ylzsjt acd7"
//			+"(select ac60.aac001,ac60.eae003,sum(ac61.aae019) txgz from Ac61 ac61,Aa17 aa17,Ac60 ac60"
//			+" where ac61.aaa036=aa17.aaa036 and ac61.aac001=ac60.aac001 and aa17.eae003=ac60.eae003"
//			+" and ac60.eae003 in ('10','13','16') and "+ffny+">=ac61.aae041 and ("+ffny+"<=ac61.aae042 or ac61.aae042 is null) group by ac60.aac001,ac60.eae003) ac61,"
//			+"(select ic09.aaz308,ic09.aac001,ic09.aae199 aaz001,ic09.aae140 eae003,nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia004='4050'),0)+nvl((select to_number(eia008) from iaa2 a,ic11 b where b.aac001=ic09.aac001  and b.aae002 = ic09.aae002 and a.aaz308=b.aaz308 and a.eia003='1002' and a.eia004='4050'),0) yylj,"
//			+"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.eaz035 <> 4379787 and a.aac001=ic09.aac001 and b.aaz002=ic09.aaz002 and b.aaz309='ACD1' and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,"
//			+"decode(ic09.eie002,'1',0,1) zjrs,decode(ic09.aae140,'10',decode(ic09.eie002,'1','02',decode(ic09.eic081,'06','13','07','13','08','13','01')),'13',decode(ic09.eac115,'1','03','04'),'05') eic030,"
//			+"null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Ic09 ic09 where ic09.aae140 in ('10','13','16') and ic09.aae002="+aae002
//			
//			//待遇恢复
//			+" union all select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=acd7.aac001 and t.aaa036=a.aaa036 and a.eae003=acd7.eae003 " +
//					"  And a.aaa036 Not In (Select aaa036 From ac78 ac78,ac79 ac79 Where ac78.aaz308=ac79.aaz308 And ac78.aae002=acd7.aae002 And ac78.aac001=acd7.aac001) and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj," +
//			"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.aac001=acd7.aac001 and b.aaz002=acd7.aaz002 and b.aaz309='ACD1' "
//			+"and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,1 zjrs,'06' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Acd7 acd7 where acd7.eae003 in ('10','13','16') and acd7.eac059='1002' and acd7.aae002="+aae002
//			
//			//单位增加
//			+" union all select acd3.aaz308,acd3.aac001,ac60.aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,1 zjrs,'07' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select acd5.aaz308,acd5.aac001,acd5.aaz001,acd5.eae003,"
//			+"(select sum(ac79.aae019-ac79.eae019) from Ac78 ac78,Ac79 ac79 where ac78.aaz002=acd5.aaz002 and ac78.aaz308=ac79.aaz308) yylj,"
//			+"acd5.eac046 bfje,0 zjrs,'08' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd5 acd5 where acd5.eae003 in ('10','13','16') and acd5.aae002="+aae002
//			
//			+" union all select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
//			+"nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj,"
//			+"sum(nvl(decode(ac82.eaz035,0,ac83.aae019,0),0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308 "
//			+"and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+) and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101962' "
//		    +"GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,ace2.aaa036,ace3.eae034"
//			
////			 +" union all " +
////			 		"(select AAZ308,AAC001,AAZ001,EAE003,sum(YYLJ) yylj,sum(BFJE) bfje,ZJRS," +
////	        		"EIC030,AAE042,AIC249,AIC250,EIC007,EIC008,EIC015,EAC046,JSRS,EIC031 " +
////	        		"from (" +
////	        		" select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,nvl(" +
////	        		"(select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj, " +
////	        		"  sum(nvl(ac83.aae019,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008," +
////	        		"0 eic015,0 eac046,0 jsrs,'' eic031   " +
////	        		"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 " +
////	        		"where ace2.eae003 in ('10','13','16')   and ace2.aae002="+aae002+"  and ace2.aaz308=ace3.aaz308    " +
////	        		" and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+)    " +
////	        		" and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101451'    " +
////	        		" GROUP BY ace2.aaz308, ace2.aaa036, ace3.eae034,ac60.aac001,ac60.aaz001,ac60.eae003" +
////	        		")   " +
////	        		"group by  AAZ308,AAC001,AAZ001,EAE003,ZJRS,EIC030,AAE042,AIC249,AIC250,EIC007," +
////	        		"EIC008,EIC015,EAC046,JSRS,EIC031) " 	
//			
//			//+" union all "
//			//+"select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
//			//+"sum(nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0)) yylj,"
//			//+"sum(nvl(ace3.eae034,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			//+"from (select a.eaz047,a.aac001,a.aaz308,b.aae019 from ac83 b,ac82 a where a.eaz047=b.eaz047 )  ac83,Ac60 ac60,Ace3 ace3,Ace2 ace2  where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308  and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac83.aaz308(+)  and ace3.aac001=ac83.aac001(+)  and ace2.aaa036<>'101451' GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003"
//			//调资死亡扣回
//			+" union all  select ac82return.aaz308back,ac82return.aac001,ac82return.aaz001,ac82return.eae003,0 yylj,sum(ac83return.aae019) bfje,0 zjrs,'11' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from AC82RETURN ac82return ,AC83RETURN ac83return   where ac83return.eaz047=ac82return.eaz047 and ac82return.aae002="+aae002+"   and ac82return.eaz035 <> 4379787 and   ac82return.eae003 in ('10','13','16')  group by ac82return.aaz308back ,ac82return.aac001,ac82return.aaz001,ac82return.eae003"
//			//小病包干
//			+" union all  select ic15.aaz308old,ic15.aac001,ac60.aaz001,ac60.eae003,0 yylj,  ic15.eac046  bfje,0 zjrs,'12' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from Ic15 ic15 ,Ac60 ac60,Aa50 aa50,Ae02 ae02 where ic15.aaz308old=aa50.aaz308 and aa50.aaz002=ae02.aaz002 and ae02.aae002="+aae002+" and ac60.aac001=ic15.aac001 and ic15.aae100='1' "
//			
//			+" union all " 
//			+"select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,0 yylj,0 bfje,0 zjrs,'' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,decode(acd7.eac059,'1001','01','06') eic031 "
//			+"from Acd7 acd7 where acd7.eae003 in ('10','13','16') and (acd7.eac059='1001' OR (acd7.eac059='1003' and acd7.eac060='100305') ) and acd7.aae002="+aae002
//			+" union all select ic05.aaz308,ic05.aac001,ic05.aaz001,ic05.aae140 eae003,0 yylj,0 bfje,0 zjrs,'' eic030,ic05.aae042,ic05.aic249,ic05.aic250,ic05.eic007,ic05.eic008,ic05.eic015,ic05.eac046,decode(nvl(ic05.aae116,'0'),'0',1,0) jsrs,'02' eic031 "
//			+"from Ic05 ic05,Ae02 ae02 where ic05.aae140 in ('10','13','16') and ic05.eac044 in ('05','06','11','12') and ic05.aaz002=ae02.aaz002"
//			+" and ((ic05.aae002="+aae002+" and ic05.aae042<"+aae002+") or (ic05.aae002="+Date.addMonthYM(aae002,-1)+" and ic05.aae042="+Date.addMonthYM(aae002,-1)+"))"
//			
//			//单位减少
//			+" union all select acd3.aaz308,acd3.aac001,to_number(acd4.eae017) aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,0 zjrs,'' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,'05' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select a.aaz308,a.aac001,ac60.aaz001,ac60.eae003,a.bytfje yylj,0 bfje,0 zjrs,'10' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Ac60 ac60,(select ac60.aac001,ac60.eae003,max(ac78.aaz308) aaz308,sum(ac61.aae019) bytfje from Ac61 ac61,Ac60 ac60,Aa17 aa17,Ac78 ac78,Ac79 ac79 where ac61.aac001=ac60.aac001 AND ac78.aaz308=ac79.aaz308 AND ac79.aae019=ac61.aae019 AND ac79.aae042=ac61.aae042 AND ac78.aac001=ac61.aac001 "
//			+"and (ac60.aae116='0' or (ac60.aae116='2' and ac60.aac001 in (select t.aac001 from ic05 t where t.aae002="+aae002+" and t.aae042="+aae002+" and t.eac044 in ('05','06','11','12')))) "
//			+"and ac60.eae003 in ('10','13','16') AND aa17.aaa036=ac61.aaa036 and ac60.eae003=aa17.eae003 AND aa17.eae003 IN ('10','13','16') and ac61.aae042=sbp_common.F_AddMonths("+aae002+",-1) group by ac60.aac001,ac60.eae003) a where ac60.aac001=a.aac001 and ac60.eae003=a.eae003 and ac60.eae003 in ('10','13','16')"
//			
//			+") acd7"
			+",Aa50 aa50 where ac01.aac001=acd7.aac001 and ac01.aac001=ic10.aac001 and ac01.aac001=ac60.aac001 and acd7.eae003=ac60.eae003"
			+" and ic10.aae140=ac60.eae003 and ac60.eae003 in ('10','13','16') and acd7.aaz001=ab01.aaz001 and acd7.aaz001=ae10.aaz001 and acd7.aac001=ac61.aac001(+) and acd7.eae003=ac61.eae003(+) and acd7.aaz308=aa50.aaz308 and aa50.aae016='1'";
		
		
		querySQLSim = "select (select aa10.aaa103 from V_aa10 aa10 where aa10.aaa100='AAE011' AND aa10.aaa102=aa50.aae011) 操作员,"
			+"ab01.aab001 单位编码,ae10.aab004 单位名称,ac01.eac001 社保编码,ac01.aac003 姓名,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别,"
			+"ac01.aae135 证件号码,"
			+"decode(nvl(ac01.aac007,0),0,'',floor(ac01.aac007/10000)||'-'||substr(ac01.aac007,5,2)) 工作时间,"
			//+"floor((ic10.aae200+ic10.aae201)/12)||'年'||mod((ic10.aae200+ic10.aae201),12)||'月' 累计缴费年限,"
			+"floor((ic10.eic022)/12)||'年'||mod((ic10.eic022),12)||'月' 累计缴费年限,"
			+"to_char(ic10.aic162,'yyyy-MM') 退休日期,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别,"
			+"(select aa10.aaa103 from V_Aa10 aa10 where aa10.aaa100='AAE008' and aa10.aaa102=ac60.aae008) 委托银行,"
			+"ac60.eaz049 异地发放银行,ac60.aae010 银行账号,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz+acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz-acd7.yylj,'09',ac61.txgz-acd7.yylj,'11',0,'12',0,acd7.yylj) 原养老金,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',ac61.txgz,'06',acd7.yylj,'07',acd7.yylj,'08',ac61.txgz,'09',ac61.txgz,'11',0,'12',0,'03',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009) 月养老金,"
			+"decode(nvl(acd7.eic030,''),'',0,'10',acd7.yylj*(-1),'08',acd7.yylj,'09',acd7.yylj,'06',acd7.yylj,'07',acd7.yylj,'11',0,'12',0,'03',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),'04',ic10.eic009-acd7.yylj+(select eaa023  from aa02 where eaa022='81' and eaa021=(select max(eaa021) from aa02 where eaa022='81' and eaa021<="+aae002+")),ic10.eic009-acd7.yylj) 月增加养老金,"
			+"acd7.bfje 补发金额,acd7.zjrs 增加人数,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC030' and aa10.aaa102=acd7.eic030) 增加原因,"
			+"decode(nvl(acd7.aae042,0),0,'',floor(acd7.aae042/100)||'-'||substr(acd7.aae042,5,2)) 死亡日期,"
			+"acd7.aic249 丧葬费,acd7.aic250 抚恤金,(acd7.eic007+acd7.eic008) 个人帐专户额,acd7.eic015 扣款金额,acd7.eac046 支付金额,decode(acd7.jsrs,1,decode(acd7.eic031,'05',acd7.yylj,ac61.txgz),0) 月养老金,acd7.jsrs 减少人数,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='EIC031' and aa10.aaa102=acd7.eic031) 减少原因,"
			+"aa50.aae036 操作时间"
			+" from Ac01 ac01,Ab01 ab01,Ae10 ae10,Ic10 ic10,Ac60 ac60,ylzsjtdy ac61,ylzsjt acd7"
//			+"(select ac60.aac001,ac60.eae003,sum(ac61.aae019) txgz from Ac61 ac61,Aa17 aa17,Ac60 ac60"
//			+" where ac61.aaa036=aa17.aaa036 and ac61.aac001=ac60.aac001 and aa17.eae003=ac60.eae003"
//			+" and ac60.eae003 in ('10','13','16') and "+ffny+">=ac61.aae041 and ("+ffny+"<=ac61.aae042 or ac61.aae042 is null) group by ac60.aac001,ac60.eae003) ac61,"
//			+"(select ic09.aaz308,ic09.aac001,ic09.aae199 aaz001,ic09.aae140 eae003,nvl((select to_number(eia008) from iaa2 where aaz308=ic09.aaz308 and eia004='4050'),0)+nvl((select to_number(eia008) from iaa2 a,ic11 b where b.aac001=ic09.aac001 and b.aae002 = ic09.aae002 and a.aaz308=b.aaz308 and a.eia003='1002' and a.eia004='4050'),0) yylj,"
//			+"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.eaz035 <> 4379787  and a.aac001=ic09.aac001 and b.aaz002=ic09.aaz002 and b.aaz309='ACD1' and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,"
//			+"decode(ic09.eie002,'1',0,1) zjrs,decode(ic09.aae140,'10',decode(ic09.eie002,'1','02',decode(ic09.eic081,'06','13','07','13','08','13','01')),'13',decode(ic09.eac115,'1','03','04'),'05') eic030,"
//			+"null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Ic09 ic09 where ic09.aae140 in ('10','13','16') and ic09.aae002="+aae002
//			//待遇恢复
//			+" union all select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=acd7.aac001 and t.aaa036=a.aaa036 and a.eae003=acd7.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj," +
//			"nvl((select nvl(a.eac046,0) from Ac82 a,Aa50 b where a.aaz308=b.aaz308 and a.aac001=acd7.aac001 and b.aaz002=acd7.aaz002 and b.aaz309='ACD1' "
//			+"and a.eae003 in ('10','13','16') and a.aae002="+aae002+"),0) bfje,1 zjrs,'06' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 from Acd7 acd7 where acd7.eae003 in ('10','13','16') and acd7.eac059='1002' and acd7.aae002="+aae002
//			
//			//单位增加
//			+" union all select acd3.aaz308,acd3.aac001,ac60.aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,1 zjrs,'07' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select acd5.aaz308,acd5.aac001,acd5.aaz001,acd5.eae003,"
//			+"(select sum(ac79.aae019-ac79.eae019) from Ac78 ac78,Ac79 ac79 where ac78.aaz002=acd5.aaz002 and ac78.aaz308=ac79.aaz308) yylj,"
//			+"acd5.eac046 bfje,0 zjrs,'08' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Acd5 acd5 where acd5.eae003 in ('10','13','16') and acd5.aae002="+aae002
//			
//			+" union all select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
//			+"nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0) yylj,"
//			+"sum(nvl(decode(ac82.eaz035,0,ac83.aae019,0),0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Ace2 ace2,Ace3 ace3,Ac60 ac60,Ac82 ac82,Ac83 ac83 where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308 "
//			+"and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac82.aaz308(+) and ace3.aac001=ac82.aac001(+) and ac82.eaz047=ac83.eaz047(+) and ace2.aaa036<>'101962' "
//		    +"GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,ace2.aaa036,ace3.eae034"
//		
//			//+" union all " 
//			//+" select ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003,"
//			//+"sum(nvl((select ace3.eae034 from Aa17 aa17 where ace2.aaa036=aa17.aaa036 and aa17.eae004='0'),0)) yylj,"
//			//+"sum(nvl(ace3.eae034,0)) bfje,0 zjrs,'09' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			//+"from (select a.eaz047,a.aac001,a.aaz308,b.aae019 from ac83 b,ac82 a where a.eaz047=b.eaz047 )  ac83,Ac60 ac60,Ace3 ace3,Ace2 ace2  where ace2.eae003 in ('10','13','16') and ace2.aae002="+aae002+" and ace2.aaz308=ace3.aaz308  and ace2.eae003=ac60.eae003 and ace3.aac001=ac60.aac001 and ace3.aaz308=ac83.aaz308(+)  and ace3.aac001=ac83.aac001(+)  and ace2.aaa036<>'101451' GROUP BY ace2.aaz308,ac60.aac001,ac60.aaz001,ac60.eae003"
//			//调资死亡扣回
//			+" union all  select ac82return.aaz308back,ac82return.aac001,ac82return.aaz001,ac82return.eae003,0 yylj,sum(ac83return.aae019) bfje,0 zjrs,'11' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from AC82RETURN ac82return ,AC83RETURN ac83return   where ac83return.eaz047=ac82return.eaz047 and ac82return.eaz035 <> 4379787 and ac82return.aae002="+aae002+"  and   ac82return.eae003 in ('10','13','16')  group by ac82return.aaz308back ,ac82return.aac001,ac82return.aaz001,ac82return.eae003"
//			//小病包干
//			+" union all  select ic15.aaz308old,ic15.aac001,ac60.aaz001,ac60.eae003,0 yylj,  ic15.eac046  bfje,0 zjrs,'12' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031  from Ic15 ic15 ,Ac60 ac60,Aa50 aa50,Ae02 ae02 where ic15.aaz308old=aa50.aaz308 and aa50.aaz002=ae02.aaz002 and ae02.aae002="+aae002+" and ac60.aac001=ic15.aac001 and ic15.aae100='1' "
//			
//			+" union all " 
//			+ "select acd7.aaz308,acd7.aac001,acd7.aaz001,acd7.eae003,0 yylj,0 bfje,0 zjrs,'' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,decode(acd7.eac059,'1001','01','06') eic031 "
//			+"from Acd7 acd7 where acd7.eae003 in ('10','13','16') and (acd7.eac059='1001' OR (acd7.eac059='1003' and acd7.eac060='100305') ) and acd7.aae002="+aae002
//			+" union all select ic05.aaz308,ic05.aac001,ic05.aaz001,ic05.aae140 eae003,0 yylj,0 bfje,0 zjrs,'' eic030,ic05.aae042,ic05.aic249,ic05.aic250,ic05.eic007,ic05.eic008,ic05.eic015,ic05.eac046,decode(nvl(ic05.aae116,'0'),'0',1,0) jsrs,'02' eic031 "
//			+"from Ic05 ic05,Ae02 ae02 where ic05.aae140 in ('10','13','16') and ic05.eac044 in ('05','06','11','12') and ic05.aaz002=ae02.aaz002"
//			+" and ((ic05.aae002="+aae002+" and ic05.aae042<"+aae002+") or (ic05.aae002="+Date.addMonthYM(aae002,-1)+" and ic05.aae042="+Date.addMonthYM(aae002,-1)+"))"
//			
//			//单位减少
//			+" union all select acd3.aaz308,acd3.aac001,to_number(acd4.eae017) aaz001,ac60.eae003,(select nvl(sum(t.aae019),0) from ac61 t,aa17 a where t.aac001=ac60.aac001 and t.aaa036=a.aaa036 and a.eae003=ac60.eae003 and t.aae041<"+aae002+" and "+aae002+">=t.aae041 and ("+aae002+"<=t.aae042 or t.aae042 is null)) yylj,0 bfje,0 zjrs,'' eic030, null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,1 jsrs,'05' eic031 "
//			+"from Acd3 acd3,Acd4 acd4,Ac60 ac60 where acd3.aac001=ac60.aac001 and ac60.eae003 in ('10','13','16') and acd3.aaz159=ac60.aaz159 and acd3.aaz308=acd4.aaz308 and acd4.eae001='AC60' and acd4.eae015='AAZ001' and ac60.aae116='0' and acd3.aae002="+aae002
//			
//			+" union all select a.aaz308,a.aac001,ac60.aaz001,ac60.eae003,a.bytfje yylj,0 bfje,0 zjrs,'10' eic030,null aae042,0 aic249,0 aic250,0 eic007,0 eic008,0 eic015,0 eac046,0 jsrs,'' eic031 "
//			+"from Ac60 ac60,(select ac60.aac001,ac60.eae003,max(ac78.aaz308) aaz308,sum(ac61.aae019) bytfje from Ac61 ac61,Ac60 ac60,Aa17 aa17,Ac78 ac78,Ac79 ac79 where ac61.aac001=ac60.aac001 AND ac78.aaz308=ac79.aaz308 AND ac79.aae019=ac61.aae019 AND ac79.aae042=ac61.aae042 AND ac78.aac001=ac61.aac001 "
//			+"and (ac60.aae116='0' or (ac60.aae116='2' and ac60.aac001 in (select t.aac001 from ic05 t where t.aae002="+aae002+" and t.aae042="+aae002+" and t.eac044 in ('05','06','11','12')))) "
//			+"and ac60.eae003 in ('10','13','16') AND aa17.aaa036=ac61.aaa036 and ac60.eae003=aa17.eae003 AND aa17.eae003 IN ('10','13','16') and ac61.aae042=sbp_common.F_AddMonths("+aae002+",-1) group by ac60.aac001,ac60.eae003) a where ac60.aac001=a.aac001 and ac60.eae003 =a.eae003 and ac60.eae003 in ('10','13','16')"
//			
//			+") acd7" 
			+",Aa50 aa50 where ac01.aac001=acd7.aac001 and ac01.aac001=ic10.aac001 and ac01.aac001=ac60.aac001 and acd7.eae003=ac60.eae003"
			+" and ic10.aae140=ac60.eae003 and ac60.eae003 in ('10','13','16') and acd7.aaz001=ab01.aaz001 and acd7.aaz001=ae10.aaz001 and acd7.aac001=ac61.aac001(+) and acd7.eae003=ac61.eae003(+) and acd7.aaz308=aa50.aaz308 and aa50.aae016='1'";
		
		
			
		var aac001 = document.all.aac001.value;
		if(aac001 !=null && aac001 != ""){
			sql = sql + " and acd7.aac001="+aac001;
			querySQLSim = querySQLSim + " and acd7.aac001="+aac001;
		}	
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001 !=null && aaz001 != ""){
			sql = sql + " and acd7.aaz001="+aaz001;
			querySQLSim = querySQLSim + " and acd7.aaz001="+aaz001;
		}
		
		var aab301 = document.all.aab301.value;
		if(aab301 !=null && aab301 != ""){
			sql = sql + " and ae10.aab301="+aab301;
			querySQLSim = querySQLSim + " and ae10.aab301="+aab301;
		}
		
		var aae011 = document.all.aae011.value;
		if(aae011 !=null && aae011 != ""){
//			if(aae011 == '221007' || aae011 == '13800075'){
//				sql = sql + " and (aa50.aae011='"+aae011+"' or acd7.aaz001 in (47224,47225,47226))";
//				querySQLSim = querySQLSim + " and (aa50.aae011='"+aae011+"' OR acd7.aaz001 in (47224,47225,47226))";
//			}else{
//				sql = sql + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//			}

//			if(aae011 == 'tz'){
//				sql = sql + " and acd7.aaz001 in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and acd7.aaz001 in (47224,47225,47226)";
//			}else{
//				sql = sql + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//				querySQLSim = querySQLSim + " and aa50.aae011='"+aae011+"' and acd7.aaz001 not in (47224,47225,47226)";
//			}
			
			sql = sql + " and aa50.aae011='"+aae011+"'";
			querySQLSim = querySQLSim + " and aa50.aae011='"+aae011+"'";	
		}
		
		var aae036 = document.all.aae036.value;
		if(aae036 !=null && aae036 != ""){
			sql = sql + " and to_char(aa50.aae036,'yyyy-MM-dd')='"+aae036+"'";
			querySQLSim = querySQLSim + " and to_char(aa50.aae036,'yyyy-MM-dd')='"+aae036+"'";
		}
		
		sql = sql+") ";
		
		var querySQL = sql_total+sql1+sql+" union all "+sql2+sql+")";
    	querySQL += " order by aae036 desc";
		querySQLSim += " order by aa50.aae036 desc";
		
		//odin.alert(querySQL);
		
    	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);	
		//document.all.aae002.value=querySQL;	
		canSave = true;	
	}
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;	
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
	
	function aae036Date(obj){
		var aae036=document.all.aae036.value;
		if(controlDate(obj,aae036.length)==false){
			document.all.aae036.value="";
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
		

