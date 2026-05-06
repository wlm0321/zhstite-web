
	var canSave = false;

	var fileNameSim = "退休人员帐号修改查询";
	var sheetNameSim = "退休人员帐号修改查询";
	var querySQLSim = "";
	
	function doQuery(){
		
		var eae003 = "";
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			 eae003 = "('10','13','16')";
		}
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			 eae003 = "('11')";
		}
	
		var sql= "select operatorname,to_char(aae015,'yyyy-MM-dd hh24:mi:ss') aae015,aac001,aaz308,aab001 ,aab004,eac001 ,aae135,aic162,aac003 ,LZH,XZH,LDZ,XDZ,LYH,XYH  from (   " +
			"select  distinct  a.aac001,a.aaz308,  h.aab001 ,c.aab004,e.eac001 ,e.aae135,t.aae015,w.operatorname," +
			" to_char(d.aic162,'yyyyMM') aic162,e.aac003 ," +
			"(select EAE017 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE010') LZH," +
			"(select EAE018 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE010') XZH ," +
			"(select EAE017 from acd4 b where b.aaz308=a.aaz308 and eae015='EAZ049') LDZ ," +
			"(select EAE018 from acd4 b where b.aaz308=a.aaz308 and eae015='EAZ049') XDZ ," +
			"(select EAE017 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE008') LYH ," +
			"(select EAE018 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE008') XYH " +
			"from acd3 a  ,ab01 h , ae10 c , ic10 d ,ac01 e,ac60 f ,AA50 t , SYSUSER w   " +
			"where  a.aac001=d.aac001 and a.aac001 =e.aac001  " +
			"and  h.aaz001=c.aaz001 and  h.aaz001=f.aaz001 and t.aaz308=a.aaz308 and t.aae014=w.username " +
			"and a.aac001=f.aac001   and f.eae003 in"+eae003 ;
	
	 		
      	var bgAae002=document.all.bgAae002.value;
		var edAae002=document.all.edAae002.value;	
		
    	if(bgAae002!=null && bgAae002!=""){
			sql = sql + " and a.aae002>="+bgAae002;
		}
		
		if(edAae002!=null && edAae002!=""){
			sql = sql + " and a.aae002<="+edAae002;
		}
    	
    	sql += " order  by h.aab001 ,e.eac001 ,t.aae015  )  where  XZH is not null or XDZ is not null or XYH is not null ";
	
    	var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);	
    	
    	querySQLSim = "select operatorname 操作员,to_char(aae015,'yyyy-MM-dd hh24:mi:ss')操作时间,aab001 单位编码,aab004 单位名称,eac001  社保编码 ,aae135 证件号码,aic162 退休日期,aac003 姓名,LZH 修改前帐号,XZH 修改后帐号,LDZ 修改前地址,XDZ 修改后地址,LYH 修改前银行,XYH 修改后银行 from (   " +
			"select  distinct  a.aac001,a.aaz308,  h.aab001 ,c.aab004,e.eac001 ,e.aae135,e.aae135,t.aae015,w.operatorname," +
			" to_char(d.aic162,'yyyyMM') aic162,e.aac003 ," +
			"(select EAE017 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE010') LZH," +
			"(select EAE018 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE010') XZH ," +
			"(select EAE017 from acd4 b where b.aaz308=a.aaz308 and eae015='EAZ049') LDZ ," +
			"(select EAE018 from acd4 b where b.aaz308=a.aaz308 and eae015='EAZ049') XDZ ," +
			"(select EAE017 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE008') LYH ," +
			"(select EAE018 from acd4 b where b.aaz308=a.aaz308 and eae015='AAE008') XYH " +
			"from acd3 a  ,ab01 h , ae10 c , ic10 d ,ac01 e,ac60 f ,AA50 t , SYSUSER w  " +
			"where  a.aac001=d.aac001 and a.aac001 =e.aac001  " +
			"and  h.aaz001=c.aaz001 and  h.aaz001=f.aaz001 and t.aaz308=a.aaz308 and t.aae014=w.username   " +
			"and a.aac001=f.aac001   and f.eae003 in"+eae003 ;
    	
    	if(bgAae002!=null && bgAae002!=""){
			querySQLSim = querySQLSim + " and a.aae002>="+bgAae002;
		}
		
		if(edAae002!=null && edAae002!=""){
			querySQLSim = querySQLSim + " and a.aae002<="+edAae002;
		}
    	
    	querySQLSim += " order  by h.aab001 ,e.eac001 ,e.eac001 ,t.aae015  )  where  XZH is not null or XDZ is not null or XYH is not null ";
	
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


