<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="FarmerWorkerQuery.js"></script>
<script type="text/javascript" src="findInfomationStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar  text="查询(<U>C</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="打印(<U>S</U>)" handler="print" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property ="aac001"/>
		<odin:groupBox title="查询信息">		
			<tr>
				<td>
				<table>	
					<tr>
						<td><odin:textEdit property="ejc001" label="登记编号" /></td>																					
						<td> <odin:dateEdit property="aa"  label="&nbsp&nbsp发放日期"  onchange="doChangeDate(this)"/> </td>	
						<td> <odin:dateEdit property="bb" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp至"  onchange="doChangeDate(this)"/> </td>							
					</tr>					
				</table>
				</td>
			</tr>
		</odin:groupBox>
		<odin:groupBox title="查询结果">		
			<tr>
				<td>
				<table>	
					<tr>											
						<td> <odin:textEdit property="tolnum" label="记录"   readonly="true"/> </td>	
						<td> <odin:textEdit property="tolcount" label="总金额" readonly="true"/> </td>																						
					</tr>	
				
				</table>
				</td>
			</tr>
		</odin:groupBox>
<table width="100%" align="center" >
	<odin:gridSelectColJs name="ejc004" codeType="ejc004"></odin:gridSelectColJs>	
<tr>
	<td>	
			 <odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
		<odin:editgrid property="list"  topBarId="myToolBar1"    title="单位人员信息" forceNoScroll="true" sm="row"  autoFill="false" width="775" height="340">
		<odin:gridDataModel >
				<odin:gridDataCol name="hz" />
				<odin:gridDataCol name="xh"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="ejc001"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="eac046"/>
		  		<odin:gridDataCol name="ejc007"/>
		  		<odin:gridDataCol name="ejc004"/>
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="序号"  dataIndex="xh" width="60"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" edited="true" editor="text"/>				
				<odin:gridColumn  header="登记编号"  dataIndex="ejc001" width="120" edited="true" editor="text"/>
			    <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="180" editor="text" edited="true" />		    
			    <odin:gridColumn  header="发放金额"  dataIndex="eac046" width="80" editor="number"  edited="true" />	
			    <odin:gridColumn  header="发放日期"  dataIndex="ejc007" width="100" edited="true"  editor="text"/>	
			  	 <odin:gridColumn  header="人员类型"  dataIndex="ejc004"   editor="select" codeType="ejc004"  width="100" edited="true"  />									
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true" edited="true" editor="text"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
     				   data:[]
   					 }
			</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>	
</table>
<script>
	Ext.onReady(function(){
	
		document.all.aa.value=SysParam.sysdate.format('Y-m-d'); //默认设置页面	
		document.all.bb.value=SysParam.sysdate.format('Y-m-d'); //默认设置页面	
	
	});	
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

