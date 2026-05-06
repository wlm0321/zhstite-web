<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>支付数据查询</title>
<odin:head/>

<script type="text/javascript" src="FinancePayQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<table width="100%" align="center" >
<tr>
	<td>
	
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		<odin:hidden property="aac001"/>
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="opseno" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="ead031"/>
				<odin:gridDataCol name="ead185"/>
				<odin:gridDataCol name="ead151"/>
				<odin:gridDataCol name="sum"/>
				<odin:gridDataCol name="ead153"/>
				<odin:gridDataCol name="ead153"/>
				<odin:gridDataCol name="aae013"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="opseno" width="100" hidden="true"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="120"/>
				<odin:gridColumn  header="收支金额" dataIndex="ead031" width="60"/>
				<odin:gridColumn  header="收支时间" dataIndex="ead185" width="120"/>
				<odin:gridColumn  header="凭证号" dataIndex="ead151" width="60"/>
				<odin:gridColumn  header="凭证金额" dataIndex="sum" width="80"/>
				<odin:gridColumn  header="制证日期" dataIndex="ead153" width="60"/>
				<odin:gridColumn  header="备注" dataIndex="aae013" width="150" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</td>
</tr>
	
</table>

</odin:base>
</body>
</html>

