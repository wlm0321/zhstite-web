<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/auditing/seleStub.js"></script>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="medicalretirestop.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medicalretirestop/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>	
	<odin:hidden property="aac001"/>
	<odin:hidden property="aac003"/>
	<odin:hidden property="eac001"/>
		<odin:groupBox title="业务信息">
	 <table>
	 
		 <odin:textEdit property="aae013" label="备注" colspan="6" size='90'/>	 
	</table>
 
	
	</odin:groupBox> 	






</odin:form>
<script>
	//Ext.onReady(function(){
	//	if(MDParam.param1 == "RTTRMT_CALC_GOV"){
	//		odin.loadDataForSelectStore('eac060','EAC060',null,"aaa105='1001' and aaa102 in ('100102','100101','100190')");
	//	}
	//	if(MDParam.param1 == "RTTRMT_CALC_CORP"){
	//		odin.loadDataForSelectStore('eac060','EAC060',null,"aaa105='1001'");
	//	}
	//});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

