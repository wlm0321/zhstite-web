<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政医疗救助结算</title>
<odin:head/>
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
	var userid="<%=userid%>";
</script>
<script type="text/javascript" src="MedicalRescuePayBalance.js"></script>
<script type="text/javascript" src="payBalanceStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
	
</odin:keyMap>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>

<tags:SysParam/>
<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/civilmgmt/medicalrescuepaybalance/PayBalanceAction.do?method=payBalance" method="post">

<table width="98%">
	<tr>
		<td>
			<odin:groupBox title="待遇支付结算" >
			   	<table width="100%"  cellpadding="0" cellspacing="0" >
			   	<odin:tabLayOut/>	   			
			   		<tr>
			   			<odin:select property="aab301" label="所属区" codeType="AAB301" editor="false" filter=" aaa102 in('330402','330403','330411') " required="true"/>
			   			<odin:dateEdit property="aae002" label="业务期" format="Ym" colspan="4" onchange="aae002Change()"/>
			   			<odin:hidden property="aae002dq"/>
			   			<td colspan="2">
			   				<table>
			   					<tr>
			   						<td align="center" >
			   							<odin:button text="&nbsp;&nbsp;结&nbsp;&nbsp;算&nbsp;&nbsp;" handler="doCount"/>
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
		document.all.aae002dq.value = SysParam.pyym;
	});
</script>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

