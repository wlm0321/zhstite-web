<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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

<table border="0" id="myform3" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="330"></td>
    <td width="60" ><odin:button text="操作日志" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="未认证查询" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="已认证查询" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp导出&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp导入&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

