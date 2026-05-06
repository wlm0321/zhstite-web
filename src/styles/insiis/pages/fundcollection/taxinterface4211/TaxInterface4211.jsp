<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>发送地税</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="TaxInterface4211.js"></script>
<script type="text/javascript" src="send4211Stub.js"></script>
<script type="text/javascript" src="getDsqybmStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="取入库数" handler="save1" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
	<odin:groupBox title="">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				
				<tags:BasicCorpInfoSimple selectSuccess="orgSearch"/>
				
				<odin:hidden property="linkid"/>
				<odin:hidden property="aac001"/>
			</tr>
			<tr>
				<odin:textEdit label="地税编码"  property="dsqybm"></odin:textEdit>
			    <odin:dateEdit label="开始时间" property="aae030" format="Ymd"/>
				<odin:dateEdit label="结束时间" property="aae031" format="Ymd"/>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridWithPagingTool property="grid" title="" isFirstLoadData="false" autoFill="false" forceNoScroll="false"
		width="782" height="400" url="/com/insigma/siis/local/module/fundcollection/taxinterface4211/SearchPersonInfoAction.do?method=searchPersonInfo">
		<odin:gridJsonDataModel id="bm" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="bm"></odin:gridDataCol>
			<odin:gridDataCol name="mc"></odin:gridDataCol>
			<odin:gridDataCol name="dsqybm" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>

			<odin:gridColumn dataIndex="bm" header="单位(个人)编码" width="140"></odin:gridColumn>
			<odin:gridColumn dataIndex="mc" header="单位(个人)名称" width="320"></odin:gridColumn>
			<odin:gridColumn dataIndex="dsqybm" header="地税编码" width="200" isLast="true"></odin:gridColumn>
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

