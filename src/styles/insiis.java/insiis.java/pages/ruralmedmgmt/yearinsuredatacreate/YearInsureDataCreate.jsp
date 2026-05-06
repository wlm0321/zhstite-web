<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>所有人员年度业务数据生成</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="YearInsureDataCreate.js"></script>
</head>
<body>
<odin:base>
	<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/yearinsuredatacreate/SaveAction.do?method=save">
		<br><table><tr><td height="8"></td></tr></table>
		<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar isLast="true" text="生成(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:groupBox title="">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year%>" readonly="true"></odin:dateEdit>
				<odin:select property="eab009" label="镇街" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'"></odin:select>
			</tr>
			<tr>
				<odin:textEdit property="dae" label="参保大额人数" readonly="true"></odin:textEdit>
				<odin:textEdit property="xiaoe" label="参保小额人数" readonly="true"></odin:textEdit>
			</tr>
		</table>
		</odin:groupBox>
	</odin:form>
</odin:base>
</body>
</html>

