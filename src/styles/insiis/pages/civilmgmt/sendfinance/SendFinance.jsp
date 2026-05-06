<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇支付结算</title>
<odin:head/>

<script type="text/javascript" src="SendFinance.js"></script>
<script type="text/javascript" src=toxmlStub.js></script>
<script type="text/javascript" src="getSendNumStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar></odin:opLogButtonForToolBar>
	<odin:buttonForToolBar isLast="true" text=""/>
</odin:toolBar>

<tags:SysParam/>

<table width="98%">
	<tr>
		<td>
			<odin:groupBox title="财政发送" >
			   	<table width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>
			   			<odin:select property="aab301" label="所属区" codeType="AAB301" editor="false" filter=" aaa102 in('330402','330403','330411') " required="true"/>
			   			<odin:dateEdit property="aae002" label="业务期" format="Ym" colspan="4" onchange="aae002Change()"/>
			   			<odin:hidden property="sendResult"/>
			   			<td colspan="2">
			   				<table>
			   					<tr>
			   						<td align="center" >
			   							<odin:button text="&nbsp;&nbsp;发&nbsp;&nbsp;送&nbsp;&nbsp;" handler="selectLC"/>
			   						</td>
			   					</tr>
			   				</table>
			   			</td>
			   		</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
</table>

<script>
	Ext.onReady(function(){
		document.all.aae002.value = SysParam.pyym;
	});
</script>

</odin:base>
</body>
</html>

