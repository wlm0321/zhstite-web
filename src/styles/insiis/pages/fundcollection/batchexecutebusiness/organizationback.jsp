<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String eaz083 = request.getParameter("eaz083");
	String eaa030 = request.getParameter("eaa030");
	String aae002 = request.getParameter("aae002");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位回退</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="organizationback.js"></script>
<script type="text/javascript" src="rollbackunitStub.js"></script>
<script type="text/javascript" src="execute_orgStub.js"></script>
<script type="text/javascript" src="sendfinanceStub.js"></script>
<script type="text/javascript" src="backsinglefinanceStub.js"></script>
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
	<odin:buttonForToolBar text="结算执行" handler="execute"/>
	<odin:buttonForToolBar text="结算回退" handler="rollback"/>
	<odin:buttonForToolBar text="发送财务" handler="send"/>
	<odin:buttonForToolBar isLast="true" text="财务回退" handler="backfinance"/>
</odin:toolBar>
	<odin:groupBox title="回退单位">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
				<odin:hidden property="eaz083"/>
				<odin:hidden property="eaa030"/>
				<odin:hidden property="aae002"/>
			</tr>
		</table>
	</odin:groupBox>

</odin:base>
<script>
	Ext.onReady(function(){
		document.all.eaz083.value = <%=eaz083%>;
		document.all.eaa030.value = <%=eaa030%>;
		document.all.aae002.value = <%=aae002%>;
	});
</script>
</body>
</html>

