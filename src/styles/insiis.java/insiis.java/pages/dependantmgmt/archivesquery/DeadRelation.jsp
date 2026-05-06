<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
	String aab001 = request.getParameter("aab001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="retrieveDeadRelationStub.js"></script>
<script type="text/javascript" src="DeadRelation.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>享受供养人员列表</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<odin:groupBox title="死亡人员信息">
	<table align="center" width="100%">
		<tr>
			<tags:BasicCorpInfoSimple  dispWidth="228" />
		</tr>
		<tr>
			<odin:textEdit property="eac001" label="社保编码" readonly="true"/>
			<odin:textEdit property="aac003" label="姓名" readonly="true"/>
			<odin:select property="aac004" label="性别" codeType="aac004" readonly="true"/>
		</tr>
		<tr>
			<odin:select property="aaa029" label="证件类型" codeType="aaa029" readonly="true"/>
			<odin:textEdit property="aae135" label="证件号码" readonly="true"/>
			<odin:textEdit property="aac006" label="出生日期" readonly="true"/>
		</tr>
	</table>
</odin:groupBox>
<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac049" codeType="EAC049"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae144" codeType="AAE144"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aic333" codeType="AIC333"></odin:gridSelectColJs>
<div id="grid"></div>
<odin:grid property="gridItemData" applyTo="grid" title="享受供养待遇人员列表" width="770" height="260">
<odin:gridDataModel>
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />  
  <odin:gridDataCol name="aac004" /> 
  <odin:gridDataCol name="aac006" /> 
  <odin:gridDataCol name="aae140" /> 
  <odin:gridDataCol name="eac049" /> 
  <odin:gridDataCol name="aae144" />
  <odin:gridDataCol name="aic333" />
  <odin:gridDataCol name="eae007" /> 
  <odin:gridDataCol name="eac050" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="社保编码" dataIndex="eac001" width="90"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="90"/>
  <odin:gridColumn  header="性别" dataIndex="aac004" codeType="AAC004" editor="select" width="90"/>
  <odin:gridColumn  header="出生日期" dataIndex="aac006" width="90"/>
  <odin:gridColumn  header="险种类型" dataIndex="aae140" codeType="AAE140" editor="select" width="90"/>
  <odin:gridColumn  header="供养类型" dataIndex="eac049" codeType="EAC049" editor="select" width="90"/>
  <odin:gridColumn  header="供养关系" dataIndex="aae144" codeType="AAE144" editor="select" width="90"/>
  <odin:gridColumn  header="孤寡标志" dataIndex="aic333" codeType="AIC333" editor="select" width="90"/>
  <odin:gridColumn  header="待遇享受开始年月" dataIndex="eae007" width="150"/>
  <odin:gridColumn  header="供养费" dataIndex="eac050" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<script>
	Ext.onReady(function(){
		retriveDeadRelationData();
	});
</script>
</odin:base> 
</body>
</html>

