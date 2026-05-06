//ODA Generated JavaScript Stub for OutpacientVerifyVS.java.queryFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFundStub.js"></script>

var mingxibiao=" Kc22 ";

 function medListquery(query){
 
 	var sql = "select a.eke057 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje , b.ake002  ,a.ake007,a.aka070,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  , a.aka063,b.AAE013,b.AKA070 aka070b,b.EKE047,b.eke004,c.ake005 ake005s,c.ake006 ake006s  from " +mingxibiao+" a,ka02 b,ke12 c where c.ake001=a.ake001 and c.aka063=a.aka063 and c.ake005=a.ake005 and Substr( a.ake006,1+"+query.sxyjq+",length(a.ake006)-"+query.sxzjq+")<>Substr( c.ake006,1+"+query.bxyjq+",length(c.ake006)-"+query.bxzjq+")  and a.ake007>=c.aae030 and a.ake007<=nvl(c.aae031,99999999) and a.aaz107 = c.aaz107  and a.ake001=b.ake001 and  a.ake003 = '1' " +
 	 		"  and a.aaz216 = "+query.aaz216+"  and a.aae283 = '"+query.aae283+"' "; 	 
 	 	if(query.aka063!='null'){	 
 	 		sql=sql	+" and a.aka063='"+query.aka063+"'";
 	 		}
 	 
 	 	sql=sql+ " union all "+ 
"select a.eke057  ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213 , ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ,(case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007)       ake002   ,a.ake007,a.aka070  ,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063,null AAE013, null aka070b,null EKE047, null  eke004,null ake005s,null ake006s  from  " 

 	 	 +mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
 	 		"  and a.aaz216 = "+query.aaz216+"  and a.aae283 = '"+query.aae283+"' "; 	 
 	 	
 	 		
 	 		if(query.aka063!='null'){	 
 	 		sql=sql	+" and a.aka063='"+query.aka063+"'";
 	 		}
 //alert(sql);
 	//document.all.ake001.value=sql;
 	  var params = {};
	        params.querySQL = sql+" order by    aka063, eke112  ";
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
	
 }
 
  function beforeTabChange(tabPanel,newTab,currentTab){
 	  var aaz216=document.all.aaz216.value;
 	  var aka063=document.all.aka063.value;
 	  var aae283=document.all.aae283.value; 
 
        if(newTab.getId()=="tab1"){//药品明细
	        var sql = "select a.eke057 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje , b.ake002  ,a.ake007,a.aka070,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  , a.aka063,b.AAE013,b.AKA070 aka070b,b.EKE047,b.eke004,c.ake005 ake005s,c.ake006 ake006s  " +
	        		" from  "+mingxibiao+" a  ,ka02 b,ke12 c where c.ake001=a.ake001 and c.aka063=a.aka063 and c.ake005=a.ake005 and Substr( a.ake006,1+"+document.all.sxyjq.value+",length(a.ake006)-"+document.all.sxzjq.value+")<>Substr( c.ake006,1+"+document.all.bxyjq.value+",length(c.ake006)-"+document.all.bxzjq.value+") and a.ake007>=c.aae030 and a.ake007<=nvl(c.aae031,99999999) and a.aaz107 = c.aaz107  and a.ake001=b.ake001 and  a.ake003 = '1'" +
	        			"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+ aae283+"'"; 	 
 	 		if(aka063!='null'){	 
 	 			 
 	 		sql=sql	+" and a.aka063='"+aka063+"'";
 	 	 
 	 		}
 	 	var sqlt="";	
 	if(document.all.ake001.value){
		sqlt=sqlt+" and a.ake001="+document.all.ake001.value;
	}
		if(document.all.ake002.value){
		sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
	}
		if(document.all.ake005.value){
		sqlt=sqlt+" and a.ake005="+document.all.ake005.value;
	}
		if(document.all.ake006.value){
		sqlt=sqlt+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
	}
		if(document.all.ake007bg.value){
		sqlt=sqlt+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
	}
		if(document.all.ake007ed.value){
		sqlt=sqlt+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
	}
	
	
	 	 	sql=sql+sqlt+ " union all "+ 
"select a.eke057  ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213 , ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ,(case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007)       ake002   ,a.ake007,a.aka070  ,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063,null AAE013, null aka070b,null EKE047, null  eke004,null ake005s,null ake006s  from   " 

 	 	 +mingxibiao+" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
 	 		"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+ aae283+"' "; 	 
 	 	
 	 		
 	 		if(aka063!='null'){	 
 	 		sql=sql	+" and a.aka063='"+aka063+"'";
 	 		}
	sql=sql+sqlt;
	
	
 	 	//  	document.all.ake001.value=sql;
 	 		
 	 		// alert(sql);
            var params = {};
	        params.querySQL = sql+" order by   aka063, eke112 ";
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
    		}	
        if(newTab.getId()=="tab2"){//诊疗明细
	        var sql = "select a.eke057 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112 , a.aka063,c.ake005 ake005s,c.ake006 ake006s from  "+mingxibiao+" a,ka03 b,ke12 c  where c.ake001=a.ake001 and c.aka063=a.aka063 and c.ake005=a.ake005 and Substr( a.ake006,1+"+document.all.sxyjq.value+",length(a.ake006)-"+document.all.sxzjq.value+")<>Substr( c.ake006,1+"+document.all.bxyjq.value+",length(c.ake006)-"+document.all.bxzjq.value+") and a.ake007>=c.aae030 and a.ake007<=nvl(c.aae031,99999999) and a.aaz107 = c.aaz107  and a.ake001=b.ake001 and  a.ake003 = '2' " +
	        			"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 	 
 	 	 
 	 		if(aka063!='null'){	 
 	 		 	 
 	 		sql=sql	+"  and a.aka063='"+aka063+"'";
 	 		 
 	 		}
 	 		 var sqlt='';	
 	 if(document.all.ake001.value){
		sqlt=sqlt+" and a.ake001="+document.all.ake001.value;
	}
	if(document.all.ake002.value){
		sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
	}
		if(document.all.ake005.value){
		sqlt=sqlt+" and a.ake005="+document.all.ake005.value;
	}
		if(document.all.ake006.value){
		sqlt=sqlt+" and a.ake006 like '%"+document.all.ake006.value+"%' ";
	}
		if(document.all.ake007bg.value){
		sqlt=sqlt+" and a.ake007>="+document.all.ake007bg.value.toString().replace(/(-)/g,"");
	}
		if(document.all.ake007ed.value){
		sqlt=sqlt+" and a.ake007<="+document.all.ake007ed.value.toString().replace(/(-)/g,"");
	}
 	 		
 	 	//	document.all.dddd.value=sql;
 	 	 	sql=sql+sqlt+ " union all "+ 
 	 	 	 "select a.eke057 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.eka007 ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112, a.aka063,null ake005s,null ake006s  from  "+mingxibiao+" a,ka05 b  where a.ake001=b.eka007 and  a.ake003 = '2' " +
	        			"  and a.aaz216 = "+aaz216+"  and a.aae283 = '"+aae283+"'"; 	 
 	 	 
 	 		if(aka063!='null'){	 
 	 		 	 
 	 		sql=sql	+"  and a.aka063='"+aka063+"'";
 	 		 
 	 		}
 	 	 	sql=sql+sqlt;
 	 	 	//var sql11=sql;
 	 	
 	 	
 	 	
 	 //document.all.ake001.value=sql11;
 	        var params = {};
	        params.querySQL = sql+" order by   aka063, eke112 ";
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid3', params);
	}    
}


 
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	 
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}



