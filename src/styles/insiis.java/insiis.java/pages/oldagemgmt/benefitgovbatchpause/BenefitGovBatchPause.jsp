<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@page import="com.insigma.siis.local.util.SysCal"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生活补贴批量暂停</title>
<odin:head/>

<script type="text/javascript" src="BenefitGovBatchPause.js"></script>
<script type="text/javascript" src="loadPersonInfoStub.js"></script>


<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<% String aae002 = new SysCal().getPyym().toString(); 
%>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitgovbatchpause/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar text="查询(<U>C</U>)" handler="query" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>
		   			<tags:BasicCorpInfoSimple dispWidth="230"  required="true"  selectSuccess="doSelect"  /> 
		   			<odin:hidden property="aaa036" value="111801"/>	
		   			<!-- <odin:select property="aaa036" label="待遇项目" data="['111801','事业月度补贴'],['119062','嘉人薪[2010]113号']"></odin:select> -->					 		 
					
				</tr>
				<tr>
					<odin:numberEdit property="count" label="人数" readonly="true" decimalPrecision="0"></odin:numberEdit>
					<odin:numberEdit property="money" label="金额" readonly="true" decimalPrecision="2"></odin:numberEdit>
				</tr>
				<tr>
					<odin:dateEdit property="aae041" label="暂停年月" format="Ym"  value="<%=aae002%>" />
					<odin:textEdit property="aae013" label="备注" colspan="4" size="80" ></odin:textEdit>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>



</table>


<odin:tab id="tab" width="100%"  height='330' width="780" >

			
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:editgrid property="list" title="退休待遇人员" autoFill="false" width="773" height="320" sm="row">
			<odin:gridDataModel>	
		 		<odin:gridDataCol name="aac001" />
		 		<odin:gridDataCol name="aaz001" />
		 		<odin:gridDataCol name="eic102" />
		 		<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135" />
			  	<odin:gridDataCol name="eae007" />
				<odin:gridDataCol name="eic101" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn/>
		 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>
		 		<odin:gridColumn  header="单位ID"  dataIndex="aaz001" width="40" hidden="true"/>
		 		<odin:gridColumn  header=""  dataIndex="eic102" width="40" hidden="true"/>
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="180"/>
				<odin:gridColumn  header="开始年月" dataIndex="eae007" width="180"/>
				<odin:gridColumn  header="月生活补贴" dataIndex="eic101" width="100" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
		       		data:[]
		   		}
			</odin:gridJsonData>		
		</odin:editgrid>
		
	
</odin:tab>	

</odin:form>
</odin:base>
</body>
</html>

