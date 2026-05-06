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
<script type="text/javascript" src="PerBankAccountMgmt.js"></script>
<script type="text/javascript" src="searchStub.js"></script>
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
		<odin:buttonForToolBar text="增加" handler="add" iconCls="iconToolBarBtnAdd"/>	
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/financemgmt/perbankaccountmgmt/SaveAction.do?method=save" method="post">
		<odin:hidden property="aac001"/>
	<odin:groupBox title="人员基本信息">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="aac001_h"/>
				<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
				<odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"></odin:select>
				<odin:textEdit property="aae135" label="身份证号" readonly="true"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
		<odin:gridSelectColJs name="aaa082" codeType="AAA082"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
		<odin:editgrid property="ac11" title="人员银行账号信息" width="782" height="320">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz304"></odin:gridDataCol>
				<odin:gridDataCol name="aac001"></odin:gridDataCol>
				<odin:gridDataCol name="aae009"></odin:gridDataCol>
				<odin:gridDataCol name="aae010"></odin:gridDataCol>
				<odin:gridDataCol name="aae008"></odin:gridDataCol>
				<odin:gridDataCol name="aaa082" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn></odin:gridRowNumColumn>
				<odin:gridColumn dataIndex="aaz304" header="人员银行账号ID" hidden="true" edited="false" editor="text"></odin:gridColumn>
				<odin:gridColumn dataIndex="aac001" header="人员ID" hidden="true" edited="false" editor="text"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae009" header="开户名" edited="true" editor="text"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae010" header="银行账号" edited="true" editor="text"></odin:gridColumn>
				<odin:gridColumn dataIndex="aae008" header="开户银行" edited="true" editor="text"  editor="select" codeType="AAE008"></odin:gridColumn>
				<odin:gridColumn dataIndex="aaa082" header="用途" edited="true" editor="select" codeType="AAA082" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{data:[]}
			</odin:gridJsonData>
		</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

