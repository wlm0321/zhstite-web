<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>政策性调资项目设置</title>
<odin:head/>

<script type="text/javascript" src="BenefitAdjustItemSetting.js"></script>
<script type="text/javascript" src="loadAllBatchAdjustItemsStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/batchadjustitemsetting/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="100%" align="center" >      
<tr>
	<td>
		<odin:groupBox title="选择调整模块" >
		<table cellpadding="0" cellspacing="0" width="100%">
	 	<odin:tabLayOut/>
	 	 	<tr>
	 	 		<odin:select property="aaa000" label="调整模块" data="['0', '养老基础档案查询'],['1', '政策性调资']" required="true" onchange="aaa000Change"/>
				<odin:select property="eae003" label="待遇类别" codeType="eae003" filter="aaa105 in('10','11','30','13','12')" required="true" onchange="eae003Change"/>
		   		<td></td><td></td>
			</tr>
		</table>
		</odin:groupBox>
	</td>	
</tr>

<tr>
	<td>	
		<odin:toolBar property="myToolBar">
		 		<odin:fill></odin:fill>
		 		<odin:separator />
		 		<odin:buttonForToolBar text="删除(<U>D</U>)" handler="doDelete" iconCls="iconToolBarBtnRemove"/>		 		
		 		<odin:separator />
				<odin:buttonForToolBar text="增加(<U>N</U>)" handler="openBenefitQuery" iconCls="iconToolBarBtnAdd" isLast="true"/>	
		</odin:toolBar>
		
		<odin:editgrid property="list" topBarId="myToolBar" title="调资项目" autoFill="false" height="300" width="780" beforeedit="doReady" sm="row">
			<odin:gridDataModel>
		 			<odin:gridDataCol name="eae015" />
		 			<odin:gridDataCol name="eae016" />
		 			<odin:gridDataCol name="flag" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
		 			<odin:gridColumn  header="查询条件代码" dataIndex="eae015" width="300" editor="text" edited="true" />
		 			<odin:gridColumn  header="查询条件名称" dataIndex="eae016" width="300" editor="text" edited="true" />  
		 			<odin:gridColumn  header="新增" dataIndex="flag" width="50" hidden="true" isLast="true"/>  
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
		       		data:[]
		   		}
			</odin:gridJsonData>		
		</odin:editgrid>
	</td>
</tr>

<odin:hidden property="deleteList"/>

</table>

</odin:form>
</odin:base>
</body>
</html>

