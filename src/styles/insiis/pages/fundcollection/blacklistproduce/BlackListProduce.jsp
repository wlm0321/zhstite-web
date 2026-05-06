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
<script type="text/javascript" src="BlackListProduce.js"></script>
<script type="text/javascript" src="getAae002InfoStub.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/blacklistproduce/SaveAction.do?method=save" method="post">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<odin:groupBox title="业务期输入">
   <table width="100%">
	<tr>
		<odin:dateEdit property="aae002" label="业务期" required="true" format="Ym"/>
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

