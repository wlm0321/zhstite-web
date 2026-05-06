<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>大病补差费用查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="SeriousIllAddQuery.js"></script>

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
		<tr>
			<td><tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys"
				onPersonCleared="qingKong" /> <odin:groupBox title="查询信息">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:dateEdit property="aae030" label="开始日期" size="15"
							onkeydown="doTab(this)" onblur="doTime(this)" />
						<odin:dateEdit property="aae031" label="结束日期" size="15"
							onkeydown="doTab(this)" onblur="doAae031(this)" />
						<odin:textEdit label="结算流水号" property="aaz216" size="15"></odin:textEdit>
						<odin:hidden property="aac001" />
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridSelectColJs name="aka030" codeType="aka030" />
	<odin:gridSelectColJs name="aka130" codeType="aka130" />
	<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar1"
		bbarId="pagetoolbar" title="大病补差费用信息"
		url="/common/pageQueryAction.do?method=query" pageSize="100"
		width="768" height="400">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aka030" />
			<odin:gridDataCol name="aka130" />
			<odin:gridDataCol name="aaz107" />
			<odin:gridDataCol name="aae044" />
			<odin:gridDataCol name="aaz216" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae031" />
			<odin:gridDataCol name="ake010" />
			<odin:gridDataCol name="akc264" />
			<odin:gridDataCol name="ekc017" />
			<odin:gridDataCol name="eke133" />
			<odin:gridDataCol name="eke145" />
			<odin:gridDataCol name="eke045" />
			<odin:gridDataCol name="eke233" />
			<odin:gridDataCol name="eke245" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="结算类型" dataIndex="aka030" width="80"
				codeType="aka030" editor="select" edited="false" />
			<odin:gridColumn header="报销类型" dataIndex="aka130" width="80"
				codeType="aka130" editor="select" edited="false" />
			<odin:gridColumn header="社保定点医疗机构编码" dataIndex="aaz107" width="100"
				editor="number" edited="false" />
			<odin:gridColumn header="定点医疗机构名称" dataIndex="aae044" width="160"
				editor="text" edited="false" />
			<odin:gridColumn header="门诊/住院流水号" dataIndex="aaz216" width="120"
				editor="number" edited="false" />
			<odin:gridColumn header="入院日期" dataIndex="aae030" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="出院日期" dataIndex="aae031" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="结算日期" dataIndex="ake010" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="总费用" dataIndex="akc264" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="大病保险进入金额" dataIndex="ekc017" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="大病支付金额" dataIndex="eke133" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="救助进入额度" dataIndex="eke145" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="医疗救助" dataIndex="eke045" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="大病补待遇金额" dataIndex="eke233" width="120"
				editor="number" edited="false" />
			<odin:gridColumn header="退救助金额" dataIndex="eke245" width="80"
				editor="number" edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>
	</odin:editgrid>

	<script type="text/javascript">
 
Ext.onReady(function(){
	document.all.aae030.value='2021-01-01';
	document.all.aae031.value='2021-03-31';
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />



