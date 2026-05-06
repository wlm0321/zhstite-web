<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="BenefitRecoverBy221.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休待遇恢复</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="canBenefitRecover"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitrecoverby221/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>		
		<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			    <tr>
			     <odin:hidden property="aaz001_old"></odin:hidden>
				 <odin:textEdit property="aab001_old" label="养老单位编码" readonly="true"></odin:textEdit>
				 <odin:textEdit property="aab004_old" label="养老单位名称" readonly="true" colspan="4" width="300"></odin:textEdit>
			   </tr>
			   <tr>
			     <odin:hidden property="aaz001_land"></odin:hidden>
				 <odin:textEdit property="aab001_land" label="土征单位编码" readonly="true"></odin:textEdit>
				 <odin:textEdit property="aab004_land" label="土征单位名称" readonly="true" colspan="4" width="300"></odin:textEdit>
			   </tr>
			   <tr>
			     <odin:select property="eac060" label="恢复原因"  codeType="eac060" required="true" filter="aaa105='1002' and aaa102='100204'"/>
			     <odin:dateEdit property="eac061" label="恢复年月"  format="Ym" required="true" onchange="cal()"/>   
			   </tr>
			   <tr> 
			  	  <odin:textEdit property="aae013" label="备注" colspan="6" width="542"/>
			   </tr>
			   <tr>			   	 
			   	 <odin:hidden property="aac001"/>
			   	 <odin:hidden property="aaz159_old"/>
			   	 <odin:hidden property="aaz159_land"/>
			   	 <odin:hidden property="eae003_old"/>
			   	 <odin:hidden property="eae003_land"/>
			   	 <odin:hidden property="eac059"/>
			   	  <odin:hidden property="eac061_pause"/><!-- 取暂停时间，保证恢复时间不能小于暂停时间 -->
			   </tr>
			</table>

		</odin:groupBox> 	



			<table width="100%">
			<tr>
				<td width="350" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
				<td  align="left" valign="top">
					<div id="grid2"></div>
				</td>
			</tr>
			
		</table>


<odin:grid property="gridItem1"    applyTo="grid1"  groupCol="hz"  counting="true" grouping="true"   title="养老待遇信息" width="378" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />   
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="100"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="100"  editor="number" edited="false" countType="sum" decimalPrecision="2"  renderer="defaultSumRender"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid> 


<odin:grid property="gridItem2" applyTo="grid2"  groupCol="hz"  counting="true" grouping="true"    title="土征待遇信息" width="400" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />   
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="100"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="100"  editor="number" edited="false" countType="sum" decimalPrecision="2"  renderer="defaultSumRender"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid> 
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

