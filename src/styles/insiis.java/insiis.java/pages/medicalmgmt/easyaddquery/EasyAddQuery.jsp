<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>大病无忧补资费用查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="EasyAddQuery.js"></script>

	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="onQuery"
			iconCls="iconToolBarBtnQuery" />
		<odin:buttonForToolBar text="" isLast="true" />
	</odin:toolBar>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<br>
	<br>
	<table width="98%">
	<odin:hidden property="aac001" />
		<tr>
			<td><tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys"
				onPersonCleared="qingKong" />
		</tr>
	</table>

	<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar1"
		bbarId="pagetoolbar" title="大病无忧补资费用信息"
		url="/common/pageQueryAction.do?method=query" pageSize="100"
		width="768" height="400">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="ake063" />
			<odin:gridDataCol name="ake064" />
			<odin:gridDataCol name="ake065" />
			<odin:gridDataCol name="ake066" />
			<odin:gridDataCol name="ake067" />
			<odin:gridDataCol name="ake068" />
			<odin:gridDataCol name="ake069" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="姓名" dataIndex="aac003" width="60"
				editor="text" edited="false" />
			<odin:gridColumn header="身份证号" dataIndex="aae135" width="140"
				editor="text" edited="false" />
			<odin:gridColumn header="险种类型" dataIndex="aae140" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="责任一进入额" dataIndex="ake063" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="责任一支付额" dataIndex="ake064" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="责任二a进入额" dataIndex="ake065" width="100"
				editor="number" edited="false" />
			<odin:gridColumn header="责任二b进入额" dataIndex="ake066" width="100"
				editor="number" edited="false" />
			<odin:gridColumn header="责任二c进入额" dataIndex="ake067" width="100"
				editor="number" edited="false" />
			<odin:gridColumn header="责任二支付额" dataIndex="ake068" width="100"
				editor="number" edited="false" />
			<odin:gridColumn header="大病无忧支付额" dataIndex="ake069" width="100"
				editor="number" edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>
	</odin:editgrid>

	<script type="text/javascript">
 
</script>
</odin:base>
</body>
</html>
<tags:SysParam />



