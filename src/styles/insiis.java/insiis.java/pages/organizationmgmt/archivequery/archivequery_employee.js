	function searchPerInfo(){
		var aaz001=document.all.aaz001.value;
	    if(aaz001!=""){
	       employeeSearch(aaz001); 
	    }
	}
	function  getInsureSuccess(response){
	   odin.reSetSelectData('aae140',response.data); 
	   //odin.setSelectValue('aae140',response.data[0].key); 
	   var aae140=document.all.aae140.value;  
	 }

    function employeeSearch(aaz001){
    	var aae140=document.all.aae140.value;
    	var aac031=document.all.aac031.value;
    	var ezd001=document.all.ezd001.value;
    	var tablename=document.all.tablename.value;
		if(aaz001!=""){	    
			 odin.loadPageGridWithQueryParams("queryList",{tablename:tablename,aaz001:aaz001,aae140:aae140,ezd001:ezd001,aac031:aac031});
			 getAllPersonTotalInfo(tablename,aae140,aaz001,ezd001,aac031,'0','1',getAllPersonTotalInfoSucc,null);	 
		}	  	
  	}
  	function getAllPersonTotalInfoSucc(response)
  	{
		document.all.allperson.value=response.data.allperson;
		document.all.allaic020.value=response.data.allaic020;
		document.all.townperson.value=response.data.townperson;
		document.all.countryperson.value=response.data.countryperson;
		document.all.otherperson.value=response.data.otherperson;
  	}
	function billPrintData(){
	 	var aaz001=document.all.aaz001.value;
	 	var aae140=document.all.aae140.value;
	 	var ezd001=document.all.ezd001.value;
	 	var aac031=document.all.aac031.value;
	 	var aab001=document.all.aab001.value;
	 	var aab004=document.all.aab004.value;
	 	
	 	if(aae140==""){
	 		alert("请选择险种类型");
	 		return false;
	 	}
	 	/*
	 	if(ezd001==""){
	 		alert("请选择特殊标志");
	 		return false;
	 	}
	 	if(aac031==""){
	 		alert("请选择缴费状态");
	 		return false;
	 	}
	 	* */
	 	
	 	var sel_data  = eval("aae140_select");
  		for(var m=0;m<sel_data.length;m++){
	        if(sel_data[m][0] == aae140){
	            var aae140_s = sel_data[m][1];
	            break;
	        }
        } 
        if(ezd001==''||ezd001==null)
          ezd001="ezd001";
        if(aac031==''||aac031==null)
          aac031="aac031";
     	var tablename=document.all.tablename.value;
	 	odin.reportPrint("YW01030001","Q001","tablename "+tablename+" aaz001 "+aaz001+" aae140 "+aae140+" ezd001 "+ezd001+" aac031 "+aac031+" aab004 "+aab004+" aab001 "+aab001+" aae140_s "+aae140_s);
	 	//odin.billPrint("YW01030001","","tablename "+tablename+" aaz001 "+aaz001+" aae140 "+aae140+" ezd001 "+ezd001+" aac031 "+aac031+" aab004 "+aab004+" aab001 "+aab001+" aae140_s "+aae140_s,'true')
	 }
	 
	 function sendygzw(aaz001){
	 	//alert(aaz001);
	 	SendYgzw(aaz001,null,null,true,true);
	 }
	 
	 function billPrintOnData()
	 {
	 	 //SendYgzw(document.all.aaz001.value,null,null);
	 	 var aae003=prompt("输入年月：","201501");
	 	 if(aae003)
	 	 { 	 	
	 	 	var ny=aae003.substr(0,4)+'年'+aae003.substr(4,5)+'月';
	 	 	var aaz001=document.all.aaz001.value;
	 		odin.billPrint("JX04210017","Q001"," aaz001 "+aaz001+" aae003 "+aae003+' ny '+ny,true);	
	 	 	
	 	 }
	 	 
	 	 sendygzw(document.all.aaz001.value);
	 } 
	 
	 function billPrintAllData(){
	 	var aaz001=document.all.aaz001.value;
	 	var aab001=document.all.aab001.value;
	 	var aab004=document.all.aab004.value;
     	var tablename=document.all.tablename.value;
	 	odin.reportPrint("YW01030024","Q001","tablename "+tablename+" aaz001 "+aaz001+" aab001 "+aab001+" aab004 "+aab004);	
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
		parent.odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
	}
	var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
	function exportPerson()
	{
		var aaz001=document.all.aaz001.value;
		var aab004=document.all.aab004.value;
		var aab001=document.all.aab001.value;
     	var aae140=document.all.aae140.value;
     	var ezd001=document.all.ezd001.value;
     	var aac031=document.all.aac031.value;
     	var tablename=document.all.tablename.value;
     	fileNameSim="("+aab001+")"+aab004;
     	sheetNameSim="("+aab001+")";
     	if(aaz001!=null&&aaz001!='')
     	{
	     	querySQLSim="select b.aac003 "+'"人员姓名",'+"b.eac001 "+'"社保编码",'+"b.aae135 "+'"身份证",'+
	     				"c.aac033 "+'"首次参保年月",'+"b.aac007 "+'"参加工作日期",'+"a.aae030 "+'"本次参保日期",'+
	     				"SBP_Public.f_Get_CodeView('AAE140',c.aae140) "+'"险种类型",'+
	     				"SBP_Public.f_Get_CodeView('EZD001',a.ezd001) "+'"特殊标志",'+
	     				"SBP_Public.f_Get_CodeView('AAC008',c.aac008) "+'"参保状态",'+
	     				"SBP_Public.f_Get_CodeView('AAC031',a.aac031) "+'"征缴状态",'+
	     				"SBP_Public.f_Get_CodeView('AAZ289',a.aaz289) "+'"征缴费率",'+
  						"a.aic020 "+'"缴费基数",'+"decode(a2.aaz289,'5001','城镇','5002','农村','无') "+'"失业缴费标准" '+
  						" from "+tablename+" a,ac01 b,ac02 c,ac20ac25 a2 "+
						"where a.aac001=b.aac001 and a.aaz159=c.aaz159 and c.aac008='1' and c.eac070 in ('0','1') and a.aaz001="+aaz001;
			if(aae140!=null&&aae140!='')
				querySQLSim+=" and a.aae140='"+aae140+"'";
			if(ezd001!=null&&ezd001!='')
				querySQLSim+=" and a.ezd001='"+ezd001+"'";
			if(aac031!=null&&aac031!='')
				querySQLSim+=" and a.aac031='"+aac031+"'";
			querySQLSim+=" and a2.aac001(+)=a.aac001 and a2.aaz001(+)="+aaz001+" and a2.aae140(+)='50' order by b.eac001,c.aae140 asc";
			//odin.alert(querySQLSim);
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else
 		{
 			alert('请先选择单位');
 			return false;
 		}
	}
	
	
	
	

