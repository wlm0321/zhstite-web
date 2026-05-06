<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RevokeUp.js"></script>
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
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/transfer/revoke/SaveAction.do?method=save" method="post">
<odin:groupBox title="信息">
	<table>
		<tr>
			<odin:select property="kind" label="业务类型" codeType="BPTYWLX" required="true"></odin:select>			
			<odin:select property="aab299" label="撤销接受方行政区划" codeType="AAA027" required="true"></odin:select>
			<odin:select property="aab301" label="撤销方地行政区划" codeType="AAA027" value="330499"></odin:select>
		</tr>
		<tr>
			<odin:dateEdit property="aae036f" label="经办时间" onchange="setAae036()"></odin:dateEdit>			
			<odin:textEdit property="aaz345" label="被撤销业务系统跟踪号" required="true"></odin:textEdit>
			<odin:textEdit property="aae186" label="撤销原因"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae011" label="经办人" value="<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>"></odin:textEdit>
			<odin:select property="aae803" label="业务环节编码" codeType="AAE803" required="true"></odin:select>
			<odin:hidden property="aae036"/>
			<odin:textEdit property="aae013" label="备注"></odin:textEdit>
		</tr>
	</table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

