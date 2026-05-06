/**
 * 照片统计模块
 * @author 周兆巍
 *
 */
  	/////////////通过组织ID获取单位的险种信息/////////////
  	var aaz001=null;
  	function getOrgInsureInfo(response){
  	    aaz001=response.data.aaz001;
     }	
    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    }
    ////////////////////无社保扫描无二代////////////////////  
	function changeNoAll(){
        var noall=document.all.noall.checked;
        if(noall==true){
        	document.all.flag.value="noall";
        	document.all.noall.checked=true;
        	document.all.havesocietynosecond.checked=false;
        	document.all.havesecondnosociety.checked=false;
        	document.all.allhave.checked=false;
        }  	
	}
	///////////////////////无社保扫描有二代//////////////////////
	function changeHaveSocietyNoSecond(){
        var havesocietynosecond=document.all.havesocietynosecond.checked;
        if(havesocietynosecond==true){
        	document.all.flag.value="havesocietynosecond";
        	document.all.noall.checked=false;
        	document.all.havesocietynosecond.checked=true;
        	document.all.havesecondnosociety.checked=false;
        	document.all.allhave.checked=false;
        }  		
	}
	////////////////////有社保扫描无二代////////////////////////////////
	function changeHaveSecondNoSociety(){
        var havesecondnosociety=document.all.havesecondnosociety.checked;
        if(havesecondnosociety==true){
        	document.all.flag.value="havesecondnosociety";
        	document.all.noall.checked=false;
        	document.all.havesocietynosecond.checked=false;
        	document.all.havesecondnosociety.checked=true;
        	document.all.allhave.checked=false;
        }  				
	}
	//////////////////////////有多张照片(社保扫描和二代)///////////////////////// 
	function changeAllHave(){
		var allhave=document.all.allhave.checked;
        if(allhave==true){
        	document.all.flag.value="allhave";
        	document.all.noall.checked=false;
        	document.all.havesocietynosecond.checked=false;
        	document.all.havesecondnosociety.checked=false;
        	document.all.allhave.checked=true;
        }  	
	}     
    function clear(){
    	odin.reset();
    }
    
    function query(){
    	if(document.all.eab001.value==""){
    		aaz001=null;
    	}
    	var searchText=document.all.flag.value;
    	var aab019=document.all.aab019_2.value;
    	var aaz001_beg=document.all.aaz001_beg.value;
    	var aaz001_end=document.all.aaz001_end.value;
    	if(searchText!=""){	    
			 odin.loadPageGridWithQueryParams("orgstat",{searchText:searchText,aaz001:aaz001,aab019:aab019,aaz001_beg:aaz001_beg,aaz001_end:aaz001_end});	 
		}	
    }
    
	function billPrintData(){
	 	var aaz001=document.all.aaz001.value;
	 	var orgStore=Ext.getCmp("orgstat").store;
        for(var i=0;i<orgStore.data.length;i++){	
        	var aaz001=orgStore.data.itemAt(i).get('aaz001');
        	if(aaz001==""){
	 		alert("请选择要打印照片的单位");
	 		return false;
	 	    }
	     	odin.billPrint("YW01010034",""," aaz001 "+aaz001,false);
        }
	 }   
	 
	 function changeAab019(){
	 	document.all.aab019_2.value=document.all.aab019.value;
	 }

