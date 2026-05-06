<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地单位参保登记</title>
<odin:head/>
<script type="text/javascript" src="LandtransOrgInfoAlter.js"></script>
<script type="text/javascript" src="getOrgBasicStub.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:hidden property="aaz001_all"/><!-- 组织ID -->	
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtransorginfoalter/SaveAction.do?method=save" method="post">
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
							<odin:select property="eab009" label="镇街" codeType="EAB009" onchange="queryOrg"/>
							<odin:select property="aaz001" label="单位" size="72" colspan="4" onchange="queryBasic"/>
						</tr>
						<tr> 
				    		<odin:textEdit property="eab001" label="单位编码" readonly="true" />
							<odin:textEdit property="aae044" label="单位名称" readonly="true" size="72" colspan="4" />
							
				    	</tr>	
				   		<tr> 
				    		<odin:hidden property="aae045"/>
							<odin:textEdit property="aae004" label="联系人" />
							<odin:textEdit property="aae005" label="联系电话"/>
						</tr>		   
    </table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>



