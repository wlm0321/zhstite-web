<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="BenefitPause.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休待遇暂停</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitpause/SaveAction.do?method=save" method="post">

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
					   <tags:BasicCorpInfoSimple  dispWidth="500" />
			   </tr>
			   <tr>
			     <odin:select property="eac060" label="暂停原因"  codeType="eac060" required="true" filter="aaa105='1001'"/>
			     <odin:dateEdit property="eac061" label="暂停年月" readonly="true" format="Ym"/>   
			   </tr>
			   <tr> 
			  	 <odin:textEdit property="aae013" label="备注" colspan="6" width="542"/>
			   </tr>
			   <tr>			   	 
			   	 <odin:hidden property="aac001"/>
			   	 <odin:hidden property="aaz159"/>
			   	 <odin:hidden property="eae003"/>
			   	 <odin:hidden property="eac059"/>
			   </tr>
			</table>
		</odin:groupBox> 	
<div id="div_grid"></div>

<odin:grid property="gridItem" applyTo="div_grid" counting="true" grouping="true" groupCol="hz" title="待遇信息" width="785" height="300" autoFill="false">
<odin:gridDataModel>
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />   
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="150"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="250"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="150" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid> 
</odin:form>

<script>
	Ext.onReady(function(){
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			odin.loadDataForSelectStore('eac060','EAC060',null,"aaa105='1001' and aaa102 in ('100102','100101','100190')");
		}
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eac060','EAC060',null,"aaa105='1001'");
		}
	});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

