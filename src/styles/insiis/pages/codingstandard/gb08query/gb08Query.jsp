<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>门诊慢性病病种信息查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="gb08Query.js"></script>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="gah001" label="病种代码" size="20" />
						<odin:textEdit property="gah002" label="病种类别" size="20" />
						<odin:textEdit property="gah003" label="病种名称" size="20" />
						<td align="right" colspan="1"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="grid1" autoFill="false"
		title="门诊慢性病病种信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="500"
		width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gah001" />
			<odin:gridDataCol name="gah002" />
			<odin:gridDataCol name="gah003" />
			<odin:gridDataCol name="gah004" />
			<odin:gridDataCol name="gah005" />
			<odin:gridDataCol name="gah006" />
			<odin:gridDataCol name="gah007" />
			<odin:gridDataCol name="gah008" />
			<odin:gridDataCol name="gah009" />
			<odin:gridDataCol name="gah010" />
			<odin:gridDataCol name="gah011" />
			<odin:gridDataCol name="gah012" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="病种代码" dataIndex="gah001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="病种类别" dataIndex="gah002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="病种名称" dataIndex="gah003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="病种内涵" dataIndex="gah004" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="地方病种代码" dataIndex="gah005" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方病种名称" dataIndex="gah006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="覆盖范围" dataIndex="gah007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="生效日期" dataIndex="gah008" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="失效日期" dataIndex="gah009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="是否有效" dataIndex="gah010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="覆盖范围" dataIndex="gah011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="备注" dataIndex="gah012" width="80"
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

