//ODA Generated JavaScript Stub for OutpacientVerifyVS.java.queryFund
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFundStub.js"></script>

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
var flagAKE003='1';
function query(){
	var aaz216=document.all.aaz216.value;
	var aae283=document.all.aae283.value; 
 	var fymxpx = document.all.fymxpx.value;
	if(flagAKE003=='1'){//药品明细
		flagAKE003=='1';
		var sql = "select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226," +
           		" a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje," +
           		" a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , " +
           		" (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje," +
           		" (case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje , b.ake002 ,a.ake007 ," +
           		" b.aka043,b.aka061,a.aka074,b.aka041,b.eke001,a.aka070,a.eke062 ,a.eke056,a.eke093," +
           		" to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112 " +
        		" from Kc22 a  ,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1'" +
        		" and a.aaz216 ="+aaz216+" and a.aae283='"+aae283+ "'" ;
		var sqlt='';	
	 	if(document.all.ake001.value){
			sqlt=sqlt+" and a.ake001 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
		}
		if(document.all.ake005.value){
			sqlt=sqlt+" and a.ake005= "+document.all.ake005.value;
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
		sql = sql + sqlt+" union all \n" +
			" select a.eke057,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213,( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ,(case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007)       ake002   ,a.ake007,a.aka070  ,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112   from  Kc22\n" + 
			" a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
			"and a.aaz216 ="+aaz216+" and a.aae283='"+aae283+ "'";
		if(document.all.ake001.value){
			sql=sql+" and b.eka007 like '%"+document.all.ake001.value+"%' ";
		}
		if(document.all.ake002.value){
			sql=sql+" and b.aka110 like '%"+document.all.ake002.value+"%' ";
		}
 	 	if(fymxpx){
 	 		sql = sql +" order by " + fymxpx;
 	 	}  	 
		var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
		}	
        if(flagAKE003=='2'){//诊疗明细
        flagAKE003=='2';
	 	   var sql = "select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  from Kc22 a,ka03 b  where a.ake001=b.ake001 and  a.ake003 = '2' " +
	        		        		"and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ "'";
        		var sqlt='';	
			 	if(document.all.ake001.value){
					sqlt=sqlt+" and a.ake001 like '%"+document.all.ake001.value+"%' ";
				}
					if(document.all.ake002.value){
					sqlt=sqlt+" and b.ake002 like '%"+document.all.ake002.value+"%' ";
				}
					if(document.all.ake005.value){
					sqlt=sqlt+" and a.ake005= "+document.all.ake005.value;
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
	        		        	sql = sql +sqlt +" union all \n" +
"          select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.eka007 ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  from  Kc22\n" + 
"                  a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '2' " +
"and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ "'";
//			if(document.all.aka063.value!='null'){	 
// 	 		sql=sql	+" and a.aka063='"+document.all.aka063.value+"'";
// 	 		}
 	 		if(document.all.ake001.value){
				sql=sql+" and b.eka007 like '%"+document.all.ake001.value+"%' ";
			}
			if(document.all.ake002.value){
				sql=sql+" and b.aka110 like '%"+document.all.ake002.value+"%' ";
			}	
	
 	 	if(fymxpx){
 	 		sql = sql +" order by " + fymxpx;
 	 	}  

 	        var params = {};
	        params.querySQL = sql; 
	        params.sqlType = "SQL";
	       
	        odin.loadPageGridWithQueryParams('grid3', params);
	} 
}

 function medListquery(query){
 	
 	var aaz216=document.all.aaz216.value;
 	var aae283=document.all.aae283.value;
             var sql = "select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje , b.ake002 ,a.ake007 ,a.aka070,a.aka074,a.eke062 ,a.eke056,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  " +
	        		" from Kc22 a  ,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1'" +

  		" " +
        		" and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ " union all \n" +
"          select a.eke057  ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213 , ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ,(case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007)       ake002   ,a.ake007,a.aka070  ,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112   from  Kc22\n" + 
"                  a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
"and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ " order by ake001 ";
 //document.all.cc.value=sql;
 //
  	  var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
	
 }
 
  function beforeTabChange(tabPanel,newTab,currentTab){
 	  var aaz216=document.all.aaz216.value;
 	  var aae283=document.all.aae283.value;
 	//  alert(aaz216+aae283);
 
        if(newTab.getId()=="tab1"){//药品明细
        flagAKE003='1';
	           var sql = "select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje,(case when a.aka065=2 then a.akc268+a.eke109 else a.eke022 end) zfje , b.ake002 ,a.ake007 ,a.aka070,a.aka074,a.eke062 ,a.eke056,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112 " +
	        		" from Kc22 a  ,ka02 b where a.ake001=b.ake001 and  a.ake003 = '1'" +
  		"" +
        		" and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ " union all \n" +
"          select a.eke057  ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213 , ( a.aae019-a.eke022)  kbje,a.aaz107,a.aaz217,a.akb020 ,(case when a.aka065=2 then a.aka069 else null end) zlbl , (case when a.aka065=2 then null else a.aka069 end) zfbl,(case when a.aka065=2 then a.akc228 else null end) zlje ,(case when a.aka065=2 then a.akc268 +a.eke109  else a.eke022 end) zfje ,to_char(b.eka007)       ake002   ,a.ake007,a.aka070  ,a.aka074 ,a.eke062 ,a.eke056 ,a.eke093,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112   from  Kc22\n" + 
"                  a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '1' " +
"and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ " order by ake001";
;
        		 
            var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
    		}	
        if(newTab.getId()=="tab2"){//诊疗明细
        flagAKE003='2';
	 	   var sql = "select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  from Kc22 a,ka03 b  where a.ake001=b.ake001 and  a.ake003 = '2' " +
	        		        		"and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ " union all \n" +
"          select a.eke057 ,a.ake001,a.ake003,a.ake005,a.ake006,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aae283,a.aaz216,a.aaz213, ( a.aae019-a.eke022) kbje,a.aaz107,a.aaz217,a.akb020 , a.aka069 zfbl,a.eke022 zfje , b.eka007 ake002 ,a.ake007 ,a.eke062,to_char(a.eke112,'YYYY-MM-dd hh24:mi:ss') eke112  from  Kc22\n" + 
"                  a,ka05 b where a.ake001=b.eka007 and  a.ake003 = '2' " +
"and a.aaz216 ="+aaz216+" and a.aae283="+aae283+ " order by ake001";
 	        var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	       
	        odin.loadPageGridWithQueryParams('grid3', params);
	}    
}


function  rowDB(grid,rowIndex,e){	
	var ds=grid.store.data; 
	var obj ={};
  		obj.ake001=ds.itemAt(rowIndex).get('ake001');
 		obj.ake003=ds.itemAt(rowIndex).get('ake003');
	if(obj.ake003=='1'){
 		obj.biaoji="1";
		obj.xianshi="1";
		obj.MDParam = MDParam;
 		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");


}
if(obj.ake003=='2'){
 		obj.biaoji="1";
		obj.xianshi="1";
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");	

}
 }

