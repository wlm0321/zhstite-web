<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保特殊人员批量缴费核定</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="JubaoSpecialBatchFundCalc.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/jubaospecialbatchfundcalc/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar   text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="批量生成缴费数据" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="单位">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="eab009" codeType="EAB009" label="乡镇街道"></odin:select>
				<tags:BasicCorpInfoSimple selectSuccess="orgSucc" selectFailure="orgSearch"/>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="grid" title="参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false"
		width="782" height="400" url="/com/insigma/siis/local/module/suburbiamgmt/jubaospecialbatchfundcalc/SearchPersonInfoAction.do?method=searchPersonInfo">
		<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="aac033"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="160"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="50" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" header="出生日期" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac033" header="参保时间" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="160" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
</odin:form>
</odin:base>
</body>
</html>

