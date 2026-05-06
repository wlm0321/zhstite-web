<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费审核发财政信息</title>
<odin:head/>
<script type="text/javascript" src="PayCostAuditing.js"></script>
<script type="text/javascript" src="loadInsureInfoStub.js"></script>
<script type="text/javascript" src="getInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script><tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/paycostauditing/SaveAction.do?method=save" method="post">
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<!--<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>-->
<!--<odin:keyMap property="testAddKey">-->
<!--	<odin:keyMapItem key="Q" alt="true" fn="doQuery" isLast="true"></odin:keyMapItem>-->
<!--</odin:keyMap>-->
<!--<tags:SysParam/>-->

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
<!--	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>-->
	<odin:buttonForToolBar isLast="true" text="确定(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	   <odin:groupBox title="查询条件">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>
				<odin:hidden property="aab004_1" />
				<odin:hidden property="aab001_1" />
				<odin:hidden property="aaa121"/>
				<odin:hidden property="aaz002"/>
				<odin:hidden property="aac001" value="0"/>
				<tags:BasicCorpInfoSimple selectSuccess="orgSucc" />
			</tr>
			<tr>
<!--					<odin:textEdit property="eac132" label="组" />-->
<!--					<odin:textEdit property="aae135_2" label="身份证号码" />-->
<!--					<td  ><odin:button  handler="query" text="查询"  property="s1"/></td>-->
			</tr>
		   </table>	
		</odin:groupBox>
<table width="100%" align="center" >
	<tr>   
</tr>
<odin:hidden property="aac001"/>
<tr>
	<td>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic030" codeType="eic030" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic031" codeType="eic031" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae011" codeType="aae011" ></odin:gridSelectColJs> 
		
		<odin:gridSelectColJs name="aae135" codeType="AAE135" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		
		<odin:toolBar property="myToolBar">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	
		
		<odin:gridWithPagingTool property="grid" topToolBar="myToolBar" title="查询结果" pageSize="50" rowDbClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aaz001"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289"></odin:gridDataCol>
			<odin:gridDataCol name="aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="eac132"></odin:gridDataCol>
			<odin:gridDataCol name="aae024"></odin:gridDataCol>
			<odin:gridDataCol name="aaz159"  isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="40"></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" header="户号" width="120" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="180"  editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"  edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac132" header="组" width="60"   ></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz001" hidden="true" header="单位ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz157" hidden="true" header="人员保险明细ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz159" hidden="true" header="人员参保ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289"  header="缴费档次"  editor="select" codeType="AAZ289"  width="80" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae024" isLast="true" header="政府补贴"   width="80" ></odin:gridColumn>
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
	});
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

