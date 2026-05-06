<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生存资格认证</title>
<odin:head/>
<script type="text/javascript" src="SurvivalAccreditation.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table width="100%" align="center" >
<tr>

	<td>		
	
	
	
	
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" />
 			
 			
 			<odin:separator />
 			<odin:buttonForToolBar text="保存" handler="save" isLast="true"></odin:buttonForToolBar> 	
 			
 			
		</odin:toolBar>		
		
		
		
		
		<odin:gridWithPagingTool property="list" topToolBar="myToolBar" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="470"  url="/common/pageQueryAction.do?method=query">
			
			
			
			
			
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="check" />	
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>			  
				<odin:gridDataCol name="a112001" isLast="true"/>
			</odin:gridJsonDataModel>
			
			
			
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" />
				<odin:gridColumn  header=""  dataIndex="aac001" width="100" hidden="true"/>
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="性别" dataIndex="aac004"  width="35"/>
				<odin:gridColumn  header="金额" dataIndex="a112001" width="120" isLast="true"/>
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

