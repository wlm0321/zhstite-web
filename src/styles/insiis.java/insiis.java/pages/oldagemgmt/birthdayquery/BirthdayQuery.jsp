<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员出生日期不同查询</title>
<odin:head/>

<script type="text/javascript" src="BirthdayQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<tags:SysParam/>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="查询" handler="doQuery1"/>
</odin:toolBar>

<table width="100%" align="center" >
<tr>
	<td>
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="780" height="520"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="rownum" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aac006" />
				<odin:gridDataCol name="aic334" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="序号"  dataIndex="rownum" width="50" />
				<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>				
				<odin:gridColumn  header="身份证"  dataIndex="aae135" width="100"/>
				<odin:gridColumn  header="姓名"  dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="身份证出生日期"  dataIndex="aac006" width="100"/>
				<odin:gridColumn  header="档案出生日期"  dataIndex="aic334" width="100"isLast="true"/>				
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

