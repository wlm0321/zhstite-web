<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>异地安置帐户提取</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="payForPatientRelocated.js"></script>
<script type="text/javascript" src="isTheManStub.js"></script>
<script type="text/javascript" src="showMedAccStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script>
		      function doprint(){
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)"  handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforpatientrelocated/SaveAction.do?method=save" method="post">
<tags:BasicMedNewInfo  onPersonSelected="checkRetrieAdminAudit" />
<table width="98%" >
<tr>
  <td>
  	
     <odin:groupBox title="帐户信息">	
		<table border="0" cellpadding="0" cellspacing="0" align="center" width="100%" >
		<odin:tabLayOut/>
			<tr>
				<odin:hidden property="aac001" />
				<odin:hidden property="akc021" />
				<odin:hidden property="aaz001" />
				<odin:textEdit property="zhye" label="帐户余额" readonly="true"></odin:textEdit>
				<odin:textEdit property="elc007" label="可领取帐户金额" ></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	
</td></tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

