<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@page import="java.lang.*" %>
<%@page import="java.net.URLDecoder"%>
<html>
<head>
<%	//response.setHeader("contentType", "text/html; charset=GBK”);
	request.getContextPath();
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);

%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>会商信息处理</title>
<odin:head/>
<script type="text/javascript" src="weiopen.js"></script>
<script type="text/javascript" src="hsjoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:groupBox title="会商反馈">
	<table>
		<tr>
			<odin:textEdit property="aac001" label="业务系统人员id" readonly="true"></odin:textEdit>			
			<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
			<odin:textEdit property="aac147" label="身份证号" readonly="true"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aac001jzbu" label="部级人员iD" readonly="true"></odin:textEdit>
			<odin:select property="fkjg" label="反馈结果" codeType="FKJG"></odin:select>
			<odin:textarea property="fksm" label="反馈说明"></odin:textarea>
		</tr>
		<tr>
			<odin:textEdit property="xxzy" label="备注" colspan="6" width="600"></odin:textEdit>
		</tr>
		<tr>
			<td><odin:button text="提交" handler="tijiao"/></td>
			<td><odin:button text="取消" handler="quxiao"/></td>
			<odin:hidden property="hskwlsh"/>
			<odin:hidden property="lxpch"/>
		</tr>
	</table>
</odin:groupBox>
<script><!--
Ext.onReady(function(){
	var oweData = window.dialogArguments;

   <%
   String expr =new String(request.getParameter("aac003").getBytes("ISO-8859-1"),"GBK");   %>
	var param={}
		
	document.all.aac003.value=oweData[1];
	document.all.xxzy.value=oweData[6];
	
		param.aac147='<%=request.getParameter("aac147")%>';
	document.all.aac147.value=param.aac147;
		param.aac001jzbu='<%=request.getParameter("aac001jzbu")%>';
		if(param.aac001jzbu=='null')
		document.all.aac001jzbu.valu="";
		else document.all.aac001jzbu.value=param.aac001jzbu;
	param.aac001='<%=request.getParameter("aac001")%>';
	document.all.aac001.value=param.aac001;
	param.hskwlsh='<%=request.getParameter("hskwlsh")%>';
	document.all.hskwlsh.value=param.hskwlsh;
	param.lxpch='<%=request.getParameter("lxpch")%>';
	document.all.lxpch.value=param.lxpch;
	});
--></script> 
</odin:base>
</body>
</html>

