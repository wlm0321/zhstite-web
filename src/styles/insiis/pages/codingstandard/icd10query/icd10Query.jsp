<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>ICD10查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="icd10Query.js"></script>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="gap010" label="诊断代码" size="20" />
						<odin:textEdit property="gap011" label="诊断名称" size="20" />
						<td align="right" colspan="1"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="grid1" autoFill="false"
		title="ICD10信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="500"
		width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gap001" />
			<odin:gridDataCol name="gap002" />
			<odin:gridDataCol name="gap003" />
			<odin:gridDataCol name="gap004" />
			<odin:gridDataCol name="gap005" />
			<odin:gridDataCol name="gap006" />
			<odin:gridDataCol name="gap007" />
			<odin:gridDataCol name="gap008" />
			<odin:gridDataCol name="gap009" />
			<odin:gridDataCol name="gap010" />
			<odin:gridDataCol name="gap011" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="章" dataIndex="gap001" width="50"
				editor="text" edited="false" />
			<odin:gridColumn header="章代码范围" dataIndex="gap002" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="章的名称" dataIndex="gap003" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="节代码范围" dataIndex="gap004" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="节名称" dataIndex="gap005" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="类目代码" dataIndex="gap006" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="类目名称" dataIndex="gap007" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="亚目代码" dataIndex="gap008" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="亚目名称" dataIndex="gap009" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="诊断代码" dataIndex="gap010" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="诊断名称" dataIndex="gap011" width="200"
				editor="text" edited="false" isLast="ture" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
         {data:[]}
  </odin:gridJsonData>
	</odin:gridWithPagingTool>

</odin:base>

</body>
</html>

<tags:SysParam />

