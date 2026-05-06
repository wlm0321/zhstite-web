<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>密码修改查询</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PasswordChangeQuery.js"></script>
<script type="text/javascript" src="getPswChangeInfoStub.js"></script>
</head>
<body>
<odin:base>
	<tags:ShortcutKey/>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query"
			iconCls="iconToolBarBtnQuery" isLast="true"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
   <tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
   <odin:hidden property="aae135"/>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
			    <tags:BasicCorpInfoSimple/>
			</tr>
			<tr>
				<odin:dateEdit property="changedate" label="修改时间"></odin:dateEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:grid property="grid" width="782" height="400" title="密码修改信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="eab001"></odin:gridDataCol>
			<odin:gridDataCol name="aae044"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="type"></odin:gridDataCol>
			<odin:gridDataCol name="o_psw"></odin:gridDataCol>
			<odin:gridDataCol name="n_psw"></odin:gridDataCol>
			<odin:gridDataCol name="changedate" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="eab001" width="80" header="单位编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae044" width="100" header="单位名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" width="50" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" width="150" header="身份证"></odin:gridColumn>
			<odin:gridColumn dataIndex="type" width="50" header="修改类型"></odin:gridColumn>
			<odin:gridColumn dataIndex="o_psw" width="80" header="老密码"></odin:gridColumn>
			<odin:gridColumn dataIndex="n_psw" width="80" header="新密码"></odin:gridColumn>
			<odin:gridColumn dataIndex="changedate" width="80" header="修改时间" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:base>
</body>
</html>

