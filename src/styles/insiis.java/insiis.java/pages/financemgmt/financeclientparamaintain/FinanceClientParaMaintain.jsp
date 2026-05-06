<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>财务客户往来规则参数维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FinanceClientParaMaintain.js"></script>
<script type="text/javascript" src="getFinanceClientParaStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/financemgmt/financeclientparamaintain/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height:0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询" handler="get"/>
		<odin:buttonForToolBar  text="新增" handler="add"/>
		<odin:buttonForToolBar isLast="true" text="保存"  handler="save"/>
	</odin:toolBar>
		<odin:groupBox title="财务客户往来核算规则参数维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="ead174" value="0"/>
				<odin:select property="ead005" label="账套编码" codeType="EAD005" required="true"></odin:select>
				<odin:textEdit property="ead148" label="客户编码" required="true"></odin:textEdit>
				<odin:textEdit property="ead175" label="编码名称" required="true"></odin:textEdit>
			</tr>
			<tr>
				<tags:BasicCorpInfoSimple label="单位搜索" selectSuccess="selectSucc" required="true"/>
				<odin:textEdit property="aaz001_s" label="组织ID" readonly="true" required="true"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="ead005" codeType="EAD005"></odin:gridSelectColJs>
	<odin:grid property="ad26" width="786" height="360" rowDbClick="doubleclick" title="财务客户往来核算规则参数信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="ead174"></odin:gridDataCol>
			<odin:gridDataCol name="ead005"></odin:gridDataCol>
			<odin:gridDataCol name="ead147"></odin:gridDataCol>
			<odin:gridDataCol name="ead175"></odin:gridDataCol>
			<odin:gridDataCol name="aaz001" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="ead174" header="财务参数ID" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead005" header="账套编码" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead148" header="客户编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead175" header="编码名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz001" header="组织ID" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

