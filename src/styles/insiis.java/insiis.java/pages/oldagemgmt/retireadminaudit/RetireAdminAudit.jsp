<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="RetireAdminAudit.js"></script>
<script type="text/javascript" src="checkAuditStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老退休审批</title> 
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/retireadminaudit/SaveAction.do?method=save" method="post">
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="原单位信息">
   		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
 		<odin:tabLayOut/>
   			<tr>
   				<odin:textIconEdit property="aab001n" label="原单位编码" size="22" readonly="true"/>
				<odin:textEdit property="aab004n" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp" readonly="true" size="43" /> 
	 			<td></td><td></td>
   			</tr>
   		</table>
   	</odin:groupBox>
   	<odin:groupBox title="变更信息">
		<odin:tabLayOut />
		<tr>
			<td>
			<table cellpadding="0" cellspacing="0" width="">
				<tr>
					<tags:BasicCorpInfoSimple dispWidth="248" required="true" selectSuccess="doChange"/>
					<odin:select property="eac120" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp变更原因" codeType="EAC120"/>
				</tr>
				 <tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="4" size="76"/>	
		   		</tr>
			</table>
			</td>
		</tr>
	</odin:groupBox>
   	<odin:hidden property="aac001"/>
   	<odin:hidden property="aaz159"/>
   	<odin:hidden property="aaz001n" />
</odin:form> 
</odin:base>
</body>
</html>
<tags:SysCalControl/>

