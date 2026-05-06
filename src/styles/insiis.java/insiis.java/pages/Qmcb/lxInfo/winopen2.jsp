<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<%
	request.getContextPath();
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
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
			<odin:textEdit property="aac001" label="社会保障号"></odin:textEdit>			
			<odin:textEdit property="aac003" label="名称"></odin:textEdit>
			<odin:textEdit property="aac147" label="证号"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aac001jzbu" label="部级人员iD"></odin:textEdit>
			<odin:select property="fkjg" label="反馈结果"></odin:select>
			<odin:textarea property="fksm" label="反馈说明"></odin:textarea>
		</tr>
		<tr>
			<td><odin:button text="提交" handler="tijiao"/></td>
			<td><odin:button text="取消" handler="quxiao"/></td>
			<odin:hidden property="hskwlsh"/>
			<odin:hidden property="lxpch"/>
		</tr>
	</table>
</odin:groupBox>
<script>
Ext.onReady(function(){
<%String expr = new String(request.getParameter("aac003").getBytes("ISO-8859-1"),"UTF-8");  %>
	var param={}
		param.aac003='<%=expr%>';
	document.all.aac003.value=param.aac003;
		param.aac147='<%=request.getParameter("aac147")%>';
	document.all.aac147.value=param.aac147;
		param.aac001jzbu='<%=request.getParameter("aac001jzbu")%>';
	document.all.aac001jzbu.value=param.aac001jzbu;
	param.aac001='<%=request.getParameter("aac001")%>';
	document.all.aac001.value=param.aac001;
	param.hskwlsh='<%=request.getParameter("hskwlsh")%>';
	document.all.hskwlsh.value=param.hskwlsh;
	param.lxpch='<%=request.getParameter("lxpch")%>';
	document.all.lxpch.value=param.lxpch;
	});
</script> 
</odin:base>
</body>
</html>

