<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache");
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
   
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="insuranceBenefitsTable.js"></script>

</head>
<body >
	<odin:base>			
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>			
			<odin:buttonForToolBar text="查询"  handler="query" iconCls="iconToolBarBtnClearall"/>				
			<odin:buttonForToolBar isLast="true" text="打印(<u>S</u>)"  handler="selePrint" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		
		<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
		</table>
		<tags:BasicEmpInfo onPersonSelected="advancedQuery" onPersonCleared=""/>
		
		<odin:groupBox title="查寻信息">
	   		<table>
	   			<tr>
	   				<odin:dateEdit property="aae217Start" label="业务期(起)"></odin:dateEdit>
	   				<odin:dateEdit property="aae217End" label="业务期(终)"></odin:dateEdit>
	   			</tr>
	   		</table>
	   </odin:groupBox>

	    <odin:toolBar property="topToolBar">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="全选" handler="selectedAll" isLast="true"  ></odin:buttonForToolBar>
		</odin:toolBar>	
		<odin:gridWithPagingTool property="list" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false"  topToolBar="topToolBar"
			width="780" height="470" pageSize="50" url="/common/pageQueryAction.do?method=query">		
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="selected" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="打印" width="50" dataIndex="nump" edited="false" renderer="opsenoToRollbackUrl" />				
	  			<odin:gridColumn  header="姓名" width="60" dataIndex="aac003"  edited="false"/>
	  			<odin:gridColumn  header="身份证号码" width="150" dataIndex="aae135"  edited="false"/>
	  			<odin:gridColumn  header="社保编码" width="100" dataIndex="eac001"  edited="false" />
	  			<odin:gridColumn  header="单位名称" width="150" dataIndex="aab004"  edited="false"/>
	  			<odin:gridColumn  header="经办时间" width="80" dataIndex="aae217"  edited="false"/>  			
	  			<odin:gridColumn  header="生育类别" width="150" dataIndex="amc026"  edited="false"/>
	  			<odin:gridColumn  header="生育时间" width="80" dataIndex="amc020"  edited="false"/>
	  			<odin:gridColumn  header="胎儿数" width="60" dataIndex="amc028"  edited="false" />	
	  			<odin:gridColumn  header="业务流水号" width="5" dataIndex="aaz002" edited="false" hidden="true" isLast="true"/>	  		
			</odin:gridColumnModel>
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			    <odin:gridDataCol name="nump"/>			
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>				
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aab004"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="amc026"/>
				<odin:gridDataCol name="amc020"/>
				<odin:gridDataCol name="amc028"/>	
				<odin:gridDataCol name="aaz002" isLast="true"/> 						
			</odin:gridJsonDataModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</odin:base>
</body>
</html>

