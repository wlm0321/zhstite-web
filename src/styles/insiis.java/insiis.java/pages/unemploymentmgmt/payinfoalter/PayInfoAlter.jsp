<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="payinfoalter.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业支付信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
        
        
		
		<br>
		<table>
			<tr>
				<td height="12"></td>
			</tr>
		</table>
	    <odin:form
		action="/com/insigma/siis/local/module/unemploymentmgmt/payinfoalter/SaveAction.do?method=save"
		method="post">
		<tags:ShortcutKey />
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
				handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<tags:BasicEmpInfo onPersonSelected="checkPerson1" />
		<odin:groupBox title="农工发放人员变更信息">
			<table border="0" id="myform1" align="center" width="100%"
				cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
				<odin:hidden property="aac001"/>
				<odin:textEdit property="aae010" label="银行账号" maxlength="20" required="true"/>
				</tr>	
			</table>
		</odin:groupBox>
	</odin:form>
</odin:base>
</body>
</html>


