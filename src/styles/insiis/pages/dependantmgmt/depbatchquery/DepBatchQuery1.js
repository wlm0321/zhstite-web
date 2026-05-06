    var fileNameSim = "单位批量查询";
	var sheetNameSim = "单位批量查询";
	var querySQLSim = "";
	
	var flag="0";
	function doQuery(){
	    
	var eab001 = document.getElementById("eab001").value;
	var aae044 = document.getElementById("aae044").value;
	var aab030 = document.getElementById("aab030").value;
	var aab019 = document.getElementById("aab019").value;
	var aab020 = document.getElementById("aab020").value;
	var eab009 = document.getElementById("eab009").value;
	var aae140 = document.getElementById("aae140").value;
	var hdrs = document.getElementById("hdrs").value;
	var sjrs = document.getElementById("sjrs").value;
	    var sql1="";
	    var sql2="";
	    var sql = "select a.eab001,b.aae044,b.aae006,a.aab030,"
	    +"sbp_public.f_Get_Codeview('AAB019',a.aab019) aab019,"
	    +"sbp_public.f_Get_Codeview('AAB020',a.aab020) aab020,"
	    +"sbp_public.f_Get_Codeview('AAB021',a.aab021) aab021,"
	    +"sbp_public.f_Get_Codeview('EAB009',d.aaz313) eab009,"
	    +"sbp_public.f_Get_Codeview('AAB022',a.aab022) aab022,"
	    +"sbp_public.f_Get_Codeview('AAB023',a.aab023) aab023,"
	    +"b.aae004,b.aae005,"
	    +"sbp_public.f_Get_Codeview('AAE140',c.aae140) aae140,"
	    +"f_hdrs(a.aaz001,c.aae140) hdrs,"
	    +"f_sjrs(a.aaz001,c.aae140) sjrs "
	    +"from ab01 a,ae10 b,ab03 d, ab02 c "
	    +"where a.aaz001=b.aaz001 and a.aaz001=d.aaz001(+) and a.aaz001=c.aaz001 "
	    +"and a.eab001 not like '00725%' and  a.eab001 not like '20725%' "
	    +"and not exists(select 1 from ab60 t where t.eab012=a.aaz001 or t.eab013=a.aaz001) "
	    +"and c.aab051='1' and c.aab033<>'0' ";
	    
	    if(eab001!=null&&eab001!=""){
	       sql1 = sql1+"and a.eab001='"+eab001+"' ";
	    }
	    
	    if(aae044!=null&&aae044!=""){
	       sql1 = sql1+"and b.aae044 like '%"+aae044+"%' ";
	    }
	    if(aab030!=null&&aab030!=""){
	       sql1 = sql1+"and a.aab030='"+aab030+"' ";
	    }
	   
	    if(aab019!=null&&aab019!=""){
	       sql1 = sql1+"and a.aab019='"+aab019+"' ";
	    }else{
	       sql1 = sql1+"and a.aab019 in('10','60') "
	    }
	    if(aab020!=null&&aab020!=""){
	       sql1 = sql1+"and a.aab020='"+aab020+"' ";
	    }
	     if(eab009!=null&&eab009!=""){
	       sql1 = sql1+"and d.aaz313='"+eab009+"' ";
	    }
	     if(aae140!=null&&aae140!=""){
	       sql1 = sql1+"and c.aae140='"+aae140+"' ";
	    }
	     if(sjrs!=null&&sjrs!=""){
	       sql1 = sql1+"and f_sjrs(a.aaz001,c.aae140)"+sjrs+" ";
	    }
	    
	     if(hdrs!=null&&hdrs!=""){
	       sql1 = sql1+"and f_hdrs(a.aaz001,c.aae140)"+hdrs+" ";
	    }
	 
	   sql2="group by a.aaz001,a.eab001,c.aae140,b.aae044,b.aae006,a.aab030,a.aab019,a.aab020,a.aab021,"
              +"d.aaz313,a.aab022,a.aab023,b.aae004,b.aae005 order by a.eab001";
	   sql=sql+sql1+sql2;
	              
              
       
       var params = {};
       params.querySQL = sql;
       params.sqlType = "SQL";
       odin.loadPageGridWithQueryParams('list', params);
       
       querySQLSim = "select a.eab001 单位编码,b.aae044 单位名称,b.aae006 单位地址,a.aab030 单位税号,"
	    +"sbp_public.f_Get_Codeview('AAB019',a.aab019) 单位类型,"
	    +"sbp_public.f_Get_Codeview('AAB020',a.aab020) 经济类型,"
	    +"sbp_public.f_Get_Codeview('AAB021',a.aab021) 隶属关系,"
	    +"sbp_public.f_Get_Codeview('EAB009',d.aaz313) 所属乡镇,"
	    +"sbp_public.f_Get_Codeview('AAB022',a.aab022) 所属行业,"
	    +"sbp_public.f_Get_Codeview('AAB023',a.aab023) 主管部门,"
	    +"b.aae004 联系人,b.aae005 联系电话,"
	    +"sbp_public.f_Get_Codeview('AAE140',c.aae140) 险种类型,"
	    +"f_hdrs(a.aaz001,c.aae140) 核定人数,"
	    +"f_sjrs(a.aaz001,c.aae140) 实际人数 "
	   
	    +"from ab01 a,ae10 b,ab03 d, ab02 c "
	    +"where a.aaz001=b.aaz001 and a.aaz001=d.aaz001(+) and a.aaz001=c.aaz001 "
	    +"and a.eab001 not like '00725%' and  a.eab001 not like '20725%' "
	    +"and not exists(select 1 from ab60 t where t.eab012=a.aaz001 or t.eab013=a.aaz001) "
	    +"and c.aab051='1' and c.aab033<>'0' "
	    +sql1+sql2;     
       
       flag="1"; 
       
       sql="select count(distinct eab001) sydws,nvl(sum(hdrs),0) hdrs,nvl(sum(sjrs),0) sjrs from (" +sql+")";
       //合计
      
       depBatchQuery1(sql,depBatchQuery1succ,null);
	}
	
	function depBatchQuery1succ(response){
		//alert(" ");
		//alert(response.data.sydws);
		document.getElementById("dwzs").value=response.data.sydws;
		document.getElementById("s_hdrs").value=response.data.hdrs;
		document.getElementById("s_sjrs").value=response.data.sjrs;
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
	    odin.alert("请先查询，再导出！");
	    return false;
	  }
	  odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	}


