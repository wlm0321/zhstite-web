<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
	String eaz047 = request.getParameter("eaz047");
%>
<script type="text/javascript" src="retrieveHisPayInfoDetailStub.js"></script>
<script type="text/javascript" src="HistoryPayInfoDetail.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>历史发放数据明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:editgrid property="gridItemDetail" title="查询结果" isFirstLoadData="false" counting="true" grouping="true" groupCol="hz"  autoFill="false" forceNoScroll="false"  width="770" height="480">
<odin:gridJsonDataModel >
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="eac064" />
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" /> 
  <odin:gridDataCol name="hz" />  
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
  <odin:gridColumn  header="应支付年月" dataIndex="eac064" width="100"/>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="100"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="150" countType="sum" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<script>
	Ext.onReady(function(){
		retrieveHisPayInfoDetail(<%=aac001%>,<%=eaz047%>,retrieveHisPayInfoDetailSucc,doFail);
	});
</script>
</odin:base>
</body>
</html>

