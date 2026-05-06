<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>公务员困难补助</title>
<odin:head/>
<odin:MDParam></odin:MDParam>              
<script type="text/javascript" src="PayForEspecialServant.js"></script>
<script type="text/javascript" src="isAppGraStub.js"></script>
<script type="text/javascript" src="subCardNumStub.js"></script>
<script type="text/javascript" src="subProStub.js"></script>
</head>
<body>  
<odin:base>
<br>
<br>
<tags:BasicMedNewInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>T</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<odin:form styleId="payForEspeialServantForm" action="/com/insigma/siis/local/module/medicalmgmt/payforespecialservant/SaveAction.do?method=save" method="post">
<table width="98%">
<tr>
<td>
<odin:groupBox title="输入补助金额">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr> 
	 <odin:textEdit property="aae001" label="年度" required="true" size="12" onblur="doQuery()"/>
	 <odin:textEdit property="eka020" label="补助基数" size="12" required="true" onchange="checkelc007()"/> 
	 <odin:textEdit property="eaa022" label="补助比例" size="12" required="true" onchange="checkelc007()"/>
   </tr>
   <tr> 
     <odin:textEdit property="elc007" label="补助金额" size="12" required="true" /> 
	 <odin:textEdit property="aae013" label="备注说明" size="40"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="aac003"/>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

