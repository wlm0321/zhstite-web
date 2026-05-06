<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>预发人员信息查询</title>
<odin:head/>

<script type="text/javascript" src="RetireAdvanceInfoQuery.js"></script>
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

<tags:BasicEmpInfo onPersonSelected="canBenefitPause"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="查询" handler="doQuery"/>
</odin:toolBar>

<table width="100%" align="center" >
<tr>
	<td>
	   <odin:groupBox title="查询条件">
		   	<table width="98%"  cellpadding="0" cellspacing="0" >	
		   	<odin:tabLayOut/>	   	
		   		<tr>					
					<odin:textEdit property="aae001" label="年度"/> 
					<odin:select property="aaa111" label="专管员" codeType="AAA111" filter=" aaa102 in ('0','1','2')"/> 
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>
<odin:hidden property="aac001"/>
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="eic071" codeType="eic071" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eic072" codeType="eic072" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs> 
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar>
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			grouping="true" groupCol="hz" counting="true" sm="row" width="780" height="520"  pageSize="3000" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="hz" /> 
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />				
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aac004"/>
			  	<odin:gridDataCol name="month" />
			  	<odin:gridDataCol name="aae116" />
			  	<odin:gridDataCol name="aic161" />
			  	<odin:gridDataCol name="aic162" />
			  	<odin:gridDataCol name="yfje" type="float"/>
			  	<odin:gridDataCol name="salary" type="float"/>
			  	<odin:gridDataCol name="yzylj" type="float"/>
			  	<odin:gridDataCol name="bfje" type="float"/>
			  	<odin:gridDataCol name="ffze" type="float"/>
			  	<odin:gridDataCol name="eic072" />
			  	<odin:gridDataCol name="eic071" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aac001" width="50" hidden="true"/>
				<odin:gridColumn  header=""  dataIndex="aaz001" width="50" hidden="true"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			    <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
			    <odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
			    <odin:gridColumn  header="性别" dataIndex="aac004" editor="select" width="35"/>
				<odin:gridColumn  header="累计缴费年限" dataIndex="month" width="80"/>
				<odin:gridColumn  header="发放状态" dataIndex="aae116" editor="select" width="60"/>
				<odin:gridColumn  header="退休类别" dataIndex="aic161" editor="select" width="80"/>
				<odin:gridColumn  header="退休时间" dataIndex="aic162" width="60"/>
				<odin:gridColumn  header="预发金额" dataIndex="yfje" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
				<odin:gridColumn  header="计发金额" dataIndex="salary" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
				<odin:gridColumn  header="月增养老金" dataIndex="yzylj" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
				<odin:gridColumn  header="补发金额" dataIndex="bfje" width="100" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>
				<odin:gridColumn  header="特殊工种一次性补贴" dataIndex="ffze" width="200" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender"/>	
				<odin:gridColumn  header="人员类别" dataIndex="eic072" editor="select" width="100" />
				<odin:gridColumn  header="低保标志" dataIndex="eic071" editor="select" width="100" isLast="true"/>			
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

<script>
	Ext.onReady(function(){
		document.all.aae001.value=SysParam.pyym.toString().substring(0,4);
	});	
</script>

</odin:base>
</body>
</html>

