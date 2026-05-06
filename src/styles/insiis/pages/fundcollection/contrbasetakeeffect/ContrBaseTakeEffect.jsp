<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>年度缴费基数启用</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ContrBaseTakeEffect.js"></script>
<script type="text/javascript" src="getOrgInfoStub.js"></script>
<script type="text/javascript" src="takeeffectContrBaseStub.js"></script>
</head>
<body>
<odin:base>
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="启用(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="启用信息">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="year" label="年度" format="Y" onchange="Search()"></odin:dateEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:editgrid property="grid" width="782" height="360">
		<odin:gridDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aaz001"></odin:gridDataCol>
			<odin:gridDataCol name="aae044" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="check" header="选择" editor="checkbox" width="10"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae044" header="单位名称" width="90" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:base>
</body>
</html>

