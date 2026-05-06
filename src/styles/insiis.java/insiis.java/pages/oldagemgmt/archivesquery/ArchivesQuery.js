/**
检索个人基本信息
*/

	var flag1 = true;
	var flag2 = true;
	var flag3 = true;
	var flag4 = true;
	var flag5 = true;
	var flag7 = true;
	var oldLst;
	var aac001_old ;
	
function retriveInfo(response){
	var aac001=response.aac001;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
		flag4 = true;
		flag5 = true;
		flag7 = true;
	}	  
	aac001_old=aac001; 	   
	document.all.aac001.value=aac001;
	if(aac001!=""){ 
		retrieveArchives(aac001,MDParam.param1,retrieveArchivesSucc,doFail);
	}
} 	
/*
检索成功
*/
function retrieveArchivesSucc(response){
	if(response.data){
		//hisPayInfoLst=response.data.hisPayInfoLst;		
   		document.all.aab001.value=response.data.aab001;   		 		
   		aab001Change();
		odin.setSelectValue("eae003",response.data.eae003);
		odin.setSelectValue("aic161",response.data.aic161);
		document.all.eae007.value=response.data.eae007;
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}
		
		document.all.eic022y.value = parseInt(parseInt(response.data.eic022)/12);
		document.all.eic022m.value = parseInt(response.data.eic022)%12;
		
		document.all.aae200y.value = parseInt(parseInt(response.data.aae200)/12);
		document.all.aae200m.value = parseInt(response.data.aae200)%12;
		
		document.all.aae201y.value = parseInt(parseInt(response.data.aae201)/12);
		document.all.aae201m.value = parseInt(response.data.aae201)%12;
		
		odin.setSelectValue("eic071",response.data.eic071);
		odin.setSelectValue("eic037",response.data.eic037);//是否事改企人员
		document.all.eic016y.value = parseInt(parseInt(response.data.eic016)/12);
		document.all.eic016m.value = parseInt(response.data.eic016)%12;
		
		document.all.eic017.value=response.data.eic017; 
		
		odin.setSelectValue("aac019",response.data.aac019);//特殊工种类型
		
		document.all.eac065y.value = parseInt(parseInt(response.data.eac065)/12);
		document.all.eac065m.value = parseInt(response.data.eac065)%12;	
		
		document.all.aae204y.value = parseInt(parseInt(response.data.aae204)/12);
		document.all.aae204m.value = parseInt(response.data.aae204)%12;	
		
		odin.setSelectValue("aaa152",response.data.aaa152);//军转级别
		
		document.all.aac022y.value = parseInt(parseInt(response.data.aac022)/12);
		document.all.aac022m.value = parseInt(response.data.aac022)%12;
		
		document.all.aae203y.value = parseInt(parseInt(response.data.aae203)/12);
		document.all.aae203m.value = parseInt(response.data.aae203)%12;
		
		odin.setSelectValue("eic024",response.data.eic024);//军转干部
		odin.setSelectValue("eic025",response.data.eic025);//53年前入伍
		odin.setSelectValue("eic036",response.data.eic036);//53年前参加工作
		odin.setSelectValue("tda002",response.data.tda002);
		if(!(response.data.aae030==null||response.data.aae030=="")){
			document.all.aae030.value=response.data.aae030;
		}
		if(!(response.data.aae031==null||response.data.aae031=="")){
			document.all.aae031.value=response.data.aae031;
		}
		
		
		document.all.eac304y.value = parseInt(parseInt(response.data.eac304)/12);
		document.all.eac304m.value = parseInt(response.data.eac304)%12;
		
		
		odin.setSelectValue("eic019",response.data.eic019);//缴费类型		
		document.all.eic020y.value = parseInt(parseInt(response.data.eic020)/12);
		document.all.eic020m.value = parseInt(response.data.eic020)%12;
		
		
		document.all.eic083y.value = parseInt(parseInt(response.data.eic083)/12);
		document.all.eic083m.value = parseInt(response.data.eic083)%12;
		
		document.all.eic097y.value = parseInt(parseInt(response.data.eic097)/12);
		document.all.eic097m.value = parseInt(response.data.eic097)%12;
		
		odin.setSelectValue("aaa154",response.data.aaa154);//荣誉级别
		if(!(response.data.aac054==null||response.data.aac054=="")){
			document.all.aac054.value=odin.Ajax.formatDate(response.data.aac054);
		}
		
		odin.setSelectValue("aac014",response.data.aac014);//技术职称
		odin.setSelectValue("aac020",response.data.aac020);//行政职务(级别)
		odin.setSelectValue("aac015",response.data.aac015);//技术等级
		
		odin.setSelectValue("eic090",response.data.eic090);//技术职称
		odin.setSelectValue("eic091",response.data.eic091);//行政职务(级别)
		odin.setSelectValue("eic092",response.data.eic092);//技术等级
		
		odin.setSelectValue("eic073",response.data.eic073);//机关工勤人员
		
		document.all.eic112.value=response.data.eic112;
		odin.setSelectValue("aae116",response.data.aae116);
		
		document.all.aic164.value=response.data.aic164;
		document.all.aic165.value=response.data.aic165;
		document.all.aic167.value=response.data.aic167;
		
		odin.setSelectValue("eab009",response.data.eab009);//所属镇/街道
		odin.setSelectValue("eab030",response.data.eab030);//所属社区
		
		odin.setSelectValue("eic072",response.data.eic072);//人员类别(企业)
		odin.setSelectValue("eac152",response.data.eac152);//人员类别(事业)
		
		document.all.eic027y.value = parseInt(parseInt(response.data.eic027)/12);
		document.all.eic027m.value = parseInt(response.data.eic027)%12;
		
		document.all.aae006.value=response.data.aae006;
		document.all.aae007.value=response.data.aae007;
		document.all.aae005.value=response.data.aae005;
		
		odin.setSelectValue("aae008",response.data.aae008);//委托发放银行
		getBankAcc(aac001_old,getBankAccSucc,null);	
		document.all.aae010.value=response.data.aae010;//银行账号
		document.all.eaz049.value=response.data.eaz049;//异地开户银行
		
		odin.setSelectValue("eac115",response.data.eac115);
		odin.setSelectValue("eae035",response.data.eae035);//享受离休二费标志
		odin.setSelectValue("eic035",response.data.eic035);//工商业者身份
			
		document.all.aae013.value=response.data.aae013;
		odin.setSelectValue("eic081",response.data.eic081);//工商业者身份
		odin.setSelectValue("eac310",response.data.eac310);
		
		odin.setSelectValue("eic028",response.data.eic028);
		odin.setSelectValue("eic033",response.data.eic033);
		odin.setSelectValue("eic034",response.data.eic034);
		
		oldLst=response.data.oldLst;
		
	}	
}
function getBankAccSucc(response)
{
	if(response.data!=""&&response.data!=null)
	{
		odin.setSelectValue('sfbd','1');
		document.getElementById('bdyhk').style.display='';
		odin.setSelectValue("aae008_k",response.data.aae008);
		document.all.aae010_k.value=response.data.aae010;
	}
	else
	{
		document.getElementById('bdyhk').style.display='none';
		odin.setSelectValue('sfbd','0');
	}
	
}

function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}


   function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//历史发放明细
        	if(flag1){
        		var aac001 = document.all.aac001.value;
            	if(aac001 != null && aac001 != ""){
            		var src ="HistoryMonthPayInfo.jsp?aac001="+aac001+"&aa="+MDParam.param1; 
    				document.getElementById("frame2").src = src;
    				flag1 = false; 
    				 
//			   	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('10','13','16','11') order by t.aae002";				
//				var params = {};
//    			params.querySQL = querySQL;
//    			params.sqlType = "SQL";
//    			odin.loadPageGridWithQueryParams('gridItem', params);	
    		
    			}
	
    			
    		}	
        }
        if(newTab.getId()=="tab3"){//养老账户信息
        	if(flag2){
	        	var aac001 = document.all.aac001.value;
	            if(aac001 != null && aac001 != ""){
	            	var src = "OldAccount.jsp?aac001="+aac001; 
	    			document.getElementById("frame3").src = src;  
	    			flag2 = false;
	    		}
	    		
	    	}	
        }
       if(newTab.getId()=="tab4"){//待遇项目
       	if(flag3){
       		var aac001 = document.all.aac001.value;
	        if(aac001 != null && aac001 != ""){
   				var frame=document.frames["frame4"];
   				frame.display(oldLst,aac001);
   				flag3 = false;
	        }
   			
   		}	
       }
       if(newTab.getId()=="tab5"){//变动记录
       	if(flag4){
       		var aac001 = document.all.aac001.value;
	        if(aac001 != null && aac001 != ""){
   				var src = "AlertQuery.jsp?aac001="+aac001; 
	    		document.getElementById("frame5").src = src;  
	    		flag4 = false;
	        }
   		}	
       }
       if(newTab.getId()=="tab6"){//死亡记录
       	if(flag5){
       		var aac001 = document.all.aac001.value;
	        if(aac001 != null && aac001 != ""){
   				var src = "Deadinfo.jsp?aac001="+aac001; 
	    		document.getElementById("frame6").src = src;  
	    		flag5 = false;
	        }
   		}	
       } 
       if(newTab.getId()=="tab7"){//
       	if(flag5){
       		var aac001 = document.all.aac001.value;
	        if(aac001 != null && aac001 != ""){
   				var src = "BenefitOtherOncePay.jsp?aac001="+aac001; 
	    		document.getElementById("frame7").src = src;  
	    		flag7 = false;
	        }
   		}	
       }          
	}
	 function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		
		window.showModalDialog(contextPath+"/pages/oldagemgmt/archivesquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}

