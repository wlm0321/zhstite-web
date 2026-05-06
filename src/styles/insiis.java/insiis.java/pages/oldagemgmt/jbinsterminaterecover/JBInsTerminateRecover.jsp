<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="JBInsTerminateRecover.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居保再参保</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="doselect"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbinsterminaterecover/SaveAction.do?method=save" method="post">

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
			     <odin:select property="eac060" label="恢复原因"   codeType="EAC060" filter=" aaa105='6005'" />
			     <odin:dateEdit property="aae030" label="恢复日期" format="Ymd"/>   
			   </tr>
			   <tr> 
			  	 <odin:textEdit property="aae013" label="备注" colspan="6" width="542"/>
			   </tr>
			   <tr>			   	 
			   	 <odin:hidden property="aac001"/>
			   	 <odin:hidden property="eac059" value="6005"/>
			   </tr>
			</table>
		</odin:groupBox> 	

</odin:form>

</odin:base>
</body>
</html>
<tags:SysCalControl/>

