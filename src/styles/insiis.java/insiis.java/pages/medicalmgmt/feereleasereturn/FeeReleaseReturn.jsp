<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>直管(老办法)包干费收回</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToCompactString(s.getSysdate());
%>
<odin:base>

<script type="text/javascript" src="FeeReleaseReturn.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/feereleasereturn/SaveAction.do?method=save">
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>

			
<table width="98%" align="center">

		<odin:groupBox title="收回">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">

   			<tr>
   				<odin:hidden property="aac001"/>
   				<odin:hidden property="aaz001"/>
   				<odin:hidden property="ead001"/>
	   			<odin:textEdit property="aab001" label ="单位编码" />
				<odin:textEdit property="aab004" label ="单位名称" />
				<odin:textEdit property="ead031_fa" label ="发放金额" />
			</tr>
			<tr>
				
				<odin:dateEdit property="aae030" label="收回时间"  format="Ymd" value="<%=date %>" onchange="compute()"/>
				<odin:textEdit property="ead031" label ="收回金额" />
				<odin:textEdit property="aae013" label ="备注" />
			</tr>
			
			</table>
		</odin:groupBox> 
</table>

</odin:form>

</odin:base>
</body>
</html>
<tags:SysParam/>

