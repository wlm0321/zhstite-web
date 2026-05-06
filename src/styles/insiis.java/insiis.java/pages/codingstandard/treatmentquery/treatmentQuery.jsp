<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>国家诊疗项目查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="treatmentQuery.js"></script>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="gao001" label="诊疗代码" size="20" />
						<odin:textEdit property="gao002" label="诊疗名称" size="20" />
						<td align="right" colspan="1"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="grid1" autoFill="false"
		title="医保诊疗项目信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="500"
		width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gao001" />
			<odin:gridDataCol name="gao002" />
			<odin:gridDataCol name="gao003" />
			<odin:gridDataCol name="gao004" />
			<odin:gridDataCol name="gao005" />
			<odin:gridDataCol name="gao006" />
			<odin:gridDataCol name="gao007" />
			<odin:gridDataCol name="gao008" />
			<odin:gridDataCol name="gao009" />
			<odin:gridDataCol name="gao010" />
			<odin:gridDataCol name="gao011" />
			<odin:gridDataCol name="gao012" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="国家医疗服务项目代码" dataIndex="gao001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家医疗服务项目名称" dataIndex="gao002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方医疗服务项目代码" dataIndex="gao003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方医疗服务项目名称" dataIndex="gao004" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方医疗服务项目医保代码" dataIndex="gao005" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方医疗服务项目医保名称" dataIndex="gao006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方医疗服务项目医保分类" dataIndex="gao007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="项目内涵" dataIndex="gao008" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="除外内容" dataIndex="gao009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="计价单位" dataIndex="gao010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="项目说明" dataIndex="gao011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="备注" dataIndex="gao012" width="80"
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

