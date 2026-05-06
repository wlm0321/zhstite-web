<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
   
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="EnterbenefitPrint.js"></script>
</head>
<body> 
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<form name="clearForm">	
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="查询"  handler="setValue" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
	</table>
	<tags:BasicEmpInfo onPersonSelected="select1" onPersonCleared=""/>
	   <odin:groupBox title="查寻信息">
	   		<table>
	   			<tr>
	   				<odin:dateEdit property="aae002a" label="业务期(起)"></odin:dateEdit>
	   				<odin:dateEdit property="aae002b" label="业务期(终)"></odin:dateEdit>
	   				<odin:hidden property="eie001f" value="0"/><!--
	   				<odin:select property="eie001f" label="是否预发" data="['1','预发'],['0','不预发']"></odin:select>
	   				--><odin:hidden property="aac001f"/>
	   			
	   			</tr>
	   			<tr>
	   				<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" size="23"   filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,201,202,201,203,204)" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23"/>
	   			</tr>
	   		</table>
	   </odin:groupBox>
	   <odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="打印" handler="selePrint" ></odin:buttonForToolBar>
		 		<odin:buttonForToolBar text="全选" handler="seleAll" isLast="true"  ></odin:buttonForToolBar> 				
</odin:toolBar>
	<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aic161" codeType="AIC161" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eic071" codeType="EIC071" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eic081" codeType="EIC081" ></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false"  topToolBar="myToolBar"
			width="800" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aae135"/>
	  			<odin:gridDataCol name="aac003"/> 
	  			<odin:gridDataCol name="eac001"/>
	 			<odin:gridDataCol name="aac004"/>
	 			<odin:gridDataCol name="aae002" />
	  			<odin:gridDataCol name="aic161"/>  
				<odin:gridDataCol name="aic162"/> 
	  			<odin:gridDataCol name="eac062"/>
				<odin:gridDataCol name="eac063"/>
	  			<odin:gridDataCol name="eic071" />
	  			<odin:gridDataCol name="eic072" />
	  			<odin:gridDataCol name="eic020" />
	  			<odin:gridDataCol name="eie001" />
	  			<odin:gridDataCol name="aaz002" />
	  			<odin:gridDataCol name="eic081" />
	  			<odin:gridDataCol name="eic304" />
	  			<odin:gridDataCol name="nump" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="打印" width="80" dataIndex="nump" edited="false" renderer="opsenoToRollbackUrl" />
				<odin:gridColumn  header="人员编号" width="30" hidden="true" edited="false" dataIndex="aac001" editor="number" />
	  			<odin:gridColumn  header="身份证号码" width="100" dataIndex="aae135"  edited="false"/>
	  			<odin:gridColumn  header="姓名" width="80" dataIndex="aac003"  edited="false"/>
	  			<odin:gridColumn  header="社保编码" width="60" dataIndex="eac001"  edited="false"/>			
	  			<odin:gridColumn  header="性别" width="60" dataIndex="aac004" editor="select" codeType="AAC004" />
	  			<odin:gridColumn  header="业务期" width="80" dataIndex="aae002" />
				<odin:gridColumn  header="离休类别" width="80" dataIndex="aic161" editor="select" codeType="AIC161"/>
	 			<odin:gridColumn  header="离休时间" width="80" dataIndex="aic162" editor="number"/>
	  			<odin:gridColumn  header="补发月数"  width="80" dataIndex="eac062" editor="number" />
	  			<odin:gridColumn  header="补发金额" width="80" dataIndex="eac063" />
	  			<odin:gridColumn  header="低保标志" width="80" dataIndex="eic071" editor="select" codeType="EIC071" edited="false" />	
	  			<odin:gridColumn  header="人员类别(221文件)" width="80" dataIndex="eic081" editor="select" codeType="EIC081" edited="false" />
	  			<odin:gridColumn  header="人员类别" width="80" dataIndex="eic072" hidden="true"/>	 
	  			<odin:gridColumn  header="人员类别" width="80" dataIndex="eic020" hidden="true"/>	
	  			<odin:gridColumn  header="人员类别" width="80" dataIndex="eic304" hidden="true"/>	
	  			<odin:gridColumn  header="事件id" width="80" dataIndex="aaz002" editor="number" hidden="true"/>	
	  			<odin:gridColumn  header="人员类别" width="80" dataIndex="eie001" hidden="true" isLast="true"/>	     			
	  			 
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	
</form> 
</odin:base>
<script >
Ext.onReady(function(){
	setValue();
});                         
</script>
</body>
</html>

