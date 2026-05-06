<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="canApplyRegStub.js"></script>
<script type="text/javascript" src="BenefitApplyReg.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业金申领登记</title> 
<odin:head/>
<odin:MDParam></odin:MDParam>
<tags:SysParam/>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="appyRegInfo"/>
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitapplyreg/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

   <odin:groupBox title="录入信息">
   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut/>
   <tr> 	    	   
   	   <odin:dateEdit property="ejc007" label="申领日期" readonly="true"/>  	　　
   	   <odin:textEdit property="aae013"  colspan="4" label="备注" width="430"/>
   	   <odin:hidden property="aac001"/>
   </tr>
   <tr><td colspan="6">&nbsp;</td></tr>
   </table>
   </odin:groupBox>
   
</odin:form> 
</odin:base>
</body>
</html>
<tags:SysCalControl/>

