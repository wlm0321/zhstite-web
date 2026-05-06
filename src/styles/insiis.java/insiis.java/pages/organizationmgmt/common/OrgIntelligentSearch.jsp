<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>单位基本信息模糊查询</title>
<odin:head/>
</head>
<script type="text/javascript" src="common.js"></script>
<script type="text/javascript" src="OrgIntelligentSearch.js"></script>

<% 
	String searchText=request.getParameter("searchText");
	searchText=java.net.URLDecoder.decode(searchText,"UTF-8");
%>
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
<odin:hidden property="searchText" value="<%=searchText%>"/>
<odin:gridSelectColJs name="aab019" codeType="AAB019"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="false" forceNoScroll="false" 
	width="532" height="322" pageSize="10" url="/com/insigma/siis/local/module/organizationmgmt/common/OrgIntelligentSearchAction.do?method=searchOrg" >
	<odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz001" />
	  	<odin:gridDataCol name="aab001"/>
	  	<odin:gridDataCol name="aab004"/>
	  	<odin:gridDataCol name="aab019"/>
	  	<odin:gridDataCol name="aab030" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="组织ID"  dataIndex="aaz001" width="90"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="90"/>
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="150"/>
		<odin:gridColumn  header="单位类型" dataIndex="aab019" editor="select" codeType="AAB019" width="100"/>
	  	<odin:gridColumn  header="税号" dataIndex="aab030" width="100" isLast="true"/>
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
	    var searchText=document.all.searchText.value;
	    intelligentSearch(searchText);  
	});
</script>
</body>
</html>

