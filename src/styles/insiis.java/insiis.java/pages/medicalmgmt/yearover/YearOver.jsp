<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>年度结转</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="yearOver.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<body>
<odin:base>
<br>
<odin:groupBox title="医保年度结转信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	 <tr>	
	    <odin:textEdit property="aae001" label="医保年度" required="true" onblur="isNumber()" width="145"/> 			    					
		<td colspan="3">
		</td>	     		
		<td align="left" colspan="1"><odin:button text="医保年度结转" handler ="doSave" /></td>
	</tr>
</table>
</odin:groupBox>
</odin:base>
</body>
</html>

