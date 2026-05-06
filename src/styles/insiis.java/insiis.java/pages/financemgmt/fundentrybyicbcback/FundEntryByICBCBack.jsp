<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工行代征到账回退</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getFundEntryByICBCBStub.js"></script>
<script type="text/javascript" src="FundEntryByICBCBack.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/financemgmt/fundentrybyicbcback/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
	<odin:groupBox title="工行代征到账回退">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="ead184" label="受理号" ></odin:textEdit>
				<odin:hidden property="ead001"/>
				<odin:textEdit property="aac003" label="交款人姓名(单位)" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae135" label="身份证号码(单位编码)" readonly="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:select property="aae140" label="险种" codeType="AAE140" readonly="true"></odin:select>
				<odin:textEdit property="eaz106" label="交款金额" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae079" label="到账时间" readonly="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit property="aae008b" label="银行行号" readonly="true"></odin:textEdit>
				<odin:textEdit property="ead187" label="网点" readonly="true"></odin:textEdit>
				<odin:textEdit property="ead188" label="柜员号" readonly="true"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	</td>
</tr>
</table>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

