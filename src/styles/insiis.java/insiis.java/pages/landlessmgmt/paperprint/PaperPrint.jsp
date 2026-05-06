<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地养老手册打印</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PaperPrint.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true"  text="打印" handler="print" iconCls="iconToolBarBtnAdd"/>
</odin:toolBar>
	<odin:groupBox title="单位">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="aac001"/>
				<tags:BasicCorpInfoSimple selectSuccess="orgSucc" selectFailure="orgSearch"/>
			</tr>
		</table>
	</odin:groupBox>
	<div id="div_grid1"></div>
	<odin:toolBar property="myToolBar">
  		<odin:separator />
 	 	<odin:buttonForToolBar text="全选" iconCls="remove"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  		<odin:separator />
 		 <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
	</odin:toolBar> 
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="grid" title="参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false" topToolBar="myToolBar" applyTo="div_grid1"
		width="782" height="360" url="/com/insigma/siis/local/module/landlessmgmt/paperprint/SearchPersonInfoAction.do?method=searchPersonInfo">
		<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="aae041"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="check" header="选择" width="40" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="120"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="160"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="40" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" header="出生日期" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae041" header="参保时间" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="100" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
</odin:base>
</body>
</html>

