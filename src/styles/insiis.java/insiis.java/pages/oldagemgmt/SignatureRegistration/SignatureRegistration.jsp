<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="SignatureRegistration.js"></script>
<script type="text/javascript" src="checkStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存签字信息(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="select1" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/SignatureRegistration/SaveAction.do?method=save" method="post">
<odin:groupBox title="登记信息">
<table>
	<tr>
		<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>	
		<odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"></odin:select>	
		<odin:textEdit property="aae135" label="身份证" readonly="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="eac001" label="个人编码" readonly="true"></odin:textEdit>
		<odin:dateEdit property="eqz002f" label="签字时间" onchange="changeeqz002()"></odin:dateEdit>
		<odin:textEdit property="aae013" label="备注" ></odin:textEdit>
		<odin:hidden property="aac001"/>
		<odin:hidden property="eqz002"/>		
	</tr>
	</table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

