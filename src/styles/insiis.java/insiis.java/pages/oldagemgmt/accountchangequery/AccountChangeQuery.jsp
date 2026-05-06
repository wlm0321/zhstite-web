<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员帐号修改查询</title>
<odin:head/>

<script type="text/javascript" src="AccountChangeQuery.js"></script>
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
	<odin:dateEdit property="bgAae002" label="业务期" format="Ym"/>
	<odin:dateEdit property="edAae002" label="-" format="Ym"/>
	<td width="40"></td><TD><odin:button handler="doQuery" text="查询"/></TD>
</tr>
</table>

<table width="100%" align="center" >
<tr>
	<td>
		<odin:gridSelectColJs name="lyh" codeType="aae008" ></odin:gridSelectColJs>  
		<odin:gridSelectColJs name="xyh" codeType="aae008" ></odin:gridSelectColJs> 
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar>	
		</odin:toolBar>
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470" pageSize="500"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="operatorname" />
				<odin:gridDataCol name="aae015" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aab001" />
				<odin:gridDataCol name="aab004" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aic162" />		  
			  	<odin:gridDataCol name="lzh" />
			  	<odin:gridDataCol name="xzh" /> 
			  	<odin:gridDataCol name="ldz" />
			  	<odin:gridDataCol name="xdz" />
			  	<odin:gridDataCol name="lyh" />
			  	<odin:gridDataCol name="xyh" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header=""  dataIndex="aac001" width="100" hidden="true"/>
				<odin:gridColumn  header="操作员" dataIndex="operatorname" width="50"/>
				<odin:gridColumn  header="操作时间" dataIndex="aae015" width="120"/>
				<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004" width="200"/>
				<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="退休日期" dataIndex="aic162" width="70"/>
				<odin:gridColumn  header="修改前帐号" dataIndex="lzh" width="150"/>
				<odin:gridColumn  header="修改后帐号" dataIndex="xzh" width="150" />
				<odin:gridColumn  header="修改前地址" dataIndex="ldz" width="150"/>
				<odin:gridColumn  header="修改后地址" dataIndex="xdz" width="150" />
				<odin:gridColumn  header="修改前银行" dataIndex="lyh"  editor="select" width="80"/>
				<odin:gridColumn  header="修改后银行" dataIndex="xyh"  editor="select" width="80"  isLast="true"/>
				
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
		document.all.bgAae002.value=SysParam.pyym;
		document.all.edAae002.value=SysParam.pyym;
	});
</script>

</odin:base>
</body>
</html>

