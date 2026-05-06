<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本档案信息查询</title>
<odin:head/>

<script type="text/javascript" src="RetireBasicInfoQuery.js"></script>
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

<table width="100%" align="center" >
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs>  
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="aic161" />
			  	<odin:gridDataCol name="aic162" />
			  	<odin:gridDataCol name="eae007" />
			  	<odin:gridDataCol name="month" />
			  	<odin:gridDataCol name="salary" />
			  	<odin:gridDataCol name="salary1" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="aae005" />
				<odin:gridDataCol name="eac101" />
				<odin:gridDataCol name="aae006" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="aac001" width="100" hidden="true"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="80"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161" editor="select" width="80"/>
				<odin:gridColumn  header="退休日期" dataIndex="aic162" width="70"/>
				<odin:gridColumn  header="享受开始年月" dataIndex="eae007" width="80"/>
				<odin:gridColumn  header="缴费年限" dataIndex="month" width="80"/>
				<odin:gridColumn  header="退休工资" dataIndex="salary" width="60"/>
				<odin:gridColumn  header="退休工资(统筹内)" dataIndex="salary1" width="100"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
				<odin:gridColumn  header="联系电话" dataIndex="aae005" width="80" />
				<odin:gridColumn  header="手机" dataIndex="eac101" width="80" />
				<odin:gridColumn  header="地址" dataIndex="aae006" width="200" isLast="true"/>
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

