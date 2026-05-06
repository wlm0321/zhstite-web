<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>数据发送重新生成</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="getADF2ListByAAE135Stub.js"></script>
<script type="text/javascript" src="sendDataRegenerate.js"></script>
</head>

<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
   <odin:textForToolBar text="" />
   <odin:fill />
   <odin:opLogButtonForToolBar/>
   <odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
   <odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br>

<odin:hidden property="aae135"/>

<odin:gridWithPagingTool property="grid" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false" width="780" height="470" pageSize="50">			
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="check" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="财政征收ID" width="150" dataIndex="ezd001"  edited="false" hidden="false" />	
				<odin:gridColumn  header="姓名" width="100" dataIndex="aac003"  edited="false" />
	  			<odin:gridColumn  header="社保号" width="150" dataIndex="eac001"  edited="false" />	  			
	  			<odin:gridColumn  header="最迟缴款日期" width="200" dataIndex="ezd004"  edited="false" />
	  			<odin:gridColumn  header="总金额" width="150" dataIndex="ezd003"  edited="false" isLast="true"/>	  		  		
			</odin:gridColumnModel>		
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">		
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="ezd001"/>	
				<odin:gridDataCol name="aac003"/>	   
				<odin:gridDataCol name="eac001"/>	
				<odin:gridDataCol name="ezd004"/>
				<odin:gridDataCol name="ezd003" isLast="true"/> 						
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

