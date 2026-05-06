<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="TurnOutQuery.js"></script>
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
	<odin:buttonForToolBar  text="查询(<U>C</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>

<odin:hidden property ="aac001"/>
		<odin:groupBox title="查询信息">		
			<tr>
				<td>
				<table>	
					<tr>
						<odin:textEdit property="ead184" label="登记编号"/>																				
					    <odin:dateEdit property="aa"  label="转移开始时间"  onchange="doChangeDate(this)"/> 
						 <odin:dateEdit property="bb" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp至"  onchange="doChangeDate(this)"/> 
					</tr>
					<tr>	
						<odin:select property="eac170"    codeType="EAC170"   label="转移类型"/>
						<odin:select property="eac071"    codeType="EAC071"   label="转移性质"      filter="  aaa102 in  ('2','3')  "   />					
					   <odin:textEdit property="ejc003" label="转移金额"/> 
					
					</tr>
					<tr>	
						<odin:textEdit property="aac077" label="对方社保名称" /> 
						 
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
<odin:gridSelectColJs name="eje001" codeType="eje001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac170" codeType="eac170"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac071" codeType="eac071"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="aac004"></odin:gridSelectColJs>
<tr>
	<td>	
	<odin:toolBar property="myToolBar1">
			<odin:separator />
				<odin:fill></odin:fill>  
			<odin:separator />
				<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	

					
	<odin:editgrid property="list" title="单位人员信息"   sm="row"  topBarId="myToolBar1"  counting="true" grouping="true" groupCol="hz" forceNoScroll="true" autoFill="false" width="790" height="340">
		<odin:gridDataModel >
				<odin:gridDataCol name="hz" />
				<odin:gridDataCol name="ead184" />
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aac004"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="eac170"/>
				<odin:gridDataCol name="eac071"/>			
				<odin:gridDataCol name="aac076"/>
				<odin:gridDataCol name="aae041"/>
				<odin:gridDataCol name="aae042"/>
				<odin:gridDataCol name="ejc002"/>
				<odin:gridDataCol name="ejc003"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="aae005"/>
				<odin:gridDataCol name="aac080"/>
				<odin:gridDataCol name="aac078"/>
				<odin:gridDataCol name="eac072" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="登记编号"  dataIndex="ead184" width="50" />
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" editor="text"  edited="true" />	
				<odin:gridColumn  header="性别" dataIndex="aac004" width="80"  editor="select" codeType="aac004"/>				
			    <odin:gridColumn  header="身份证号"  dataIndex="aae135" editor="text"  edited="true"  width="150"/>
			    <odin:gridColumn  header="转移类型" dataIndex="eac170" width="80"  editor="select" codeType="eac170"/>		
			    <odin:gridColumn  header="转移性质" dataIndex="eac071" width="80"  editor="select" codeType="eac071"/>
			    <odin:gridColumn  header="缴费单位名称"  dataIndex="aac076" width="150"/>
			    <odin:gridColumn  header="缴费开始时间"  dataIndex="aae041" width="80"/>
			    <odin:gridColumn  header="缴费终止时间"  dataIndex="aae042" width="80"/>
			   	<odin:gridColumn  header="享受月数"  dataIndex="ejc002" width="80" />	
			   	<odin:gridColumn  header="转移金额"  dataIndex="ejc003" width="80" />
			   	<odin:gridColumn  header="转移时间"  dataIndex="aae217" width="80"  />	
			   	<odin:gridColumn  header="联系方式"  dataIndex="aae005" width="80"  />
			   	<odin:gridColumn  header="开户银行"  dataIndex="aac080" width="80"  edited="true" editor="text" />	
			   	<odin:gridColumn  header="银行帐号"  dataIndex="aac078" width="80" edited="true"  editor="text" />		
			   	<odin:gridColumn  header="对方社保名称"  dataIndex="eac072" width="120"  edited="true"  editor="text"  isLast="true"/>	   								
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

