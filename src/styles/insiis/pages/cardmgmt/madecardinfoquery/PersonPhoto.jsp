<%@ page language="java" contentType="text/html; charset=GBk"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String aac001 = request.getParameter("aac001");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBk">
<title>照片</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript"></script>
	<table>
		<tr>
			<td><img id="pic1" width="80" alt="无照片" height="99" /></td>
		</tr>
	</table>
	<script>
	Ext.onReady(function(){
		var aac001=<%=aac001%>;	
        findPersonPhotoInfo(aac001);
	});
	
	function findPersonPhotoInfo(aac001){            
  		document.all('pic1').src=contextPath+"/com/insigma/siis/local/module/cardmgmt/madecardinfoquery/FindPersonPhotoInfoAction.do?method=findPersonPhotoInfo&&aac001="+aac001+"&index=0";
	}
</script>
</odin:base>
</body>
</html>

