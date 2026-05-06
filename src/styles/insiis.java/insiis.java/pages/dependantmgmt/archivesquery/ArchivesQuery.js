/**
 * 类说明：供养综合查询，检索人员基本信息，固定项目信息
 * @author 郭文峰
 */

/**
检索个人基本信息
*/
	var flag1 = true;
	var flag2 = true;
	var aac001_old ;

function retriveInfo(response){
	var aac001=response.aac001;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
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
	
		document.all.aaz001.value=response.data.aaz001;
   		document.all.aab001.value=response.data.aab001;
   		document.all.aab004.value=response.data.aab004;
   		
	
	if(response.data){
 		
		document.all.aae013.value=response.data.aae013;
		document.all.eae007.value=response.data.eae007;
		document.all.eac050.value=response.data.eac050;
		document.all.eac014.value=response.data.eac014;
		document.all.eac015.value=response.data.eac015;
		document.all.eac016.value=response.data.eac016; 
		document.all.aae010.value=response.data.aae010;
		document.all.eaz049.value=response.data.eaz049;
		document.all.aae009.value=response.data.aae009;
		var eae008=response.data.eae008;
		if(eae008==0){
			eae008="";
		}
		document.all.eae008.value=eae008;
		odin.setSelectValue("eac049",response.data.eac049);
		odin.setSelectValue("aae144",response.data.aae144);
		odin.setSelectValue("aic333",response.data.aic333);
		odin.setSelectValue("aae116",response.data.aae116);
		odin.setSelectValue("aae145",response.data.aae145);
		odin.setSelectValue("aae008",response.data.aae008);
		
		document.all.eje003.value=response.data.eje003;
		document.all.aae006.value=response.data.aae006;
		document.all.aae007.value=response.data.aae007;
  		
  	var temp = Date.addMonthYM(SysParam.pjym,1);
	
	var onData = new Array();
	var stopData = new Array();
	var bfData = new Array();
  	var griddataStore=Ext.getCmp("gridItem").store;

	var j=0;
	var k=0;
	var m=0;

  	for(var i=0;i<response.data.grid2.length;i++){
  	
  		if(response.data.grid2[i].flag=='0'){
  			if(response.data.grid2[i].aae042==null || response.data.grid2[i].aae042=="" ||response.data.grid2[i].aae042==0){
 				onData[k]=new Ext.data.Record({});
 				
 				onData[k].data.aaa036=response.data.grid2[i].aaa036;
 				onData[k].data.aaa037=response.data.grid2[i].aaa037;
 				onData[k].data.eae005=response.data.grid2[i].eae005;
 				onData[k].data.aae041=response.data.grid2[i].aae041;
 				onData[k].data.aae019=response.data.grid2[i].aae019;
 				onData[k].data.aae013=response.data.grid2[i].aae013;
 				onData[k].data.aae042="";
 				onData[k].data.hz="在发";
 				k++;
 			}else{
 				var aae042=response.data.grid2[i].aae042;
 				if(parseInt(temp) > parseInt(aae042)){
 				
 					stopData[j]=new Ext.data.Record({});
 					stopData[j].data.aaa036=response.data.grid2[i].aaa036;
 					stopData[j].data.aaa037=response.data.grid2[i].aaa037;
 					stopData[j].data.eae005=response.data.grid2[i].eae005;
 					stopData[j].data.aae041=response.data.grid2[i].aae041;
 					stopData[j].data.aae019=response.data.grid2[i].aae019;
 					stopData[j].data.aae042=response.data.grid2[i].aae042;
 					stopData[j].data.aae013=response.data.grid2[i].aae013;
 					stopData[j].data.hz="停发";
 					j++;
 				}else{
 				
 					onData[k]=new Ext.data.Record({});
 					onData[k].data.aaa036=response.data.grid2[i].aaa036;
 					onData[k].data.aaa037=response.data.grid2[i].aaa037;
 					onData[k].data.eae005=response.data.grid2[i].eae005;
 					onData[k].data.aae041=response.data.grid2[i].aae041;
 					onData[k].data.aae019=response.data.grid2[i].aae019;
 					onData[k].data.aae042=response.data.grid2[i].aae042;
 					onData[k].data.aae013=response.data.grid2[i].aae013;
 					onData[k].data.hz="在发";
 					k++;
 				}
 			}				
  		}else{
  		
  			bfData[m]=new Ext.data.Record({});
 			bfData[m].data.aaa036=response.data.grid2[i].aaa036;
 			bfData[m].data.aaa037=response.data.grid2[i].aaa037;
 			bfData[m].data.eae005=response.data.grid2[i].eae005;
 			bfData[m].data.aae041=response.data.grid2[i].aae041;
 			bfData[m].data.aae019=response.data.grid2[i].aae019;
 			bfData[m].data.aae042=response.data.grid2[i].aae042;
 			bfData[m].data.aae013=response.data.grid2[i].aae013;
 			bfData[m].data.hz="本月补发";
  			m++;
  		}
  	}

	griddataStore.removeAll();

  	griddataStore.add(onData);

  	griddataStore.add(stopData);

  	griddataStore.add(bfData);

  		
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
        if(newTab.getId()=="tab2"){//历史发放明细
        	if(flag1){
        		var aac001 = document.all.aac001.value;
            	if(aac001 != null && aac001 != ""){
            		var src ="HistoryPayInfo.jsp?aac001="+aac001; 
    				document.getElementById("frame2").src = src;  
    				flag1 = false;
    			}    			
    		}	
        }
        if(newTab.getId()=="tab3"){//享受供养人员列表
        	if(flag2){
	        	var aac001 = document.all.aac001.value;
	            if(aac001 != null && aac001 != ""){
	            	var src = "DeadRelation.jsp?aac001="+aac001; 
	    			document.getElementById("frame3").src = src; 
	    			flag2 = false; 
	    		}
	    		
	    	}	
        }
	}    

