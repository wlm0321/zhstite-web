<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
   
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="feishuidowning.js"></script>  
<script type="text/javascript" src="getFeiShuidowningStub.js"></script>  
<script type="text/javascript" src="getDuiZhangdowningStub.js"></script>  
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
</head>
<body> 

<odin:base>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>


	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="下载"  handler="setValue" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall" isLast="true"/>	
	</odin:toolBar>
	<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
	</table>
	

	   <odin:groupBox title="下载时间">
	   		<table>
	   			<tr>
	   				<odin:dateEdit property="aae002a" label="业务期(起)"></odin:dateEdit>
	   				<odin:dateEdit property="aae002b" label="业务期(终)"></odin:dateEdit>
	   			</tr>
	   		</table>
	   </odin:groupBox>
	   
	   <odin:groupBox title="本地对账数据">
	   		<table>
	   			<tr>
	   				<odin:textEdit property="certificateno_bd" label="本期总笔数"></odin:textEdit>
	   				<odin:textEdit property="paymoney_bd" label="本期总金额"></odin:textEdit>
	   			</tr>
	   			<tr>
	   				<odin:textEdit property="paymoneyz_bd" label="本期总征收"></odin:textEdit>
	   				<odin:textEdit property="paymoneyf_bd" label="本期总冲正"></odin:textEdit>
	   			</tr>
	   		</table>
	   </odin:groupBox>
	   
	   <odin:groupBox title="统一平台对账数据">
	   		<table>
	   			<tr>
	   				<odin:textEdit property="certificateno_ty" label="统一平台总笔数"></odin:textEdit>
	   				<odin:textEdit property="paymoney_ty" label="统一平台总金额"></odin:textEdit>
	   			</tr>
	   			<tr>
	   				<odin:textEdit property="paymoneyz_ty" label="统一平台总征收"></odin:textEdit>
	   				<odin:textEdit property="paymoneyf_ty" label="统一平台总冲正"></odin:textEdit>
	   			</tr>
	   		</table>
	   </odin:groupBox>
	   
	   
</odin:base>
<script >  
</script>
</body>
</html>

