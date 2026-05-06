<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>死亡人员数据核对</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DeathDataCheck.js"></script>
<script type="text/javascript" src="checkStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/deathdatacheck/SaveAction.do?method=save" method="post">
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
			<odin:groupBox title="死亡人员名单导入">
			<table id="aaa" border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
			   </tr>			    		   
			</table>
			</odin:groupBox>
	   </td>
	</tr> 
<odin:hidden property="saveData"/>
	      
</table>

<table width="100%" align="center" >
	<tr>
		<td width="780" align="left" valign="top">
			<div id="grid1"></div>
		</td>
	</tr>
	<tr>				
		<td width="780" align="left" valign="top">
			<div id="grid2"></div>
		</td>
	</tr>
	<tr>				
		<td width="780" height="20" align="left" valign="top">
		</td>
	</tr>
</table>	

<odin:toolBar property="myToolBar2">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>
 
<odin:editgrid property="list" topBarId="myToolBar2" title="死亡名单列表" applyTo="grid1" width="780" height="250" autoFill="false" beforeedit="doReady" sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />	
 		<odin:gridDataCol name="aac001" />
 		<odin:gridDataCol name="eac001" />
		<odin:gridDataCol name="aac003" />
	  	<odin:gridDataCol name="aae135" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>
 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
		<odin:gridColumn  header="证件号码" dataIndex="aae135" width="280" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]       
    	}
	</odin:gridJsonData>		
</odin:editgrid>

<odin:toolBar property="myToolBar1">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>


<odin:editgrid property="list1" topBarId="myToolBar1" title="错误列表" applyTo="grid2" width="780" height="250" autoFill="false" sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="errorMessage" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="180"/>
  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="270" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]       
    	}
	</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

