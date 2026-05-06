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
<title>企业退休待遇审核详细信息</title>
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
<table width="98%" align="center" >
<tr><td>
<odin:groupBox title="调资人群详细信息">
 <table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:textEdit property="RTDATE" label="本次调整总人数"  required="false" disabled="true"/> 
     <odin:textEdit property="BGDATE" label="本次调整单位数"  required="false" disabled="true"/>   
   </tr>
</table>
</odin:groupBox>
</td>
</tr>

</table>
<table border="0" id="myform1" align="center" width="750"  cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="260"></td>
    <td></td>
    <td width="60"><odin:button text="关 闭" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

