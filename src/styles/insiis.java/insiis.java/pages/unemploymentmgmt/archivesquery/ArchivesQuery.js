/**
 * 类说明：失业综合查询，检索人员基本信息，固定项目信息
 * @author 郭文峰
 */

/**
检索个人基本信息
*/
	var flag1 = true;
	var flag2 = true;
	var flag3 = true;
	var aac001_old ;
function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	
	var aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
}
function retriveInfo(response){
	var aac001=response.aac001;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001; 
	document.all.aac001.value=aac001;
	if(aac001!=""){ 
		retrieveArchives(aac001,retrieveArchivesSucc,doFail);
	}
} 	
/*
检索成功
*/
function retrieveArchivesSucc(response){
	if(response.data){
   		document.all.aab001.value=response.data.aab001;
   		aab001Change();
		document.all.ejc001.value=response.data.ejc001;
		
		document.all.ajc151.value=response.data.ajc151; 
		document.all.ajc097.value=response.data.ajc097;
		document.all.ajc076.value=response.data.ajc076; 
	//	document.all.eac101.value=response.data.eac101;
		document.all.aae006.value=response.data.aae006;
		
		
//		document.all.eae008.value=response.data.eae008;
//		document.all.eae007.value=response.data.eae007;
		document.all.eae008.value=new String(parseInt(new String(response.data.eae008).substr(0,4)))+"-"+(new String(response.data.eae008)).substr(4,2);
		document.all.eae007.value=new String(parseInt(new String(response.data.eae007).substr(0,4)))+"-"+(new String(response.data.eae007)).substr(4,2);
				
		
		document.all.aae010.value=response.data.aae010;
		//document.all.eac014.value=response.data.eac014;
		//document.all.eac015.value=response.data.eac015;
		document.all.aae005.value=response.data.aae005;
	//	document.all.aae007.value=response.data.aae007;
		document.all.aae013.value=response.data.aae013;
		odin.setSelectValue("aae116",response.data.aae116);
		odin.setSelectValue("aae145",response.data.aae145);
		odin.setSelectValue("aae008",response.data.aae008);	
		
		odin.setSelectValue("eab036",response.data.eab036);	
	//	odin.setSelectValue("eab037",response.data.eab037);	
		odin.setSelectValue("ejc015",response.data.ejc015);	
		
		
		odin.setSelectValue("aac011",response.data.aac011);	
		odin.setSelectValue("aac005",response.data.aac005);	
		odin.setSelectValue("aac033",response.data.aac033);	
		
		
		
	}	
}

/*
检索失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

   function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab3"){//登记
        	if(flag1){
        		var aac001 = document.all.aac001.value;
            	if(aac001 != null && aac001 != ""){
            		var src ="UnemploymentReg.jsp?aac001="+aac001; 
    				document.getElementById("frame3").src = src;
    				flag1 = false;  
    			}
    			
    		}	
        }
        if(newTab.getId()=="tab4"){//失业核定信息
        	if(flag2){
	        	var aac001 = document.all.aac001.value;
	            if(aac001 != null && aac001 != ""){
	            	var src = "BenefitConfirm.jsp?aac001="+aac001; 
	    			document.getElementById("frame4").src = src; 
	    			flag2 = false; 
	    		}
	    		
	    	}	
        }
        if(newTab.getId()=="tab2"){//历史发放明细
        	if(flag3){
        		var aac001 = document.all.aac001.value;
            	if(aac001 != null && aac001 != ""){
            		var src ="HistoryPayInfo.jsp?aac001="+aac001; 
    				document.getElementById("frame2").src = src;  
    				flag3 = false;
    			}
    			
    		}	
        }
	}    

