/**
 * 医疗保险信息查询模块
 * @author 周兆巍
 */

    //////////////////根据变动类型过滤变动原因////////////////////
	function filterEaz076(){
	   var eab009=document.all.eab009.value;
	   odin.loadDataForSelectStore('eaz076','EAZ076',eab009,null);
	} 
	
	///////////////////获取社会保险在职信息查询//////////////////////
	function getMedicalInsure(){
		var eab009=document.all.eab009.value;
    	var eaz076=document.all.eaz076.value;
    	var aac031=document.all.aac031.value;   
    	if(eab009==""){
    		alert("请选择街道");
    		return false;
    	}
    	if(eaz076==""){
    		alert("请选择社区");
    		return false;
    	}
	    odin.loadPageGridWithQueryParams("queryList",{eaz076:eaz076,aac031:aac031});	 
	}
	
	///////////////////////获取人员的险种信息///////////////////////////
	function getPersonInsure(grid,rowIndex,e){
        var rowData = grid.store.getAt(rowIndex);
        var aac001 = rowData.get('aac001');
        if(aac001!=""&&aac001!=null){
        	var params={};
        	params.aac001=aac001;
        	odin.loadPageGridWithQueryParams("grid1",params);
        }	
	}

	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aac001+");'>"+value+"</a>";
	   }   
	}
	///////////////////打开人员综合查询////////////////////////////// 
	function openWindow(aac001){
	    var tabs=top.main.tabs;
	    var aid="4028c7be16f518780116f51fe87f0006";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}		
		odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
	}

	//////////////////变动信息超连接//////////////////////////
	var eab001=null;
	function changeToUrl2(value, params, record,rowIndex,colIndex,ds){
       eab001=record.data.eab001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow2("+eab001+");'>"+value+"</a>";
	   }   		
	}	
	///////////////////打开单位综合查询////////////////////////////// 
	function openWindow2(){
        if(eab001!=null&&eab001!=""){
       	var tabs=top.main.tabs;
	    var aid="737cbc96cc4e0051161145b2bf0b6fa5";  	   
	    var tab=tabs.getItem(aid);
	    if (tab){tabs.remove(tab);}
           odin.loadPageInTab("737cbc96cc4e0051161145b2bf0b6fa5","/pages/organizationmgmt/archivequery/OpenArchiveQueryAction.do?orgid="+eab001+"",false,"");
        } 
	} 		
	  

