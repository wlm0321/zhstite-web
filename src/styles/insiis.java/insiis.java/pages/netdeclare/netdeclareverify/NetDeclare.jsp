<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title></title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="NetDeclare.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript">
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		var record=grid.getSelectionModel().getSelections()[0];	
		if(record){
		    //window.returnValue=record.data;
			window.returnValue=record;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
</script>

<body>
<odin:base>

<odin:groupBox title="网上申报查询条件">
   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr>
	       <odin:select  property="aaa121" label="业务操作类型" 
	       data="['43','人员新参保申报'],['44','人员续保申报'],
	       ['45','人员中断申报'],['46','缴费基数申报'],['49','工伤人员新增']
	       ,['50','人员增加（五险）'],['51','人员中断（五险）'],['52','人员险种增加（五险）']" />
	       <odin:textEdit  property="eab001" label="操作单位" onchange="getAaz001()"/>
	       <odin:dateEdit  property="cae005" label="操作时间" />
	       <td><odin:button text="查询"  handler="getPersonAlterInfos"/></td> 
	   </tr>
   </table>	
 </odin:groupBox>

 <odin:window src="/pages/netdeclare/netdeclareverify/Cancel.jsp" title="勾除原因" id="impWin" width="500" height="160"></odin:window>
 <odin:window src="/pages/netdeclare/netdeclareverify/OrgAlter.jsp" title="单位基本信息修改" id="org"  width="770" height="200"></odin:window>
 <odin:window src="/pages/netdeclare/netdeclareverify/PersonAlter.jsp" title="人员基本信息修改" id="person"  width="500" height="140"></odin:window>
 <odin:window src="/pages/netdeclare/netdeclareverify/PersonInsureAlter.jsp" title="人员增加" id="personInsure"  width="770" height="400"></odin:window> 
 <odin:window src="/pages/netdeclare/netdeclareverify/PersonInsureTerminate.jsp" title="人员中断" id="personInsureTerminate"  width="770" height="374"></odin:window> 
 <odin:window src="/pages/netdeclare/netdeclareverify/PersonOneInsureAdd.jsp" title="人员险种增加" id="personOneInsureAdd"  width="770" height="350"></odin:window> 
 <odin:window src="/pages/netdeclare/netdeclareverify/PersonOneInsureTerminate.jsp" title="人员险种减少" id="personOneInsureTerminate"  width="770" height="350"></odin:window>  
 <odin:hidden property="count"/>
 <odin:hidden property="cae001"/>
 <odin:hidden property="cae002"/>
 <odin:hidden property="aaz001"/>
 <odin:hidden property="aae044"/>
 <odin:gridSelectColJs name="cae002" codeType="OPTYPECODE" ></odin:gridSelectColJs>
 <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="审核" handler="audit" isLast="true"></odin:buttonForToolBar>  
</odin:toolBar>
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="待审核列表" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="782" height="400" pageSize="100" url="/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetPersonAlterInfoAction.do?method=getPersonAlterInfo" >
	<odin:gridJsonDataModel id="cae010" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="cae001" />
	  	<odin:gridDataCol name="cae002"/>
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="cae005"/>
	  	<odin:gridDataCol name="cae010"/>
	  	<odin:gridDataCol name="info"/>
	  	<odin:gridDataCol name="cancel" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="序列号"  dataIndex="cae001" width="90"/>
		<odin:gridColumn  header="业务操作类型" dataIndex="cae002" codeType="OPTYPECODE" editor="select" width="140"/>
		<odin:gridColumn  header="操作人" dataIndex="aae044" width="260"/>
	  	<odin:gridColumn  header="操作时间" dataIndex="cae005" width="120" />
	  	<odin:gridColumn  header="序列" dataIndex="cae010" hidden="true" width="80"/>
	  	<odin:gridColumn  header="详细信息" dataIndex="info" renderer="changeToUrl2" width="80"/>
	  	<odin:gridColumn  header="勾除不审" dataIndex="cancel" width="80" renderer="changeToUrl" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<br>
</odin:base>
<script>
	Ext.onReady(function(){
	    //var searchText=document.all.cae002.value;
	    //if(searchText!=""){	    
		odin.loadPageGridWithQueryParams("queryList",{cae002:'',cae003:'',cae005:''});
		//}	
		//alert(searchText);
	    //getPersonAlterInfo(0,100,null,getPersonAlterInfoSuccess,null,true,true);
	});
	function audit(){
		var queryListStore=Ext.getCmp("queryList").store;
		if(queryListStore.getTotalCount()==0){
		    alert("没有审核的内容，请刷新下看看是否有要审核的业务！");
		    return false;
		}
		var cae002=document.all.aaa121.value;
	    var cae003=document.all.aaz001.value;
	    var cae005=document.all.cae005.value;
		save(queryListStore.getTotalCount(),cae002,cae003,cae005,saveSuccess,saveFail,true,true);
	}
	function saveSuccess(){
	    odin.alert("审核成功",doOther);
	}
	function doOther(){
	    odin.loadPageGridWithQueryParams("queryList",{cae002:'',cae003:'',cae005:''});
	}
	function getPersonAlterInfos(){
	    var eab001=document.all.eab001.value;
	    if(eab001==""){
	        document.all.aaz001.value="";
	    }
	    var cae002=document.all.aaa121.value;
	    var cae003=document.all.aaz001.value;
	    var cae005=document.all.cae005.value;
	    odin.loadPageGridWithQueryParams("queryList",{cae002:cae002,cae003:cae003,cae005:cae005});
	}
	function getAaz001(){
	    var eab001=document.all.eab001.value;
	    if(eab001!=""){
	       var rs=OrgIntelligentSearch();
	       document.all.aaz001.value=rs.data.aaz001;
	       document.all.eab001.value=rs.data.eab001;
	    }
	}
	function saveFail(response){
	    //odin.alert(response.mainMessage);
	    var cae002=document.all.aaa121.value;
	    var cae003=document.all.aaz001.value;
	    var cae005=document.all.cae005.value;
	    odin.loadPageGridWithQueryParams("queryList",{cae002:cae002,cae003:cae003,cae005:cae005});
	    timeControl();
	}
	function timeControl(){
	    var time = setTimeout("audit()",6000);//6秒后自动重审
	}
	function sT(){
	    alert("Hello world");
	}

</script>
</body>
</html>

