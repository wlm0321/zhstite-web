<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
String aae002 = ""+DateUtil.addMonths(Integer.valueOf(s.getOpym().toString()),-1);
%>
<%@page import="com.insigma.siis.local.util.DateUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>发送地税</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="TaxInterface4205Single.js"></script>
<script type="text/javascript" src="queryDb03Stub.js"></script>
<script type="text/javascript" src="sendStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="发送" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/taxinterface4205single/SaveAction.do?method=save" method="post">
	<odin:groupBox title="发送地税">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit label="费款所属期" property="aae002" value="<%=aae002%>" format="Ym"/>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="flag" codeType="FLAG" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="sjlx" codeType="SJLX" ></odin:gridSelectColJs>
	<odin:editgrid autoFill="true" forceNoScroll="false" property="db03list" 
			title="结算数据" width="780" height="420" >
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="id" />
			<odin:gridDataCol name="aae002" />
			<odin:gridDataCol name="sjlx" />
			<odin:gridDataCol name="jjxl" />
			<odin:gridDataCol name="gzjs" />
			<odin:gridDataCol name="jfbl" />
			<odin:gridDataCol name="yzje"/>
			<odin:gridDataCol name="flag" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn dataIndex="check" header="选择" width="30" edited="true" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="id" header="ID" width="80" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae002" header="费款所属期" width="40"></odin:gridColumn>
			<odin:gridColumn dataIndex="sjlx" header="数据类型"  hidden="true" width="40" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="jjxl" header="基金小类"  width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="gzjs" header="工资基数"  width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="jfbl" header="缴费比例"  width="40"></odin:gridColumn>
			<odin:gridColumn dataIndex="yzje" header="应征金额"  width="60"></odin:gridColumn>	
			<odin:gridColumn dataIndex="flag" header="发送标志"  width="40"  isLast="true"></odin:gridColumn>	
		</odin:gridColumnModel>
		<odin:gridJsonData>
 			{data:[]} 
		</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

