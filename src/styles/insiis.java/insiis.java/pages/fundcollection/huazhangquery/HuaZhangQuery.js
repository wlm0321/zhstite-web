function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
    	alert("无此单位");
    }
}
function doSelect(record){
	document.all.aac001.value =  record.aac001;
}

function doReset(){
	document.all.aac001.value =  '';
}
    
    var fileNameSim = "划账明细查询";
	var sheetNameSim = "划账明细查询";
	var querySQLSim = "";
	
	var flag="0";
	function doQuery(){
	var aaz001 = document.getElementById("aaz001").value;
	var aac001 = document.getElementById("aac001").value;
	var aab019 = document.getElementById("aab019").value;
	var aae002 = document.getElementById("aae002").value;
	var aae140 = document.getElementById("aae140").value;
	var sql1 = "";
	var sql = "Select e.eab001,f.aae044,d.eac001,d.aae135,d.aac003,d.aac007," +
	    			"sbp_public.f_Jfnx(a.aaz159) gl,b.aae140,c.aae020+c.aae022 dwdzje," + 
	    			"b.aae020+b.aae022 aae058,decode(b.aae180,0,'0',substr((b.aae021+b.aae023)/b.aae180*100,1,3)||'%') hzbl," + 
	    			"b.aae021+b.aae023 hzje,a.aae228,b.aae079 " + 
	    			"From ac43 b, v_ic53_ac52 a, ab10 c, ac01 d, ab01 e, ae10 f" + 
	    			" Where b.aaz223=a.aaz223 And b.eaz058=c.eaz058 And a.aac001=d.aac001" + 
	    			" And c.aaz001=e.aaz001 And e.aaz001=f.aaz001 And c.aae017='0' And a.eac074='1'";
	    if(aaz001!=null&&aaz001!=""){
	       sql1 = sql1+"and b.aaz001="+aaz001+" ";
	    }
	    
	    if(aac001!=null&&aac001!=""){
	       sql1 = sql1+"and d.aac001="+aac001+" ";
	    }
	    if(aae002!=null&&aae002!=""){
	       sql1 = sql1+"and b.aae002="+aae002+" ";
	    }
	   
	    if(aab019!=null&&aab019!=""){
	       sql1 = sql1+"and e.aab019='"+aab019+"' ";
	    }
	   
	    if(aae140!=null&&aae140!=""){
	       sql1 = sql1+"and b.aae140='"+aae140+"' ";
	    }
              
       sql=sql+sql1;
       //document.getElementById("s").value=sql;
       var params = {};
       params.querySQL = sql;
       params.sqlType = "SQL";
       odin.loadPageGridWithQueryParams('list', params);
       
       querySQLSim = "Select e.eab001 单位编码,f.aae044 单位名称,d.eac001 手册号,"+
       "d.aae135 身份证,d.aac003 姓名,d.aac007 参加工作时间,sbp_public.f_Jfnx(a.aaz159) 工龄,"+
       "sbp_public.f_get_codeview('AAE140',b.aae140) 险种,c.aae020+c.aae022 单位到账金额,"+
       "b.aae020+b.aae022 个人到账金额,decode(b.aae180,0,'0',substr((b.aae021+b.aae023)/b.aae180*100,1,3)||'%') 划账比例,b.aae021+b.aae023 划账金额"+
       ",a.aae228 划账时间,b.aae079 到账时间 From ac43 b, v_ic53_ac52 a, ab10 c, ac01 d, ab01 e, ae10 f"+
	    " Where b.aaz223=a.aaz223 And b.eaz058=c.eaz058 And a.aac001=d.aac001 And c.aaz001=e.aaz001"+
	    " And e.aaz001=f.aaz001 And c.aae017='0' And a.eac074='1'"
	    +sql1;
	        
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
	
	function expPersonInfo1(){
	  if(flag=="0"){
	    alert("请先查询，再导出！");
	    return false;
	  }
	  odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	}


