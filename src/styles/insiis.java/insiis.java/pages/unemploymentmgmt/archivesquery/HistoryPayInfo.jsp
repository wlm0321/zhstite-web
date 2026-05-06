<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="retrieveUnEMPHisPayInfoStub.js"></script>
<script type="text/javascript" src="HistoryPayInfo.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>历史发放数据明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="gridUnEMPItem"  title="待遇信息" isFirstLoadData="false" autoFill="false" forceNoScroll="false" width="770" height="430"
url="/com/insigma/siis/local/module/unemploymentmgmt/archivesquery/RetrieveUnEMPHisPayInfoAction.do?method=retrieveUnEMPHisPayInfo">
<odin:gridJsonDataModel> 
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="aae145" />
  <odin:gridDataCol name="eac064" />
  <odin:gridDataCol name="syj" />
  <odin:gridDataCol name="syylj" />   
  <odin:gridDataCol name="ffze" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="100"/>
  <odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145"editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="应支付年月" dataIndex="eac064" width="100"/>
  <odin:gridColumn  header="失业金" dataIndex="syj" width="100"/>
  <odin:gridColumn  header="医疗补助金" dataIndex="syylj" width="150"/>
  <odin:gridColumn  header="发放总额" dataIndex="ffze" width="150" isLast="true"/>
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<script>
	Ext.onReady(function(){
		retrieveGridHistory();
	});
</script>
</odin:base>
</body>
</html>

