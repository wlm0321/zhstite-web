/**
 * 单位在职人员花名册
 * @author 周兆巍
 */
 
	function searchPerInfo(){
		var aaz001=document.all.aaz001.value;
	    if(aaz001!=""){
	       employeeSearch(aaz001); 
	    }
	}
	function  getInsureSuccess(response){ 
	   odin.reSetSelectData('aae140',response.data); 
	  // odin.setSelectValue('aae140',response.data[0].key);
	   var aae140=document.all.aae140.value;  
	 }

    function employeeSearch(aaz001){
    	var aae140=document.all.aae140.value;
    	var aac031=document.all.aac031.value;
		if(aaz001!=""){	    
			 odin.loadPageGridWithQueryParams("queryList",{aaz001:aaz001,aae140:aae140,aac031:aac031});	 
		}	  	
  	}
	function billPrintData(){
	 	var aaz001=document.all.aaz001.value;
	 	var aae140=document.all.aae140.value;
	 	if(aae140==""){
	 		aae140="*";
	 	}
	 	var aac031=document.all.aac031.value;
	 	if(aac031==""){
	 		aac031="*";
	 	}
	 	odin.billPrint("YW01030001","","aaz001 "+aaz001+" aae140 "+aae140+" aac031 "+aac031,true);
	 } 
	 function billPrintAllData(){
	 	var aaz001=document.all.aaz001.value;
	 	odin.billPrint("YW01030024","","aaz001 "+aaz001,true);	
	 }	
	 
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
       alert(aac001);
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
		parent.odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
	}

