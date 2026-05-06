<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员本月发放明细查询</title>
<odin:head/>

<script type="text/javascript" src="BenefitPayDetailQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/basejs/insiis_sys.js"></script>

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
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs>
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>	
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="475"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="aac006"/>
			  	<odin:gridDataCol name="aac007"/>
			  	<odin:gridDataCol name="eae003"/>
			  	<odin:gridDataCol name="aic162"/>
			  	<odin:gridDataCol name="eac046" />
			  	<odin:gridDataCol name="eac063" />
			  	<odin:gridDataCol name="aae008" />
			  	<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="aac001" width="100" hidden="true"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" editor="select" edited="false" codeType="aac004" width="35"/>
				<odin:gridColumn  header="出生日期" dataIndex="aac006" width="60"/>
				<odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="90"/>
				<odin:gridColumn  header="待遇类别" dataIndex="eae003" editor="select" edited="false" codeType="eae003" width="90"/>
				<odin:gridColumn  header="离退休日期" dataIndex="aic162" width="80"/>
				<odin:gridColumn  header="发放金额" dataIndex="eac046" width="60"/>
				<odin:gridColumn  header="补发金额" dataIndex="eac063" width="60"/>
				<odin:gridColumn  header="发放银行" dataIndex="aae008" editor="select" edited="false" width="60"/>
				<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="140"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="90"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200" isLast="true"/>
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

