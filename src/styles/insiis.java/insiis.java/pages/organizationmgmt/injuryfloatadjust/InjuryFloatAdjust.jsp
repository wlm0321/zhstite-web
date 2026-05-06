<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生成医保欠费黑名单</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InjuryFloatAdjust.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/injuryfloatadjust/SaveAction.do?method=save"
		method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="生成(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<odin:groupBox title="工伤浮动费率调整年度">
   <table width="100%">
	<tr>
		<odin:dateEdit property="aae001" label="年度" required="true" format="Y"/>
		<odin:textEdit property="notFloatStandard" label="基准费率小于等于不浮动" required="true" value="0.005"/>
	</tr>
   </table>
</odin:groupBox>
		<script>

/** 首次载入列表数据开始 */
Ext.onReady(function(){
	initPage();
});
</script>
</odin:form>
</odin:base>
</body>
</html>

