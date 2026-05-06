 	var fileNameSim = "导出全部记录";
	 var sheetNameSim = "导出全部记录";
	 var querySQLSim = "";

function query(){
	var ywlx   = document.all.ywlx.value;
	var aae002 = document.all.aae002.value;
	var aab301 = document.all.aab301.value;
	var sql ="";
	var sql1="";
	if(aae002==''||aae002== null){
		alert("请选择业务期");
		return false;	
	}
	if(ywlx==''||ywlx==null){
		alert("请选择业务类型");
		return false;
	}
	if(ywlx==1){//单位新增
		sql = "select distinct a.aab001,e.aab004,g.eac001,g.aac001,g.aae135,g.aac003,h.eae020,h.akc021,h.aae030,h.aae031,i.ekb028,i.eke132 "+
					"from ab01 a,aa50 b,ae02 c,ae10 e,ac20 f,ac01 g,kc51 h,ac58 i where a.aaz308=b.aaz308 and b.aaz002=c.aaz002  and c.aaa121='A10003' "+	
			 		"and a.aaz001=e.aaz001 and a.aaz001=f.aaz001 and f.aac001=g.aac001 and f.aaz159=i.aaz159 and f.aac001=h.aac001 "+
			 		"and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'" ;
	 querySQLSim="select distinct a.aab001 单位编码,e.aab004 单位名称,g.eac001 人员编码,g.aae135 身份证,g.aac003 姓名,sbp_public.f_Get_Codeview('EAE020',h.eae020) 医保险种类型,"+
	 				"sbp_public.f_Get_Codeview('akc021',h.akc021) 医疗人员类别,h.aae030 待遇开始,h.aae031 待遇结束,i.ekb028 本年划入,i.eke132 本年清退 "+
					"from ab01 a,aa50 b,ae02 c,ae10 e,ac20 f,ac01 g,kc51 h,ac58 i where a.aaz308=b.aaz308 and b.aaz002=c.aaz002  and c.aaa121='A10003' "+	
			 		"and a.aaz001=e.aaz001 and a.aaz001=f.aaz001 and f.aac001=g.aac001 and f.aaz159=i.aaz159 and f.aac001=h.aac001 "+
			 		"and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'" ;

		 
		 
		 	if(aae002){
		 		sql1 =sql1 +" and c.aae002= "+aae002;
		 	}
		 	if(aab301){
		 		sql1 = sql1 +" and e.aab301 ='"+aab301+"'";
		 	}
		 	sql1 = sql1 +" order by a.aab001,g.eac001,h.aae030";
		 	querySQLSim = querySQLSim +sql1;
 		sql =sql + sql1 ;
	}
	if(ywlx==2){//单位变更
	sql ="select distinct a.aab001,e.aab004,g.eac001,g.aac001,g.aae135,g.aac003,h.eae020,h.akc021,h.aae030,h.aae031,i.ekb028,i.eke132 "+
		"from ab01 a,aa50 b,ae02 c,ab02 d,ae10 e,ac20 f,ac01 g,kc51 h,ac58 i where d.aaz308=b.aaz308 and b.aaz002=c.aaz002  and c.aaa121='A10006' "+
		"and d.aae140 like '2%' and d.aaz001=a.aaz001 and d.aaz001=e.aaz001 and a.aaz001=f.aaz001 and f.aac001=g.aac001 and f.aaz159=i.aaz159 "+
		"and f.aac001=h.aac001 and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'"; 

	querySQLSim ="select distinct a.aab001 单位编码,e.aab004 单位名称,g.eac001 人员编码,g.aae135 身份证,g.aac003 姓名,sbp_public.f_Get_Codeview('EAE020',h.eae020) 医保险种类型,"+
		"sbp_public.f_Get_Codeview('akc021',h.akc021) 医疗人员类别,h.aae030 待遇开始,h.aae031 待遇结束,i.ekb028 本年划入,i.eke132 本年清退 "+	
		"from ab01 a,aa50 b,ae02 c,ab02 d,ae10 e,ac20 f,ac01 g,kc51 h,ac58 i where d.aaz308=b.aaz308 and b.aaz002=c.aaz002  and c.aaa121='A10006' "+
		"and d.aae140 like '2%' and d.aaz001=a.aaz001 and d.aaz001=e.aaz001 and a.aaz001=f.aaz001 and f.aac001=g.aac001 and f.aaz159=i.aaz159 "+
		"and f.aac001=h.aac001 and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'";		if(aae002){
		 		sql1 =sql1 +" and c.aae002= "+aae002;
		 	}
		 	if(aab301){
		 		sql1 = sql1 +" and e.aab301 ='"+aab301+"'";
		 	}
		 	sql1 = sql1 +" order by a.aab001,g.eac001,h.aae030";
			querySQLSim = querySQLSim +sql1;
			sql =sql+sql1;	
	}
	if(ywlx==3){//人员新增
	sql = "select distinct b.aab001,e.aab004,g.eac001,g.aac001,g.aae135,g.aac003,h.eae020,h.akc021,h.aae030,h.aae031,i.ekb028,i.eke132 "+
		" from v_ac20 a,ab01 b,aa50 c,ae02 d,ae10 e,ac01 g,kc51 h,ac58 i where a.aaz001=b.aaz001 and b.eab014='0' and d.aaa121 in ( 'A20052','A20002','A40008','A40005') "+
		" and a.aaz308=c.aaz308 and c.aaz002=d.aaz002 and b.aaz001=e.aaz001 and a.aac001=g.aac001 and g.aac001=h.aac001 and a.aaz159=i.aaz159 and a.aae140 like '2%' "+
		" and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1' ";
	
	querySQLSim ="select distinct b.aab001 单位编码,e.aab004 单位名称,g.eac001 人员编码,g.aae135 身份证,g.aac003 姓名,sbp_public.f_Get_Codeview('EAE020',h.eae020) 医保险种类型,"+
		"sbp_public.f_Get_Codeview('akc021',h.akc021) 医疗人员类别,h.aae030 待遇开始,h.aae031 待遇结束,i.ekb028 本年划入,i.eke132 本年清退"+
		" from v_ac20 a,ab01 b,aa50 c,ae02 d,ae10 e,ac01 g,kc51 h,ac58 i where a.aaz001=b.aaz001 and b.eab014='0' and d.aaa121 in ( 'A20052','A20002','A40008','A40005') "+
		" and a.aaz308=c.aaz308 and c.aaz002=d.aaz002 and b.aaz001=e.aaz001 and a.aac001=g.aac001 and g.aac001=h.aac001 and a.aaz159=i.aaz159 and a.aae140 like '2%' "+
		" and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1' ";
			
			if(aae002){
		 		sql1 =sql1 +" and d.aae002= "+aae002;
		 	}
		 	if(aab301){
		 		sql1 = sql1 +" and e.aab301 ='"+aab301+"'";
		 	}
		 	sql1 = sql1 +" order by b.aab001,g.eac001,h.aae030";
		querySQLSim = querySQLSim +sql1;
		sql =sql+sql1;
	}
	if(ywlx==4){//人员减少
 	sql ="select distinct b.aab001,e.aab004,g.eac001,g.aac001,g.aae135,g.aac003,h.eae020,h.akc021,h.aae030,h.aae031,i.ekb028,i.eke132 "+
	 	" from v_ac20 a,ab01 b,aa50 c,ae02 d,ae10 e,ac01 g,kc51 h,ac58 i where a.aaz001=b.aaz001 and b.eab014='0' and d.aaa121 in ( 'A20007','A20053','A40004')"+
	 	" and a.aaz308=c.aaz308 and c.aaz002=d.aaz002 and b.aaz001=e.aaz001 and a.aac001=g.aac001 and g.aac001=h.aac001 and a.aaz159=i.aaz159 "+
	 	" and a.aae140 like '2%' and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'  ";
	
	querySQLSim ="select distinct b.aab001 单位编码,e.aab004 单位名称,g.eac001 人员编码,g.aae135 身份证,g.aac003 姓名,sbp_public.f_Get_Codeview('EAE020',h.eae020) 医保险种类型,"+
		"sbp_public.f_Get_Codeview('akc021',h.akc021) 医疗人员类别,h.aae030 待遇开始,h.aae031 待遇结束,i.ekb028 本年划入,i.eke132 本年清退 "+
	 	" from v_ac20 a,ab01 b,aa50 c,ae02 d,ae10 e,ac01 g,kc51 h,ac58 i where a.aaz001=b.aaz001 and b.eab014='0' and d.aaa121 in ( 'A20007','A20053','A40004')"+
	 	" and a.aaz308=c.aaz308 and c.aaz002=d.aaz002 and b.aaz001=e.aaz001 and a.aac001=g.aac001 and g.aac001=h.aac001 and a.aaz159=i.aaz159 "+
	 	" and a.aae140 like '2%' and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'  ";
	
		if(aae002){
		 		sql1 =sql1 +" and d.aae002= "+aae002;
		}
		if(aab301){
		 		sql1 = sql1 +" and e.aab301 ='"+aab301+"'";
		}
		 	sql1 = sql1 +" order by b.aab001,g.eac001,h.aae030";
		querySQLSim = querySQLSim +sql1;
		sql =sql+sql1;	
	}
	if(ywlx==5){//人员在职转退休
		sql ="select distinct b.aab001,e.aab004,g.eac001,g.aac001,g.aae135,g.aac003,h.eae020,h.akc021,h.aae030,h.aae031,i.ekb028,i.eke132 "+
			" from v_ac02 a,ac20 f,ab01 b,aa50 c,ae02 d,ae10 e,ac01 g,kc51 h,ac58 i where f.aaz001=b.aaz001 and b.eab014='0' and d.aaa121 in ( 'A20083')"+
			" and a.aaz308=c.aaz308 and c.aaz002=d.aaz002 and a.aaz159=f.aaz159 and b.aaz001=e.aaz001 and a.aac001=g.aac001 and g.aac001=h.aac001 "+
			" and a.aaz159=i.aaz159 and a.aae140 like '2%' and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'  ";
		querySQLSim  ="select distinct b.aab001 单位编码,e.aab004 单位名称,g.eac001 人员编码,g.aae135 身份证,g.aac003 姓名,sbp_public.f_Get_Codeview('EAE020',h.eae020) 医保险种类型,"+
			"sbp_public.f_Get_Codeview('akc021',h.akc021) 医疗人员类别,h.aae030 待遇开始,h.aae031 待遇结束,i.ekb028 本年划入,i.eke132 本年清退" +
			" from v_ac02 a,ac20 f,ab01 b,aa50 c,ae02 d,ae10 e,ac01 g,kc51 h,ac58 i where f.aaz001=b.aaz001 and b.eab014='0' and d.aaa121 in ( 'A20083')"+
			" and a.aaz308=c.aaz308 and c.aaz002=d.aaz002 and a.aaz159=f.aaz159 and b.aaz001=e.aaz001 and a.aac001=g.aac001 and g.aac001=h.aac001 "+
			" and a.aaz159=i.aaz159 and a.aae140 like '2%' and i.aae001=to_char(sysdate,'yyyy') and i.aae140='20' and h.aae100='1'  ";
		
		if(aae002){
		 		sql1 =sql1 +" and d.aae002= "+aae002;
		}
		if(aab301){
		 		sql1 = sql1 +" and e.aab301 ='"+aab301+"'";
		}
		 	sql1 = sql1 +" order by b.aab001,g.eac001,h.aae030";
		querySQLSim = querySQLSim +sql1;
		sql =sql+sql1;	
	
	}
	 			
//	 			document.all.aae002.value = sql;
	 			var params = {};
			     params.querySQL = sql;
			     params.sqlType = "SQL";
			     odin.loadPageGridWithQueryParams('grid', params);
			     
}

function expPersonInfo(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}


function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001; 
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aac001+");'>"+value+"</a>";
	   }   
	}
	
	
	function openWindow(aac001){
	    var tabs=top.main.tabs;
	    var aid="4028c7be16f518780116f51fe87f0006";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}		
			odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
	}

