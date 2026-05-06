<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地单位参保登记</title>
<odin:head/>
<script type="text/javascript" src="LandtransOrgInsureReg.js"></script>
<script type="text/javascript" src="createEab001Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtransorginsurereg/SaveAction.do?method=save" method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br><br>
<odin:groupBox title="单位信息">
	<table width="97%" border="0" cellpadding="0" cellspacing="0">
		<tr>
		    <odin:select property="eab009" label="所在镇"  codeType="EAB009" onchange="filterEaz114" required="true"/>
		    <odin:select property="eaz114" label="所在村"  codeType="EAZ114" width="420" required="true"/>
	    </tr>
	    <tr>
		    <odin:textEdit property="eab001" label="单位编码" maxlength="10" required="true"/>
		    <odin:textEdit property="aae044" label="单位名称" maxlength="50" onchange="check()" width="420" required="true"/>
	    </tr>
	    </table>
	 <table width="97%" border="0" cellpadding="0" cellspacing="0">
	    <tr>
		     <odin:textEdit property="aae004" label="&nbsp;联系人" maxlength="20" required="true"/>
		     <odin:textEdit property="aae005" label="联系电话" maxlength="20"/>
	         <odin:textEdit property="aae007" label="邮编" value="322000" maxlength="6"/>
	    </tr>
    </table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>



