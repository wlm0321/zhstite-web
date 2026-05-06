<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="OtherQuery.js"></script>
<script type="text/javascript" src="findInfomationStub.js"></script>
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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>C</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>

<odin:hidden property ="aac001"/>
		<odin:groupBox title="查询信息">		
			<tr>
				<td>
				<table>	
					<tr>
						<td><odin:select property="ejc014s" codeType="ejc014" label="补助项目" /></td>																					
						<td> <odin:dateEdit property="aa"  label="&nbsp&nbsp开始时间"  onchange="doChangeDate(this)"/> </td>	
						<td> <odin:dateEdit property="bb" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp结束时间"  onchange="doChangeDate(this)"/> </td>							
					</tr>					
				</table>
				</td>
			</tr>
		</odin:groupBox>
<table width="100%" align="center" >
<odin:gridSelectColJs name="eab036" codeType="eab036"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ejc014" codeType="ejc014"></odin:gridSelectColJs>
<tr>
	<td>					
	<odin:editgrid property="list" title="单位人员信息" counting="true" grouping="true" groupCol="hz" forceNoScroll="true" autoFill="false" width="790" height="340">
		<odin:gridDataModel >
				<odin:gridDataCol name="hz" />
				<odin:gridDataCol name="ejc001" />
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="eab036"/>
				<odin:gridDataCol name="ejc014"/>
				<odin:gridDataCol name="eac046"/>
				<odin:gridDataCol name="sprq"/>
				<odin:gridDataCol name="ffrq"/>
		  		<odin:gridDataCol name="aae011"/>
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="手册号"  dataIndex="ejc001" width="50" hidden="true"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>				
			    <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="150"/>		
			    <odin:gridColumn  header="所属街道" codeType="eab036" editor="select" hidden="true"hidden="true" edited="false" dataIndex="eab036" width="150"/>	 
			    <odin:gridColumn  header="补助项目" codeType="ejc014"  editor="select" edited="false" dataIndex="ejc014" width="100"/>	   
			    <odin:gridColumn  header="补助金额"  dataIndex="eac046" width="80" editor="number" edited="false" renderer="defaultSumRender" countType="sum" decimalPrecision="2"/>	
			    <odin:gridColumn  header="审批日期"  dataIndex="sprq" width="80"  />	
			    <odin:gridColumn  header="发放日期"  dataIndex="ffrq" width="80"  />	
			    <odin:gridColumn  header="审核人"  dataIndex="aae011" width="100"  />									
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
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

