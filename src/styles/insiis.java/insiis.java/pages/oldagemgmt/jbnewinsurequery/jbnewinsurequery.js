	 var  fileNameSim = "居保参保人员";
	 var  sheetNameSim ="居保参保";
 	 var querySQLSim = "";
	///////////检验开始年月////////////
	function checkAae041()
	{
		var aae041=document.all.aae041.value;
		if(aae041!=""&&aae041!=null){
			 if(aae041.length<8){
	          alert("开始年月格式不对，手动输时正确的格式为『20110801』！");
	          document.all.aae041.value="";
			  document.all.aae041.focus();
	          return false;
			 }
			 if(aae041.indexOf("-")>-1){
	           aae041=aae041.substr(0,4)+""+aae041.substr(5,4);
			 }
			 else
			   aae041=aae041.substr(0,4)+""+aae041.substr(4,4);
	     document.all.aae041.value = aae041;
		}
		checkAae042();
	}
	///////////检验结束年月////////////
	function checkAae042()
	{
		var aae041=document.all.aae041.value;
		if(aae041==""||aae041==null){
			alert("先输入开始年月");
			document.all.aae041.focus();
			return false;
		}
		var aae042=document.all.aae042.value;
		if(aae042!=""&&aae042!=null){
			if(aae042.length<8){
	            alert("开始年月格式不对，手动输时正确的格式为『20110801』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if(aae042.indexOf("-")>-1){
	           aae042=aae042.substr(0,4)+""+aae042.substr(5,4);
			 }
			else
			   aae042=aae042.substr(0,4)+""+aae042.substr(4,4);
			if((aae041-aae042>0)==true)
			{
				alert("结束年月不能小于开始年月");
	            document.all.aae042.value="";
				document.all.aae042.focus();
				return false;
			}
	     document.all.aae042.value=aae042;
		}
	}
		///////////检验业务期////////////
	function checkAae002()
	{
		var aae002=document.all.aae002.value;
		if(aae002!=""&&aae002!=null){
			 if(aae002.length<6){
	          alert("开始年月格式不对，手动输时正确的格式为『201108』！");
	          document.all.aae002.value="";
			  document.all.aae002.focus();
	          return false;
			 }
			 if(aae002.indexOf("-")>-1){
	           aae002=aae002.substr(0,4)+""+aae002.substr(5,2);
			 }
			 else
			   aae002=aae002.substr(0,4)+""+aae002.substr(4,2);
	     document.all.aae002.value = aae002;
		}
		checkAae042();
	}
	
	
	function query(){
		
		var	QueryDTO ={};
		 	QueryDTO.ywlx = document.all.ywlx.value;
		 	if(document.all.ywlx_combo.value=="请您选择..."){
	     	odin.alert('请选择业务类型');
	        return false;
	     }
	    if(document.all.ywlx.value==1){                                                                                  
 		var	sql = ("select d.aac003 姓名,d.aae135 身份证,	d.aac006 出身年月,sbp_public.f_Get_Codeview('AAB004',f.aab004)  所属镇区,sbp_public.f_Get_Codeview('AAC013',c.aac013) 户口性质,sbp_public.f_Get_Codeview('AAZ289',c.aaz289)	缴费档次,sbp_public.f_Get_Codeview('EAC068',d.eac068) 居保类型,sbp_public.f_Get_Codeview('EAB009',d.eab009) 街道,sbp_public.f_Get_Codeview('EAB030',d.eab030) 社区,ss.operatorname  经办人"+
 		" from Ac56 a, Operationaudit o, Sbds_Userlog s, Ac22 c, Ac01 d,Ab01 e,Ae10 f,Sysuser ss where s.functionid  =  "+    
 		"'6fa274bfb85e7ce540b9b6eaa408526e' and eae024 = '0' and a.aaz308 = c.aaz308 and s.aae011 = ss.username"+                 
 		" and o.opseno = s.opseno and c.aac001 = d.aac001 and o.seno = a.aaz002  and c.aaz001 = e.aaz001 and e.aaz001= f.aaz001");
 		if(document.all.aae041.value!=null&&document.all.aae041.value!=""){                                                         
 			if(document.all.aae042.value!=null&&document.all.aae042.value!=""){                                                       
 				sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '" +document.all.aae041.value+"' AND '" +document.all.aae042.value+"'" ;
 			}else{                                                                                                                  
 				sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '"+document.all.aae041.value+ "' AND '99999999'";             
 			}                                                                                                                       
 			}else{                                                                                                                  
 				if(document.all.aae042.value!=null&&document.all.aae041.value!=""){                                                     
 				sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '" +document.all.aae042.value+"'" ;            
 					}else{                                                                                                              
 						sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '99999999'";		                  
 					}                                                                                                                   
 				}                                                                                                                     
 		if(document.all.aab301.value!=null&&document.all.aab301.value!=""){                                                         
 			sql =sql +" AND f.aab301 ='"+ document.all.aab301.value +"'";                                                                     
 		}                                                                                                                         
 		if(document.all.aab004.value!=null&&document.all.aab004.value!=""){                                                         
 			sql = sql +" AND f.aab004 like'%" + document.all.aab004.value+"%'";                                                               
 		}                                                                                                                         
 		if(document.all.aac013.value!=null&&document.all.aac013.value!=""){                                                         
 			sql = sql +" AND c.aac013 = "+ document.all.aac013.value;                                                                         
 		}                                                                                                                         
 		if(document.all.operatorname.value!=null&&document.all.operatorname.value!=""){                                             
 			sql = sql + " AND ss.operatorname = '"+document.all.operatorname.value+"'"; 			                                                
 		}                                                                                                                         
 		if(document.all.aaz289.value!=null&&document.all.aaz289.value!=""){                                                         
 			sql = sql + " AND c.aaz289 = "+document.all.aaz289.value;                                                                         
 		}                                                                                                                         
 		if(document.all.aae002.value!=null&&document.all.aae002.value!=""){                                                         
 			sql = sql + "AND a.aae002 = " +document.all.aae002.value;                                                                         
 		} 
 		  querySQLSim = sql;        
 		} else{
 			var	sql = ("select d.aac003 姓名,d.aae135 身份证,	d.aac006 出身年月,sbp_public.f_Get_Codeview('AAB004',f.aab004)  所属镇区,sbp_public.f_Get_Codeview('AAC013',c.aac013) 户口性质,sbp_public.f_Get_Codeview('AAZ289',c.aaz289)	缴费档次,sbp_public.f_Get_Codeview('EAC068',d.eac068) 居保类型,sbp_public.f_Get_Codeview('EAB009',d.eab009) 街道,sbp_public.f_Get_Codeview('EAB030',d.eab030) 社区,ss.operatorname  经办人"+
 		" from Ac56 a, Operationaudit o, Sbds_Userlog s, Ac20 c, Ac01 d,Ab01 e,Ae10 f,Sysuser ss where s.functionid  =  "+
 	 		"'6fa274bfb85e7ce540b9b6eaa408526e' and eae024 = '0' and a.aaz308 = c.aaz308 and s.aae011 = ss.username"+
 	 		" and o.opseno = s.opseno and c.aac001 = d.aac001 and o.seno = a.aaz002  and c.aaz001 = e.aaz001 and e.aaz001= f.aaz001");
 		if(document.all.aae041.value!=null&&document.all.aae041.value!=""){                                                         
 			if(document.all.aae042.value!=null&&document.all.aae042.value!=""){                                                       
 				sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '" +document.all.aae041.value+"' AND '" +document.all.aae042.value+"'" ;
 			}else{                                                                                                                  
 				sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '"+document.all.aae041.value+ "' AND '99999999'";             
 			}                                                                                                                       
 			}else{                                                                                                                  
 				if(document.all.aae042.value!=null&&document.all.aae041.value!=""){                                                     
 				sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '" +document.all.aae042.value+"'" ;            
 					}else{                                                                                                              
 						sql = sql +" and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '99999999'";		                  
 					}                                                                                                                   
 				} 
 				
 				if(document.all.aab301.value!=null&&document.all.aab301.value!=""){                                                         
		 			sql =sql +" AND f.aab301 ='"+ document.all.aab301.value +"'";                                                                     
		 		}                                                                                                                         
		 		if(document.all.aab004.value!=null&&document.all.aab004.value!=""){                                                         
		 			sql = sql +" AND f.aab004 like'%" + document.all.aab004.value+"%'";                                                               
		 		}                                                                                                                         
		 		if(document.all.aac013.value!=null&&document.all.aac013.value!=""){                                                         
		 			sql = sql +" AND c.aac013 = "+ document.all.aac013.value;                                                                         
		 		}
 	 			if(document.all.operatorname.value!=null&&document.all.operatorname.value!=""){                                             
		 			sql = sql + " AND ss.operatorname = '"+document.all.operatorname.value+"'"; 			                                                
		 		}                                                                                                                         
		 		if(document.all.aaz289.value!=null&&document.all.aaz289.value!=""){                                                         
		 			sql = sql + " AND c.aaz289 = "+document.all.aaz289.value;                                                                         
		 		} 
		 	 	if(document.all.aae002.value!=null&&document.all.aae002.value!=""){                                                         
		 			sql = sql + "AND a.aae002 = " +document.all.aae002.value;                                                                         
		 		} 
		 		  querySQLSim = sql;      
	
 			}                                                                                                             
	     
 
	     QueryDTO.ywlx = document.all.ywlx.value;
	     QueryDTO.aae041 = document.all.aae041.value;
	     QueryDTO.aae042 = document.all.aae042.value;
	     QueryDTO.aab301 = document.all.aab301.value;
	     QueryDTO.aab004 = document.all.aab004.value;
	     QueryDTO.aaz289 = document.all.aaz289.value;
	     QueryDTO.aac013 = document.all.aac013.value;
		 QueryDTO.eac068 = document.all.eac068.value;
		 QueryDTO.aae002 = document.all.aae002.value;
		 QueryDTO.operatorname =document.all.operatorname.value;
		 getpeople(QueryDTO,querysuc,null);
		
	}
	function querysuc(response){

		var collectStore=Ext.getCmp("grid1").store;
  		var collectData=new Array();
  		var j=0;
  		for(var i=0;i<response.data.length;i++){
  			collectData[j]=new Ext.data.Record({});
              collectData[j].data.aac001=response.data[i].aac001;				
            collectData[j].data.aac003=response.data[i].aac003;
            collectData[j].data.aae135=response.data[i].aae135;	
            collectData[j].data.aac006=response.data[i].aac006;	
            collectData[j].data.aab004=response.data[i].aab004;	
            collectData[j].data.aac013=response.data[i].aac013;	
            collectData[j].data.aaz289=response.data[i].aaz289;	
            collectData[j].data.eac068=response.data[i].eac068;	
            collectData[j].data.eab009=response.data[i].eab009;	
            collectData[j].data.eab030=response.data[i].eab030;	
			collectData[j].data.opseno=response.data[i].opseno;
            collectData[j].data.operatorname=response.data[i].operatorname;
       		j++
  		} 
  		
  		collectStore.removeAll();
  		collectStore.add(collectData);  
  			
	}
		

		function getOpsenoInfo(grid, rowIndex, colIndex, event){
			
		var opseno = grid.store.getAt(rowIndex).get('opseno');
		doOpenMoreInfoTab(opseno);
	}
    ///////////////////界面还原///////////////////////////
	function doOpenMoreInfoTab(opseno){
		if(document.all.ywlx.value=="1"){
		var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="businessOldPage";
		var atitle="业务原始界面";
		var tab=tabs.getItem(aid);        
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);  
		}
		else{
			return false;
		}
	}
	
	
	
	function expPersonInfo(){

			  odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	

	
   			
	}

