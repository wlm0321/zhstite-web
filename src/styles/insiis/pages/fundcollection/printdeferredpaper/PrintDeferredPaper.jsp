<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>中断补缴单</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PrintDeferredPaper.js"></script>
<script type="text/javascript" src="searchStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/printdeferredpaper/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="查询信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch" required="true"/>
				
			</tr>
			<tr>
				<odin:dateEdit property="aae002" label="业务年月" format="Ym"  required="true"></odin:dateEdit>
				<odin:select property="eab023" label="地税分局" codeType="EAB023" required="true"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	
<div id="div_grid1"></div>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="增加" iconCls="remove" isLast="true" cls="x-btn-text-icon"  tooltip="增加" handler="addrow"></odin:buttonForToolBar>

</odin:toolBar> 
	
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz312" codeType="AAZ312" filter=" aaa105='zdbjd'"></odin:gridSelectColJs>
	<odin:editgrid property="grid" topBarId="myToolBar" applyTo="div_grid1" isFirstLoadData="false" autoFill="false" forceNoScroll="false" width="780" height="320">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aae002"></odin:gridDataCol>
			<odin:gridDataCol name="aae140"></odin:gridDataCol>
			<odin:gridDataCol name="aae312"></odin:gridDataCol>

			<odin:gridDataCol name="aaz313" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn header="selectall" gridName="grid" dataIndex="check" width="40"  editor="checkbox" edited="true" />
			<odin:gridColumn dataIndex="aae002" header="业务期"  width="120" edited="false" editor="text"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" header="险种"  width="120" codeType="AAE140" edited="true" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz312" header="补缴部分" editor="select" codeType="AAZ312" filter=" aaa105='zdbjd'" edited="true" width="120"></odin:gridColumn>
			
			<odin:gridColumn dataIndex="aaz313" header="补缴金额" width="100" edited="true" editor="number" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

