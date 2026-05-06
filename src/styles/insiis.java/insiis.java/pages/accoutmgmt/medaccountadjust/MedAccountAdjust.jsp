<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
   <title>医保账户调整</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MedAccountAdjust.js"></script>
<script type="text/javascript" src="findPersonInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/medaccountadjust/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="search" onPersonCleared="" />
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<odin:groupBox title="医保账户调整">
   <table width="100%">
    <tr>
	    <tags:BasicCorpInfoSimple dispWidth="540"/>
    </tr>
    </table>
   <table width="100%">
	<tr>
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac003"/>
	</tr>
	<tr>
		<odin:textEdit property="eke094" label="基本医疗账户" required="true" value="0"></odin:textEdit>
		<odin:textEdit property="eke095" label="公务员补助账户" required="true" value="0"></odin:textEdit>
		<odin:textEdit property="eke096" label="城镇职工补助账户" required="true" value="0"></odin:textEdit>
	</tr>
	<tr>
	    <odin:textarea property="aae013" label="备&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;注&nbsp;&nbsp;&nbsp;" rows="3" colspan="10"/>
	</tr>
   </table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

