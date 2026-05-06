
var fileNameSim = "个人监控导出";
	var sheetNameSim ="个人监控导出";
    var querySQLSim = "";
     




function getInfo(record,index){
	 document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}

 function query(){
 	
 	var querySQL="";                                                                                                                                                                                    
	var querySQL1="";                                                                                                                                                                                   
	querySQL1=                                                                                                                                                                                          
"select a.aac003,a.eac001,a.aae135 ,b.*, round( b.ydgyje /decode(zje,0,1,zje),2)  ydjeb ,round(b.ydgy/decode(b.cs,0,1,b.cs),2) gycsb " ;                                                              
     querySQLSim=
"select\n" +
" a.eac001                       社保编码   ,\n" + 
" a.aac003                           姓名   ,\n" + 
" a.aae135                       身份证号   ,\n" + 
 
" b.zje                            总费用   ,\n" + 
" b.grzh                         个人帐户   ,\n" + 
" b.tcjj                         统筹基金   ,\n" + 
" b.ylbz                         医疗补助   ,\n" + 
" b.eyjj                         二乙基金   ,\n" + 
" b.lmjj                         劳模基金   ,\n" + 
" b.lxjj                         离休基金   ,\n" + 
" b.zfei                         自费现金   ,\n" + 
" b.zfu                          自负现金   ,\n" + 
" b.xj                           现金支付   ,\n" + 
" b.sbzf                         社保支付   ,\n" + 
" b.bczf                         补充支付   ,\n" + 
" b.cs                           就医次数   ,\n" + 
" b.ydgy                     药店购药次数   ,\n" + 
"round(b.ydgy/decode(b.cs,0,1,b.cs),2)                药店购药次数比例   ,\n" + 
" ydgyje                   药店购药金额   ,\n" + 
"round( b.ydgyje /decode(zje,0,1,zje),2)               药店购药金额比例 " ;                                                                                                                                                                                                 
                                                                                                                                                                                                      
 querySQL=" from ac01 a,\n" +                                                                                                                                                                         
"\n" +                                                                                                                                                                                                
"\n" +                                                                                                                                                                                                
"\n" +                                                                                                                                                                                                
"(select\n" +                                                                                                                                                                                         
" aac001,\n" +                                                                                                                                                                                        
"count(distinct(aaz216) )                   cs ,\n" +                                                                                                                                                 
" count(     decode(b.aka130,14,1,null)   ) ydgy,\n" +                                                                                                                                                
"sum(b.AKC264)                              zje,\n" +                                                                                                                                                 
"sum ( decode(b.aka130,14,b.AKC264,0))      ydgyje,\n" +                                                                                                                                              
"sum(b.AKE038)                              grzh,  \n" +                                                                                                                                              
"sum(b.AKE039)                              tcjj,\n" +                                                                                                                                                
"sum(b.AKE035+b.AKE026)                     ylbz ,\n" +                                                                                                                                               
"sum(b.AKE032)                              eyjj,\n" +                                                                                                                                                
"sum(b.EKE024)                              lmjj,\n" +                                                                                                                                                
"sum(b.AKE043)                              lxjj,\n" +                                                                                                                                                
"sum(b.EKB066)                              zfei,\n" +                                                                                                                                                
"sum(b.EKB065)                              zfu,\n" +                                                                                                                                                 
"sum(b.AKB067)                              xj,\n" +                                                                                                                                                  
"sum(b.ELC007-b.AKE029)                     sbzf,\n" +                                                                                                                                                
"sum(b.AKE029)                              bczf\n" +                                                                                                                                                 
" from kc25 b ,kb01 k\n" +                                                                                                                                                                            
" where \n" +                                                                                                                                                                                         
"b.aaz107=k.aaz107 \n" ;                                                                                                                                                                              
                                                                                                                                                                                                                                                                                                                                                                                                           
if(document.all.aac001.value){querySQL=querySQL+" and b.aac001="+ document.all.aac001.value ;}                                                                                                                                                                                                     
if(document.all.eae0201.value.replace(/(-)/g,"").length>0){
		//	alert(document.all.eae0201.value);
if(document.all.eae0201.value=='22'){
		 querySQL=querySQL+" and b.eae020 in('20','24') and b.akc021<>'31' ";
		}else if(document.all.eae0201.value=='33'){
	 	querySQL=querySQL+" and b.eae020 in('20','24')   ";
				}else if(document.all.eae0201.value!='31'){
	 			querySQL=querySQL+" and b.eae020='"+document.all.eae0201.value+"'";
						}else{querySQL=querySQL+" and b.akc021 =31";}
}if(document.all.aaa154.value){                                                                                                                                                                        
querySQL=querySQL+  "    and b.aaa154= '" +   document.all.aaa154.value + "' \n"  ;}                                                                                                              
if(document.all.akc021.value){                                                                                                                                                                        
querySQL=querySQL+  "    and b.akc021= '" +   document.all.akc021.value + "' \n"  ;}                                                                                                              
if(document.all.aka101.value){                                                                                                                                                                        
querySQL=querySQL+  "    and k.aka101= '" +   document.all.aka101.value + "' \n"  ; }                                                                                                             
if(document.all.akb023.value){                                                                                                                                                                        
querySQL=querySQL+  "    and k.akb023= '" +   document.all.akb023.value + "' \n"  ; }                                                                                                             
if(document.all.aae030bg.value){                                                                                                                                                                      
querySQL=querySQL+  "    and b.ake010>=" +   document.all.aae030bg.value.replace(/-/g,"") + " \n"  ; }                                                                                                             
if(document.all.aaz001.value){ 
querySQL=querySQL+  "    and b.aaz001=" +   document.all.aaz001.value  + " \n"  ; }                                                                                                             
      
    if(document.all.ywlx.value.replace(/(^\s*)|(\s*$)/g,"").length>0)
    {
	  var sql9="";
	var ywlx=document.all.ywlx.value;
    if(ywlx!=null&&ywlx!=""){ 
	        	 	if(ywlx=='1'){
	        	 		sql9=" '11','12','13','14' ,'16','17','18','19'  ";
	        	 	}
	        	    if(ywlx=='2'){
	        	    	sql9=" '21','22','23','24' ,'25'  ,'27','28','29'  ";
	        	    }
	        	    if(ywlx=='3'){
	        	    	sql9=" 15  ";//门诊规定病	
	        	    }
	        	    if(ywlx=='4'){
	        	    	sql9=" 26 "; //家庭病床
	        	    }
    							}    
	    querySQL=querySQL+" and b.aka130 in( " +sql9+") ";
	 }                                                                                                                                                                                                  
if(document.all.aae030ed.value){   querySQL=querySQL+  " and b.ake010 <= " +   document.all.aae030ed.value.replace(/-/g,"") + " \n"  ; }                                                                                                             
 querySQL=querySQL+ " group by \n" +                                                                                                                                                                                      
"  aac001 ) b where a.aac001=b.aac001\n" ;                                                                                                                                                            
if( document.all.cs    .value  ){   querySQL=querySQL+ " and b.cs    >=     " +    document.all.cs    .value        ;        }                                                                        
if( document.all.ydgy  .value  ){   querySQL=querySQL+ " and b.ydgy  >=     " +    document.all.ydgy  .value        ;        }                                                                        
if( document.all.zje   .value  ){   querySQL=querySQL+ " and b.zje   >=     " +    document.all.zje   .value        ;        }                                                                        
if( document.all.grzh  .value  ){   querySQL=querySQL+ " and b.grzh  >=     " +    document.all.grzh  .value        ;        }                                                                        
if( document.all.tcjj  .value  ){   querySQL=querySQL+ " and b.tcjj  >=     " +    document.all.tcjj  .value        ;        }                                                                        
if( document.all.ylbz  .value  ){   querySQL=querySQL+ " and b.ylbz  >=     " +    document.all.ylbz  .value        ;        }                                                                        
if( document.all.eyjj  .value  ){   querySQL=querySQL+ " and b.eyjj  >=     " +    document.all.eyjj  .value        ;        }                                                                        
if( document.all.lmjj  .value  ){   querySQL=querySQL+ " and b.lmjj  >=     " +    document.all.lmjj  .value        ;        }                                                                        
if( document.all.lxjj  .value  ){   querySQL=querySQL+ " and b.lxjj  >=     " +    document.all.lxjj  .value        ;        }                                                                        
if( document.all.zfei  .value  ){   querySQL=querySQL+ " and b.zfei  >=     " +    document.all.zfei  .value        ;        }                                                                        
if( document.all.zfu   .value  ){   querySQL=querySQL+ " and b.zfu   >=     " +    document.all.zfu   .value        ;        }                                                                        
if( document.all.xj    .value  ){   querySQL=querySQL+ " and b.xj    >=     " +    document.all.xj    .value        ;        }                                                                        
if( document.all.sbzf  .value  ){   querySQL=querySQL+ " and b.sbzf  >=     " +    document.all.sbzf  .value        ;        }                                                                        
if( document.all.bczf  .value  ){   querySQL=querySQL+ " and b.bczf  >=     " +    document.all.bczf  .value        ;        }                                                                        
if( document.all.gycsb .value  ){   querySQL=querySQL+ " and b.ydgy/ decode(b.cs,0,1,b.cs)  ="  +   document.all.gycsb .value       ;        }                                                        
if(  document.all.ydgyje.value ){   querySQL=querySQL+      " and b.ydgyje     > ="  +   document.all.ydgyje.value       ;   }                                                                        
if( document.all.ydjeb .value  ){   querySQL=querySQL+      " and b.ydgyje /decode(zje,0,1,zje) > = " +  document.all.ydjeb .value        ;   }                                                       
if(  document.all.eac001.value ){   querySQL=querySQL+      " and a.eac001      = '" +   document.all.eac001.value +"' "      ;   }                                                                   
//if(   document.all.aaz001.value){ 	querySQL=querySQL+ " and b.aaz001 = "+ document.all.aaz001.value ;}                                                                                                                                                                                                      
                                                                                                                                                                                                      
                                                                                                                                                                                                      
	                                                                                                                                                                                                    
      querySQLSim=querySQLSim+ querySQL +" order by eac001 ";                                                                                                                                                                            
 	  querySQL =querySQL1 + querySQL +" order by eac001 ";                                                                                                                                 
   	                                                                                                                                         
                                                                                                                                                 
// 	          document.all.tcjj  .value=    querySQL         ;                                                                               
 	odin.loadPageGridWithQueryParams("grihd1",{querySQL:querySQL,sqlType:"SQL"});                                                                                                                    
	                                                                                                                                                                                                    
	//                          
	  }


                                                                                                                                                                                                      
	  	function expMyExcelML(){                                                                                                                                                                       
                                                                                                                                                                                                      
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	                                                                                                        
		}	   
		
		function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getUnitsInsureInfo(rs){
	 document.all.aaz001.value = rs.data.aaz001;
	var aab001 = rs.data.aab001;
	var aab004 = rs.data.aab004;
}


