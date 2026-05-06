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
	<script type="text/javascript" src="icd9Query.js"></script>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="gaq009" label="手术操作代码" size="20" />
						<odin:textEdit property="gaq010" label="手术操作名称" size="20" />
						<td align="right" colspan="1"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="grid1" autoFill="false"
		title="ICD9信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="500"
		width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gaq001" />
			<odin:gridDataCol name="gaq002" />
			<odin:gridDataCol name="gaq003" />
			<odin:gridDataCol name="gaq004" />
			<odin:gridDataCol name="gaq005" />
			<odin:gridDataCol name="gaq006" />
			<odin:gridDataCol name="gaq007" />
			<odin:gridDataCol name="gaq008" />
			<odin:gridDataCol name="gaq009" />
			<odin:gridDataCol name="gaq010" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="章" dataIndex="gaq001" width="50"
				editor="text" edited="false" />
			<odin:gridColumn header="章的名称" dataIndex="gaq002" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="类目代码" dataIndex="gaq003" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="类目名称" dataIndex="gaq004" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="亚目代码" dataIndex="gaq005" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="亚目名称" dataIndex="gaq006" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="细目代码" dataIndex="gaq007" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="细目名称" dataIndex="gaq008" width="200"
				editor="text" edited="false" />
			<odin:gridColumn header="手术操作代码" dataIndex="gaq009" width="100"
				editor="text" edited="false" />
			<odin:gridColumn header="手术操作名称" dataIndex="gaq010" width="200"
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

