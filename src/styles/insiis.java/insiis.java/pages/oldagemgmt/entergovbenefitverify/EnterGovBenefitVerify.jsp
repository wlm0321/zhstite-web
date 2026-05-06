<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>事业中人待遇审核</title>
<odin:head/>

<script type="text/javascript" src="EnterGovBenefitVerify.js"></script>
<script type="text/javascript" src="canEnjoyVerifyBenefitStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body style="overflow-y:hidden;overflow-x:hidden">

<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<span style="position:absolute;top:26;left:300;z-index:1000">
		<table id="simple">
			<tr>
				<td>
					<table width="160"><tr>
						<odin:dateEdit property="querydate" label="" onchange="javascript:simpleQueryByDate();"/>
					</tr></table>
				</td>
				
				<td>&nbsp;<a id="complex" href="#"><span style='font-size:12px'>高级搜索</span></a></td>
			</tr>
		</table>
		</span>
	
		
<odin:window width="440" height="310" title="高级搜索" buttonId="complex" id="complex_win" src="/pages/reauditing/OpLogComplexQueryWin.jsp"/>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/entergovbenefitverify/SaveAction.do?method=save" method="post">

<odin:gridSelectColJs name="aae140" codeType="aae140" ></odin:gridSelectColJs>

<odin:toolBar property="btnToolBar">
	<odin:fill/>
    <odin:opLogButtonForToolBar/>	
    <odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar> 
 	<odin:separator />
    <odin:buttonForToolBar text="审核" handler="save" iconCls="iconToolBarBtnSave"/>
    <odin:textForToolBar text="" isLast="true"></odin:textForToolBar>
</odin:toolBar>

<odin:gridWithPagingTool topToolBar="btnToolBar" sm="row" rowDbClick="doRowDClick" property="auditGrid" title="待审核列表" url="/common/pageQueryAction.do?method=query" isFirstLoadData="false" autoFill="false" forceNoScroll="false" width="795" height="495">
	<odin:gridJsonDataModel id="opseno" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="check1" />
		<odin:gridDataCol name="check2" />
		<odin:gridDataCol name="opseno" />
		<odin:gridDataCol name="seno" />
	  	<odin:gridDataCol name="functiontitle"/>
	  	<odin:gridDataCol name="digest"/>
	  	<odin:gridDataCol name="aae011"/>
	  	<odin:gridDataCol name="aae036"/>
	  	<odin:gridDataCol name="opseno"/>
	  	<odin:gridDataCol name="functionid"/>
	  	<odin:gridDataCol name="aac001" />
	  	<odin:gridDataCol name="eac001" />
	  	<odin:gridDataCol name="aac003" />
	  	<odin:gridDataCol name="aae135" />
	</odin:gridJsonDataModel>                 
	<odin:gridColumnModel>   
	    <odin:gridColumn  header="企业" dataIndex="check1" gridName="auditGrid" editor="checkbox" edited="true" width="40" checkBoxClick="check1Oncheck"/>
	    <odin:gridColumn  header="事业" dataIndex="check2" gridName="auditGrid" editor="checkbox" edited="true" width="40" checkBoxClick="check2Oncheck"/>
		<odin:gridColumn  header="日志流水号" renderer="renderOpseno" dataIndex="opseno" width="60" hidden="true"/>
		<odin:gridColumn  header="业务流水号" dataIndex="seno" width="60" />
	  	<odin:gridColumn  header="业务名称" dataIndex="functiontitle" width="100" />
	  	<odin:gridColumn  header="摘要信息" renderer="renderDigest" dataIndex="digest" width="310"/>
	  	<odin:gridColumn  header="经办人" dataIndex="aae011" width="55" />
	  	<odin:gridColumn  header="经办日期" renderer="doFormatBirthDay" dataIndex="aae036" width="100"/>
	  	<odin:gridColumn  header="详细信息" renderer="initLookInfo" dataIndex="opseno" isLast="true" width="60"/>
	</odin:gridColumnModel>
</odin:gridWithPagingTool>

<odin:hidden property="auditObjs"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aae140"/>
<odin:hidden property="aae140s"/>

</odin:form>
</odin:base>

<script type="text/javascript">
Ext.onReady(function(){
	doGetAuditGridData();
});                         
</script>
                                 
</body>
</html>

<tags:SysCalControl/>
<tags:SysParam />

