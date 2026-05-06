function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
    	alert("无此单位");
    }
}

    
    var fileNameSim = "单位划账明细查询";
	var sheetNameSim = "单位划账明细查询";
	var querySQLSim = "";
	
	var flag="0";
	function doQuery(){
	var aaz001 = document.getElementById("aaz001").value;
	var aab019 = document.getElementById("aab019").value;
	var aae002 = document.getElementById("aae002").value;
	var aae140 = document.getElementById("aae140").value;
	var sql1 = "";
	var sql2 = "";
	var sql = "Select e.aaz001,e.eab001,f.aae044,c.aae140,sum(c.aae020) aae020,"+
				" sum(c.aae022) aae022,sum(c.aae021) aae021,sum(c.aae023) aae023"+
				" From ac43 b, v_ic53_ac52 a, ab10 c, ab01 e, ae10 f"+ 
				" Where b.aaz223=a.aaz223 And b.eaz058=c.eaz058"+
				" And c.aaz001=e.aaz001 And e.aaz001=f.aaz001 And c.aae017='0' And a.eac074='1'";
	    if(aaz001!=null&&aaz001!=""){
	       sql1 = sql1+" and b.aaz001="+aaz001+" ";
	    }
	    
	    if(aae002!=null&&aae002!=""){
	       sql1 = sql1+" and b.aae002="+aae002+" ";
	    }
	   
	    if(aab019!=null&&aab019!=""){
	       sql1 = sql1+" and e.aab019='"+aab019+"' ";
	    }
	   
	    if(aae140!=null&&aae140!=""){
	       sql1 = sql1+" and b.aae140='"+aae140+"' ";
	    }
       sql2=" Group By e.aaz001,e.eab001,f.aae044,c.aae140";       
       sql=sql+sql1+sql2;
       //document.getElementById("s").value=sql;
       var params = {};
       params.querySQL = sql;
       params.sqlType = "SQL";
       odin.loadPageGridWithQueryParams('list', params);
       
       querySQLSim = "Select e.aaz001 单位ID,e.eab001 单位编码,f.aae044 单位名称,sbp_public.f_get_codeview('AAE140',c.aae140) 险种,sum(c.aae020) 单位部分到账金额,"+
				" sum(c.aae022) 个人部分到账金额,sum(c.aae021) 单位部分划账金额,sum(c.aae023) 个人部分划账金额"+
				" From ac43 b, v_ic53_ac52 a, ab10 c, ab01 e, ae10 f"+ 
				" Where b.aaz223=a.aaz223 And b.eaz058=c.eaz058"+
				" And c.aaz001=e.aaz001 And e.aaz001=f.aaz001 And c.aae017='0' And a.eac074='1' "
	    	+sql1+sql2;
	        
       flag="1";    
	}
	
	function succfun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
	}
	
	function failfun(response){
		odin.showErrorMessage(response);
	}
	
	function expExcelData(){
		expExcel("list");
	} 
	function query(){}
	function clear(){}
	function compute(){}
	function save(){}
	
	function expPersonInfo(){
	  if(flag=="0"){
	    alert("请先查询，再导出！");
	    return false;
	  }
	  odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	}


