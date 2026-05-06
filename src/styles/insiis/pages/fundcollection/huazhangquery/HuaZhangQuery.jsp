<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>划账明细查询</title>
<odin:head/>

<script type="text/javascript" src="HuaZhangQuery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<tags:SysParam/>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:groupBox title="查询条件">
<table width="100%" align="center" >
<tr>
	<odin:hidden property="aac001"/>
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
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo1"></odin:buttonForToolBar> 	
 			<odin:separator />
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="380"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="eab001" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="eac001" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac003"/>
			  	<odin:gridDataCol name="aac007" />
			  	<odin:gridDataCol name="gl" />
			  	<odin:gridDataCol name="aae140" />
			  	<odin:gridDataCol name="dwdzje" />
			  	<odin:gridDataCol name="aae058" />
			  	<odin:gridDataCol name="hzbl" />
			  	<odin:gridDataCol name="hzje" />
				<odin:gridDataCol name="aae228" />
				<odin:gridDataCol name="aae079" isLast="true"/>
				
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				
			    <odin:gridColumn  header="单位编码"  dataIndex="eab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aae044" width="150"/>
				<odin:gridColumn  header="手册号" dataIndex="eac001" width="80"/>
				<odin:gridColumn  header="身份证" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003"  width="60"/>
				<odin:gridColumn  header="参加工作时间" dataIndex="aac007" width="80"/>
				<odin:gridColumn  header="工龄" dataIndex="gl" width="40"/>
				<odin:gridColumn  header="险种" dataIndex="aae140" editor="select" width="80"/>
				<odin:gridColumn  header="单位到账金额" dataIndex="dwdzje"  width="60"/>
				<odin:gridColumn  header="个人到账金额" dataIndex="aae058"  width="60"/>
				<odin:gridColumn  header="划账比例" dataIndex="hzbl" width="40"/>
				<odin:gridColumn  header="划账金额" dataIndex="hzje" width="50"/>
				<odin:gridColumn  header="划账时间" dataIndex="aae228" width="60"/>
				<odin:gridColumn  header="到账时间" dataIndex="aae079" width="60" isLast="true"/>
				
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

