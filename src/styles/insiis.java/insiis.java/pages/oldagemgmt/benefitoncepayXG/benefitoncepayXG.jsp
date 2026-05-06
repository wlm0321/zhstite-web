<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老死亡时间修改</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="benefitoncepayXG.js"></script>
<script type="text/javascript" src="getIc05Stub.js"></script>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitoncepayXG/SaveAction.do?method=Save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询(<U>C</U>)"  handler="sele" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:groupBox title="修改信息">
	<table>
		<tr>
		<odin:hidden property="aaz308"/> 
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="aae135"/>
		<odin:hidden property="eac001"/>
		<odin:select property="aae140" label="险种" codeType="AAE140" value="10"></odin:select>
		<odin:dateEdit property="eac157" label="死亡时间" required="true"></odin:dateEdit>
		<odin:dateEdit property="aae042" label="终止时间" readonly="true" ></odin:dateEdit>
		<tr>
	</table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>


