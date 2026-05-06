<html>
<%
	String verifyCode = (String)session.getAttribute("verifycode");
%>
<body>
starcode<%=verifyCode %>endcode
</body>
</html>

