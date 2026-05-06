<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员银行账号管理</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PerCCBBackAccount.js"></script>
<script type="text/javascript" src="getPerCCBAccountStub.js"></script>
</head>
<body>
<odin:base>
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/financemgmt/perccbbackaccountmgmt/SaveAction.do?method=save" method="post">		
	<odin:groupBox title="人员账户信息">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="aac001"/>
				<odin:hidden property="aaz304" value="0"/>
				<odin:hidden property="aaa082" value="220"/>
				<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae135" label="身份证号" readonly="true"></odin:textEdit>
				<odin:select property="aae008" label="开户银行" data="['3000','建设银行']" value="3000" readonly="true" disabled="true"></odin:select>
			</tr>
			<tr>
				<odin:textEdit property="aae009" label="开户名" required="true"></odin:textEdit>
				<odin:textEdit property="aae136" label="开户身份证号" required="true"></odin:textEdit>
				<odin:textEdit property="aae010" label="银行账号" required="true"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

