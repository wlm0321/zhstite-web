/**
 * 网上申报审核
 * @author 周兆巍
 */	
		
	/////////////////////查询///////////////////////////
	function query(){	
	    getPersonAlterInfo(0,100,null,getPersonAlterInfoSuccess,null,true,true);
	}
	
	function getPersonAlterInfoSuccess(response){
//	    var queryListStore=Ext.getCmp("queryList").store;
//	    var queryListData=new Array(response.data.length);
//	  	for(var i=0;i<response.data.length;i++){
//	  			queryListData[i]=new Ext.data.Record({});
//	  			queryListData[i].data.cae010=response.data[i].cae010;
//	  			queryListData[i].data.cae002=response.data[i].cae002;
//	  			queryListData[i].data.aae044=response.data[i].aae044;
//	  			queryListData[i].data.cae005=response.data[i].cae005;
//	  			queryListData[i].data.info=response.data[i].info;
//	  			queryListData[i].data.cancel=response.data[i].cancel;
//	  	}  	
//	  	queryListStore.removeAll();
//	    queryListStore.add(queryListData);		
	}

	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var cae001=record.data.cae001;
       document.all.cae001.value=cae001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+cae001+");'>"+value+"</a>";
	   }   
	}	
	
	function openWindow(cae001){
		document.all.cae001.value=cae001;
		odin.showWindowWithSrc('impWin',contextPath+"/pages/netdeclare/Cancel.jsp");
	}

    function changeToUrl2(value, params, record,rowIndex,colIndex,ds){
    	var cae001=record.data.cae001;
    	var cae002=record.data.cae002;
    	if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow2("+cae001+","+cae002+");'>"+value+"</a>";
	    }  
    }
    
    function openWindow2(cae001,cae002){
    	document.all.cae001.value=cae001;
    	document.all.cae002.value=cae002;
		/**
		 * 业务操作类型:
		 * 41为单位基础信息修改,
		 * 42为人员基础信息修改,
		 * 43为人员新参保申报,
		 * 44为人员续保申报,
		 * 45为人员中断申报,
		 * 46为缴费基数申报,
		 * 47为人员险种增加申报,
		 * 48为人员险种减少申报。
		 */
    	if(cae002=="41"){		
    		odin.showWindowWithSrc('org',contextPath+"/pages/netdeclare/netdeclareverify/OrgAlter.jsp");
    	}
    	if(cae002=="42"){		
    		odin.showWindowWithSrc('person',contextPath+"/pages/netdeclare/netdeclareverify/PersonAlter.jsp");
    	}  
    	if(cae002=="43"){		
    		odin.showWindowWithSrc('personInsure',contextPath+"/pages/netdeclare/netdeclareverify/PersonInsureAlter.jsp");
    	}   
    	if(cae002=="44"){		
    		odin.showWindowWithSrc('personInsure',contextPath+"/pages/netdeclare/netdeclareverify/PersonInsureAlter.jsp");
    	}   
    	if(cae002=="45"){		
    		odin.showWindowWithSrc('personInsureTerminate',contextPath+"/pages/netdeclare/netdeclareverify/PersonInsureTerminate.jsp");
    	} 
    	if(cae002=="47"){		
    		odin.showWindowWithSrc('personOneInsureAdd',contextPath+"/pages/netdeclare/netdeclareverify/PersonOneInsureAdd.jsp");
    	}  
    	if(cae002=="48"){		
    		odin.showWindowWithSrc('personOneInsureTerminate',contextPath+"/pages/netdeclare/netdeclareverify/PersonOneInsureTerminate.jsp");
    	}  
    	if(cae002=="49"){		
    		odin.showWindowWithSrc('personInsure',contextPath+"/pages/netdeclare/netdeclareverify/PersonInsureAlter.jsp");
    	}     	     	   	    	   	  	  	
    }
 


