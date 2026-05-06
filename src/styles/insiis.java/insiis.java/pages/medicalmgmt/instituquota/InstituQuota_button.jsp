<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
	      function doSave()
		  {
		      alert('按钮单击事件触发！');     
		  }
</script>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="新增" handler ="doSave" /></td>
    <td width="40"><odin:button text="保存" handler ="doSave" /></td>
    <td width="40"><odin:button text="复制" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

