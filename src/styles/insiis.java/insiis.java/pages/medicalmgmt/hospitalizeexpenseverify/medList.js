//ODA Generated JavaScript Stub for OutpacientVerifyVS.java.queryFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFundStub.js"></script>

function medListquery(query){
	var sql = "select b.ake002,a.eke057,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226," +
 			" a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.akc228) kbje," +
 			" a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , " +
 			" (case when a.aka065=2 then null else a.aka069 end) zfbl," +
 			" (case when a.aka065=2 then a.akc228 else null end) zlje," +
 			" (case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje  ," +
 			" a.ake007,b.aka043,b.aka061,a.aka074,b.aka041,b.eke001,a.aka070,a.eke056,a.eke062,a.eke093, " +
 			" to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  " +
 			" from Kci4 a ,Ka02 b " +
 			" where a.ake001=b.ake001 and  a.ake003 = '1' and a.aaz217 =  "+query.aaz217;

	if(query.aka063!='null'){
  	  sql=sql+"  and a.aka063='"+query.aka063+"'"; 
 	}
 	var params = {};
	    params.querySQL = sql;
	    params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid2', params);
 }
 
  function beforeTabChange(tabPanel,newTab,currentTab){
 	  var aaz217=document.all.aaz217.value;
 	  var aka063=document.all.aka063.value;
 
        if(newTab.getId()=="tab1"){//药品明细
	        var sql = "select b.ake002, a.eke057 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje ,a.ake007,a.aka070,a.aka074  ,a.eke056,a.eke062,a.eke093 ,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112 " +
	        		" from Kci4 a ,Ka02 b where a.ake001=b.ake001 and  a.ake003 = '1' and a.aaz217 =  "+aaz217 ;
          
          	if(aka063!='null'){	 
 	 			 
 	 		sql=sql	+" and a.aka063='"+aka063+"'";
 	 	 
 	 		}
 	 //		 document.all.ttt.value=sql;
            var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
    		}	
        if(newTab.getId()=="tab2"){//诊疗明细
	        var sql = "select b.ake002, a.eke057 ,a.ake001,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje  ,a.ake007,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  from Kci4 a ,ka03 b where a.ake001=b.ake001 and  a.ake003 = '2' " +
	        		" and a.aaz217 =  "+aaz217 ;  
	  
	   	if(aka063!='null'){	 
 	 			 
 	 		sql=sql	+" and a.aka063='"+aka063+"'";
 	 	 
 	 		}
 // document.all.ttt.value=sql;
 	        var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid3', params);
	}    
}

