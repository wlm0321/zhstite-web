<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache");
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="TemporaryContactLetter.js"></script>
<script type="text/javascript" src="seleInfoStub.js"></script>
<script type="text/javascript" src="checkStub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/transfer/temporaryContactLetter/SaveAction.do?method=save" method="post">
	<tags:BasicEmpInfo onPersonSelected="setInfo" onPersonCleared=""/>
	<odin:groupBox title="人员基本信息" property="personel">
		<table>
			<tr>
				<odin:textEdit property="aac003" label="姓名" required="true"></odin:textEdit>
				<odin:select property="aac004" label="性别" codeType="AAC004" required="true"></odin:select>
				<odin:textEdit property="aac001" label="临时原个人编号" required="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit property="aac002" label="社会保障号" required="true"></odin:textEdit>			
			</tr>
		</table>
	</odin:groupBox>
	<odin:groupBox title="转移信息" property="transferInfo">
		<table>
			<tr>
				<odin:textEdit property="aae270" label="临时账户联系函"></odin:textEdit>
				<odin:textEdit property="aab300" label="转出地社保名"></odin:textEdit>
				<odin:textEdit property="aae005" label="转出地社保联系电话"></odin:textEdit>
				
			</tr>
			<tr>
				<odin:select property="aab301" label="转出地行政区划" codeType="AAA027" value="330499"></odin:select>
				<odin:select property="aab299" label="转入地行政区划" codeType="AAA027"></odin:select>
				<odin:dateEdit property="aae036f" label="经办时间" required="true" onchange="changeaae036()"></odin:dateEdit>	
				<odin:hidden property="aae036"/>
			</tr>
			<tr>		
				<odin:textEdit property="aae011" label="经办人" required="true" value="<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>"></odin:textEdit>
				<odin:textarea property="aae013" label="备注" colspan="4"></odin:textarea>			
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

