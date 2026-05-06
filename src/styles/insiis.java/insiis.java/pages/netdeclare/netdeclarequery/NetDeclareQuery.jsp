<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title></title>
<odin:head/>

<odin:MDParam></odin:MDParam>
</head>

<script type="text/javascript" src="getNetDeclareVerifyInfoStub.js"></script>
<script type="text/javascript" src="getNetDeclareVerifyAuditPersonStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

<script type="text/javascript">
	function doDbClick(grid,rowIndex,e){
		var grid=Ext.getCmp('queryList');
		var aac001=grid.store.data.itemAt(rowIndex).get('aac001');	
        var eab001=grid.store.data.itemAt(rowIndex).get('eab001');
        var aaa121=grid.store.data.itemAt(rowIndex).get('aaa121');
        if(aac001!=null&&aac001!=""&&aaa121!="A40001"){
           	var tabs=top.main.tabs;
    	    var aid="4028c7be16f518780116f51fe87f0006";  	   
    	    var tab=tabs.getItem(aid);
    	    if (tab){tabs.remove(tab);}
               odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
        }
        if(eab001!=null&&eab001!=""&&aaa121=="A40001"){
           	var tabs=top.main.tabs;
    	    var aid="737cbc96cc4e0051161145b2bf0b6fa5";  	   
    	    var tab=tabs.getItem(aid);
    	    if (tab){tabs.remove(tab);}
               odin.loadPageInTab("737cbc96cc4e0051161145b2bf0b6fa5","/pages/organizationmgmt/archivequery/OpenArchiveQueryAction.do?orgid="+eab001+"",false,"");
        }        
	}
</script>
<tags:BasicExcelReadAndExp/>
<body>

<odin:base>


<odin:groupBox title="网上申报查询条件<font color='red'>(..)</font>">

	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	       <odin:select  property="aaa121" label="业务类型" codeType="AAA121" 
	       filter="aaa102 in ('A40003','A40004','A40005','A40006','A40007','A40008','A40009')" size="15"/>
	     <td>
	        <table align="center">
	           <tr>
	              <odin:dateEdit  property="aae002beg" label="网上申报日期" format="Ymd" size="8"/>
	              <td>----</td>
	              <odin:dateEdit  property="aae002end" label="" format="Ymd" size="8"/>
	           </tr>
	        </table>
	     </td>
	     <odin:textEdit property="eab001" label="单位编码"  size="13"/>  
	     <td><odin:button text="查询(alt+Q)"  handler="query"/></td>      
	   </tr> 	 
 	    		   
	</table>
	<table cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="aac003" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;姓名" width="116" />   
	     <odin:textEdit property="aae135" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;身份证" />  
	   </tr>	
	</table>
 </odin:groupBox>
 
 <odin:hidden property="count"/>
 <odin:hidden property="cae001"/>
 <odin:hidden property="cae002"/>
 <odin:hidden property="aae044"/>
 <odin:hidden property="aaz001"/>
  <odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="EXCEL导出当页信息" handler="expExcelData"></odin:buttonForToolBar>
  <odin:buttonForToolBar text="打印网上申报审核信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="已审核列表" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="782" height="380" pageSize="100" url="/com/insigma/siis/local/module/netdeclare/netdeclarequery/GetNetDeclareVerifyInfoAction.do?method=getNetDeclareVerifyInfo" >
	<odin:gridJsonDataModel id="cae001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="cae001"/>
	  	<odin:gridDataCol name="aaa121"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae284"/>
	  	<odin:gridDataCol name="aac001"/>
	  	<odin:gridDataCol name="eab001"/>
	  	<odin:gridDataCol name="aac003"/>
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="aae011"/>
	  	<odin:gridDataCol name="aae014"/>
	  	<odin:gridDataCol name="aae217"/>
	  	<odin:gridDataCol name="aae218"/>
	  	<odin:gridDataCol name="aaz002" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="网上申报流水号"  dataIndex="cae001" width="100"/>
		<odin:gridColumn  header="业务操作类型" dataIndex="aaa121" codeType="AAA121"  editor="select" width="150"/>
		<odin:gridColumn  header="业务年月" hidden="true" dataIndex="aae002" width="80"/>
	  	<odin:gridColumn  header="业务审核所属期" dataIndex="aae284" width="100" />
	  	<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>
	  	<odin:gridColumn  header="人员姓名" dataIndex="aac003" width="70" />
	  	<odin:gridColumn  header="单位编码" dataIndex="eab001" width="80" />
	  	<odin:gridColumn  header="单位名称" dataIndex="aae044" width="150" />
	  	<odin:gridColumn  header="经办人" dataIndex="aae011" hidden="true" width="80"/>
	  	<odin:gridColumn  header="复核人" dataIndex="aae014"  width="80"/>
	  	<odin:gridColumn  header="业务申报时间" dataIndex="aae217" width="130" />
	  	<odin:gridColumn  header="业务审核时间" dataIndex="aae218" width="130" />
	  	<odin:gridColumn  header="业务日志ID" dataIndex="aaz002" hidden="true" width="80" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>

</odin:base>
<script>
	Ext.onReady(function(){ 
	    var aaa121=document.all.aaa121.value;
	    var aae002beg=document.all.aae002beg.value;
        var aae002end=document.all.aae002end.value;
	    var eab001=document.all.eab001.value;
	    var aac003 = document.all.aac003.value;
	    var aae135 = document.all.aae135.value;
	    //getNetDeclareVerifyAuditPerson(getNetDeclareVerifyAuditPersonSuccess,null,true,true);
		odin.loadPageGridWithQueryParams("queryList",{aaa121:aaa121,aae002beg:aae002beg,aae002end:aae002end,orgInfo:eab001,aac003:aac003,aae135:aae135});
	});
	function query(){
	    var aaa121=document.all.aaa121.value;
	    var aae002beg=document.all.aae002beg.value;
        var aae002end=document.all.aae002end.value;
	    var eab001=document.all.eab001.value;  
	    var aac003 = document.all.aac003.value;
	    var aae135 = document.all.aae135.value;	    
	    odin.loadPageGridWithQueryParams("queryList",{aaa121:aaa121,aae002beg:aae002beg,aae002end:aae002end,orgInfo:eab001,aac003:aac003,aae135:aae135});
	}
	function getNetDeclareVerifyAuditPersonSuccess(response){
	    //odin.reSetSelectData('aae011',response.data.lst1); 
	    //odin.reSetSelectData('aae014',response.data.lst2);
	}
    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var eab001=document.all.eab001.value;
        if(eab001!=null&&eab001!=""){
            var rs=OrgIntelligentSearch();
        }
        
    }	
    
    //////////////////盘片导出//////////////////////////////// 
    function expExcelData(){
		expExcel("queryList");
	} 
    
	function billPrintData(){
	 	var aaa121=document.all.aaa121.value;
	 	if(aaa121==""){
	 		aaa121="*";
	 	}else{
	 		if("A40003"==aaa121){
	    		aaa121="49";
	    	}
	    	if("A40004"==aaa121){
	    		aaa121 ="45";
	    	}
	    	if("A40005"==aaa121){
	    		aaa121 ="47" ;
	    	}
	    	if("A40006"==aaa121){
	    		aaa121 ="48" ;
	    	}
	    	if("A40007"==aaa121){
	    		aaa121 ="50" ;
	    	}
	    	if("A40008"==aaa121){
	    		aaa121 ="51" ;
	    	}
	    	if("A40009"==aaa121){
	    		aaa121 ="52" ;
	    	}
	 	}
	 	var eab001=document.all.eab001.value;
	 	if(eab001==""){
	 		eab001="*";
	 	}
	 	var aae002beg=document.all.aae002beg.value;
	 	if(aae002beg==""){
	 		aae002beg="*";
	 	}
	 	var aae002end=document.all.aae002end.value;
	 	if(aae002end==""){
	 		aae002end="*";
	 	}
	 	var aac003=document.all.aac003.value;
	 	if(aac003==""){
	 		aac003="*";
	 	}	 	
	 	var aae135=document.all.aae135.value;
	 	if(aae135==""){
	 		aae135="*";
	 	}	
	 	odin.billPrint("YW01039091",""," aaa121 "+aaa121+" eab001 "+eab001+" aae002beg "+aae002beg+" aae002end "+aae002end+" aac003 "+aac003+" aae135 "+aae135,true);
	}
</script>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true"  fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>
</body>
</html>

