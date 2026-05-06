<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gbk" />
<%
    String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
	String description = SysUtil.getCacheCurrentUser().getUser().getDescription();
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
	function clvilReminder(){
		if(description!=null&&description=="民政"){
			window.showModalDialog("pages/civilcommon/civilreminder/civilreminder.jsp",window,"status:no;scroll:yes;dialogWidth:480px;dialogHeight:330px");
		}else{
			null;
		}
	}
</script>
<script type="text/javascript" src="civilreminder.js"></script>
</head>
<body background="img/welcome.jpg" onload="clvilReminder()">
</body>
</html>

