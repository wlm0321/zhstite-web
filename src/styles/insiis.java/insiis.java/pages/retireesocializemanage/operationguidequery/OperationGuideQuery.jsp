<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务指导查询</title>
<odin:head/>

<script type="text/javascript" src="OperationGuideQuery.js"></script>
<script type="text/javascript" src="intelligentSearchOrgInfoStub.js"></script>
<script type="text/javascript" src="deletePolicyStub.js"></script>
<script type="text/javascript" src="savePolicyStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="N" alt="true" fn="doAdd" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table width="98%">
	<tr>
		<td width="782" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
	
	<tr>
		<td>
			<odin:groupBox title="增加/修改政策" >
			   	<table  id="aaa" style="display: none;" width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>		
			   			<odin:textEdit property="ifa041" label="待遇调整主题" colspan="4" size="81" required="true"/>
			   			<odin:dateEdit property="ifa043" label="发布时间" onchange="ifa043Change(this)" required="true"/>
			   		</tr>
			   		<tr>
			   			<odin:textarea property="ifa042" label="待遇调整政策" colspan="5" rows="3" required="true"/>
			   			<td width="60">
			   				<table>
			   					<tr>
			   						<td align="center" >
			   							<odin:button text="保 存" handler="doSave"/>
			   						</td>
			   					</tr>
			   				</table>
			   			</td>
			   		</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
	
<odin:hidden property="ifa040"/><!-- 待遇调整批次 -->
	
</table>

<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>	
	<odin:buttonForToolBar text="增加(<U>N</U>)" handler="doAdd" iconCls="iconToolBarBtnAdd" isLast="true"/>
</odin:toolBar>

<odin:gridSelectColJs name="eae003" codeType="eae003" />
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" applyTo="grid1" title="查询结果" isFirstLoadData="false" rowClick="doClick" autoFill="false" forceNoScroll="false" 
	width="780" height="320" url="/com/insigma/siis/local/module/retireesocializemanage/operationguidequery/IntelligentSearchOrgInfoAction.do?method=intelligentSearchOrgInfo" >
	<odin:gridJsonDataModel id="ifa040" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="ifa040" />
	  	<odin:gridDataCol name="ifa041"/>
	  	<odin:gridDataCol name="ifa042"/>
	  	<odin:gridDataCol name="ifa043"/>
	  	<odin:gridDataCol name="aaaa" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  hidden="true" header="待遇调整批次"  dataIndex="ifa040" width="70"/>
		<odin:gridColumn  header="待遇调整主题" dataIndex="ifa041" width="110"/>
		<odin:gridColumn  header="待遇调整政策" dataIndex="ifa042" width="455"/>
		<odin:gridColumn  header="政策发布时间" dataIndex="ifa043" width="110"/>
	  	<odin:gridColumn  header="操 作" dataIndex="aaaa" width="80" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<br>

<script>
	Ext.onReady(function(){   
		odin.loadPageGridWithQueryParams("queryList",{searchText:""});	
	});
</script>	


</odin:base>
</body>
</html>

