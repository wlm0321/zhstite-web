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
<title>数据交换</title>
<odin:head/>
<script type="text/javascript" src="shujujiaohuanStub.js"></script>
<script type="text/javascript" src="shujujiaohuan.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<table>
	<tr>
		<td>
			<odin:select property="aab301" label="区划编码" codeType="AAB301" filter="aaa102 in('330402','330403','330411')"></odin:select>
		</td>
		<td>
			<odin:dateEdit property="aae042" label="上传年月" format="Ym" required="true"/>
		</td>
		<td>
			<odin:textEdit property="aab302" label="上传次数" ></odin:textEdit>
		</td>
		<td>
			<odin:button handler="query" text="数据上传"></odin:button>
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

