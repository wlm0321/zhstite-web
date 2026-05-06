<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
	String description = SysUtil.getCacheCurrentUser().getUser().getDescription();
	String operatorname = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
	//System.out.println(userid);
    if(userid ==null){%>
    	<script type="text/javascript">
    		alert('登陆超时，请重新登陆！');
    	</script>
<%   	response.sendRedirect(request.getContextPath()+"/ReLogon.jsp");
    }
%>
<script type="text/javascript">
var userid="<%=userid%>";
var description="<%=description%>";
var operatorname="<%=operatorname%>";
</script>
<title>市名卡推送</title>
<odin:head/>
<script type="text/javascript" src="municipalCard.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<table width="100%"  >
	<tr colspan="2">
		<td align="center">
			<odin:textEdit property="aae135" label="身份证" colspan="4" maxlength="18"/>	
		</td>
		<td>
			<odin:button handler="doquery" text="&nbsp;&nbsp;推&nbsp;&nbsp;送&nbsp;&nbsp;"></odin:button>
		</td>
	</tr>
</table>
<script>
	Ext.onReady(function(){
		//query();
	});
</script>
</body>
</html>


