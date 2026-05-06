<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位划账明细查询</title>
<odin:head/>

<script type="text/javascript" src="OrgHuaZhangQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<tags:SysParam/>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:groupBox title="查询条件">
<table width="100%" align="center" >
<tr>
  	<tags:BasicCorpInfoSimple selectFailure="orgSearch" dispWidth="300"/>
</tr>
<tr>
    <odin:dateEdit property="aae002" label="业务年月" format="Ym"/>
    <odin:select property="aae140" label="险种"  codeType="aae140" />
    <odin:select property="aab019" label="单位性质"  codeType="aab019" />  
</tr>

</table>
</odin:groupBox>
<table width="100%" align="center" >
<tr>
	<td>
		<odin:gridSelectColJs name="aae140" codeType="aae140" ></odin:gridSelectColJs>  
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="380"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="eab001" />
				<odin:gridDataCol name="aae044" />
			  	<odin:gridDataCol name="aae140" />
			  	<odin:gridDataCol name="aae020" />
			  	<odin:gridDataCol name="aae022" />
				<odin:gridDataCol name="aae021" />
				<odin:gridDataCol name="aae023" isLast="true"/>
				
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="单位ID"  dataIndex="aaz001" hidden="true"/>
			    <odin:gridColumn  header="单位编码"  dataIndex="eab001" width="80"/>
				<odin:gridColumn  header="单位名称" dataIndex="aae044" width="150"/>
				<odin:gridColumn  header="险种" dataIndex="aae140" editor="select" width="80"/>
				<odin:gridColumn  header="单位部分到账金额" dataIndex="aae020"  width="110"/>
				<odin:gridColumn  header="个人部分到账金额" dataIndex="aae022"  width="110"/>
				<odin:gridColumn  header="单位部分划账金额" dataIndex="aae021" width="110"/>
				<odin:gridColumn  header="个人部分划账金额" dataIndex="aae023" width="110" isLast="true"/>
				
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

