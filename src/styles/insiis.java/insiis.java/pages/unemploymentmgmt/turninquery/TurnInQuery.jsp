<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="TurnInQuery.js"></script>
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
	<odin:buttonForToolBar  text="查询(<U>C</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>

<odin:hidden property ="aac001"/>
<odin:hidden property ="ejc001"/>


		<odin:groupBox title="查询信息">		
			<tr>
				<td>
				<table>	
					<tr>
						<td><odin:select property="eac170"    codeType="EAC170"   label="转移类型"/></td>
						
						<td><odin:select property="eac071"    codeType="EAC071"   label="转移性质"      filter="  aaa102 in  ('0','1','4')  "   /></td>	
												
						<td> <odin:textEdit property="ejc003" label="转移金额"/> </td>																						
					</tr>	
			
					<tr>
						<td> <odin:dateEdit property="aa"  label="&nbsp&nbsp开始时间"  onchange="doChangeDate(this)"/> </td>	
						<td> <odin:dateEdit property="bb" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp至"  onchange="doChangeDate(this)"/> </td>
						<td> <odin:textEdit property="aac077" label="对方社保名称" /> </td>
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
	<odin:editgrid property="list" title="单位人员信息" counting="true" grouping="true" groupCol="hz" forceNoScroll="true" autoFill="false" width="790" height="340">
		<odin:gridDataModel >
				<odin:gridDataCol name="hz" />
				<odin:gridDataCol name="ejc001" />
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
				<odin:gridDataCol name="aac077"/>			
				<odin:gridDataCol name="eae007"/>
				<odin:gridDataCol name="eae008"/>	
				<odin:gridDataCol name="aac080"/>
				<odin:gridDataCol name="aac078"/>			
		  		<odin:gridDataCol name="aae011"/>
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
				<odin:gridColumn  header="手册编号"  dataIndex="ejc001" width="100" hidden="true"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>		
				<odin:gridColumn  header="性别" dataIndex="aac004" width="80"  editor="select" codeType="aac004"/>			
			    <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="150"/>
			    <odin:gridColumn  header="转移类型" dataIndex="eac170" width="80"  editor="select" codeType="eac170"/>		
			    <odin:gridColumn  header="转移性质" dataIndex="eac071" width="80"  editor="select" codeType="eac071"/>
			    <odin:gridColumn  header="缴费单位名称"  dataIndex="aac076" width="150"/>
			    <odin:gridColumn  header="缴费开始时间"  dataIndex="aae041" width="80"/>
			    <odin:gridColumn  header="缴费终止时间"  dataIndex="aae042" width="80"/>
			   	<odin:gridColumn  header="享受月数"  dataIndex="ejc002" width="80" />	
			   	<odin:gridColumn  header="转移金额"  dataIndex="ejc003" width="80" />
			   	<odin:gridColumn  header="转移时间"  dataIndex="aae217" width="80"  />		
			   	<odin:gridColumn  header="对方社保名称"  dataIndex="aac077" width="120"  />	
			 	<odin:gridColumn  header="开始年月"  dataIndex="eae007" width="80"  hidden="true"/>
			    <odin:gridColumn  header="结束年月"  dataIndex="eae008" width="80"  hidden="true"/>	  
			    <odin:gridColumn  header="转出地开户银行"  dataIndex="aac080" width="120"  hidden="true"/>	
			    <odin:gridColumn  header="转出地银行帐号"  dataIndex="aac078" width="120"  hidden="true"/>		   
			    <odin:gridColumn  header="经办人"  dataIndex="aae011" width="100"  hidden="true"/>									
				<odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"  hidden="true"/>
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

