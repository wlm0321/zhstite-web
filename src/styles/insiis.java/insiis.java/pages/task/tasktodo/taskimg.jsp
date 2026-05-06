<%@ page import="com.insigma.siis.local.module.task.tasktable.TaskTableVS,oracle.sql.CLOB,java.util.*"%>
<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/task/tasktodo/tasktodo.js"></script>
<body>
<script type="text/javascript" src="query0Stub.js"></script>
<script type="text/javascript" src="query1Stub.js"></script>
<script type="text/javascript" src="getCloblistStub.js"></script>
<table border="0" id="table1" align="center"   cellpadding="0" cellspacing="0" >
	<tr> 
 		<td > <odin:button text="打印(<U>Q</U>)" handler ="doPrint"  /> 
	</tr>
</table>

<%
    String aaz308 = request.getParameter("aaz308");
    TaskTableVS aa= new TaskTableVS();
	List<String> list = aa.query1(aaz308);
	Iterator<String> iterator = list.iterator();
	while(iterator.hasNext()){
		String clob = iterator.next();
%>
<img src="data:image/png;base64,<%=clob %>"  width="100%" height="100%" />
<%}
%> 
</body>
</html> 

