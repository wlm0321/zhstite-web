<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ page import="com.insigma.odin.framework.persistence.HBUtil" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%
	String REP_SRV_ADDR=HBUtil.getValueFromTab("aaa005","aa01","aaa001='REP_SRV_ADDR'");
	String REP_SRV_NAME=HBUtil.getValueFromTab("aaa005","aa01","aaa001='REP_SRV_NAME'");
	String REP_OCX_ADDR=HBUtil.getValueFromTab("aaa005","aa01","aaa001='REP_OCX_ADDR'");
	String repid=request.getParameter("repid");

	//2010 5.5 李桂
	String serverIP=request.getServerName();
	//System.out.println(serverIP);
	if(REP_SRV_ADDR.indexOf(";")>-1){
	String[] serverAdd = REP_SRV_ADDR.split(";");
		if(serverAdd.length>1){
			//if ("10.22.50.102".equals(serverIP) || "10.22.50.103".equals(serverIP) || "10.22.50.115".equals(serverIP)){
			//	REP_SRV_ADDR=serverAdd[2];
			//}else if ("154.80.7.22".equals(serverIP)){
			//	REP_SRV_ADDR=serverAdd[3];
			//}else{
			//	REP_SRV_ADDR=serverAdd[0]+";"+serverAdd[1];
			//}	
			if ("10.22.50.102".equals(serverIP) || "10.22.50.103".equals(serverIP) || "10.22.50.115".equals(serverIP)){
				REP_SRV_ADDR=serverAdd[1];
			}else if ("154.80.7.22".equals(serverIP)){
				REP_SRV_ADDR=serverAdd[3];
			}else{
				REP_SRV_ADDR=serverAdd[0];
			}
		}
	}	
	//////////////////////////////////////////////
	
	String queryName=request.getParameter("queryname");
	String param=request.getParameter("param");
	param=java.net.URLDecoder.decode(param,"utf-8");
	//String preview=request.getParameter("preview");
	String repmode=request.getParameter("repmode");
	if(queryName==null){
		queryName="";
	}
//	if(preview==null){
//		preview="true";
//	}
//	String repmode="3";
//	if(preview.equalsIgnoreCase("true")){
//		repmode="3";
//	}else if(preview.equalsIgnoreCase("false")){
//		repmode="2";
//	}
%>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title><%=(repmode.equals("2")?"AUTO CLOSE PRINT":"单据打印")%></title>
</head>
<body Leftmargin="0" topmargin="0"  rightmargin="0" bottommargin="0">
<OBJECT width ="100%"  height="100%" align =center hspace=0 vspace=0
      classid="clsid:569FCF6D-D079-47AC-902C-DCE4398DA4FE"
      codebase="<%=REP_OCX_ADDR%>/CXDYProj1.ocx#version=1,0,0,10">		  <!-- ACTIVE FORM报表显示插件地址 -->
      <PARAM NAME="D_REP_MODE"      VALUE="<%=repmode%>"				> <!-- 报表调用模式 -->
      <PARAM NAME="D_HTTP_SERVER"   VALUE="<%=REP_SRV_ADDR%>"          	> <!-- 报表服务地址 -->
      <PARAM NAME="D_SERVER_DIR"    VALUE="<%=REP_SRV_NAME%>"           > <!-- 报表服务名称 -->
      <PARAM NAME="D_REPID"         VALUE="<%=repid%>"                  > <!-- 报表编码 -->
      <PARAM NAME="D_QUERYNAME"     VALUE="<%=queryName%>"              > <!-- 查询编码 -->
      <PARAM NAME="D_USERID"        VALUE="<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>"                        > <!-- 用户编码 -->
      <PARAM NAME="D_PASSWORD"      VALUE="0000"                        > <!-- 用户密码 -->
      <PARAM NAME="D_USERNAME"      VALUE="<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>"                    > <!-- 用户名称 -->
      <PARAM NAME="D_DEP_ID"        VALUE="01"                          > <!-- 部门编码 -->
      <PARAM NAME="D_DEP_NAME"      VALUE="计算机中心"                    > <!-- 部门名称 -->
      <PARAM NAME="D_PARAMSTR"      VALUE="<%=param%>"                  > <!-- 参数串 -->
      <PARAM NAME="D_R_DATA"        VALUE=""                            > <!-- 远程数据地址 -->
      <PARAM NAME="D_COLOR_BORDER"  VALUE="9394438"                     > <!-- 插件边框颜色 -->
      <PARAM NAME="D_COLOR_BACK"    VALUE="15326925"                    > <!-- 插件背景颜色 -->
      <PARAM NAME="D_APPLY_LEVEL"   VALUE="standard"                    > <!-- 报表插件应用模式 -->
      <PARAM NAME="D_DEF_PRINTER"   VALUE=""                            > <!-- 缺省打印机名称 -->
    </OBJECT>
</body>
<%
if(repmode.equals("2")||repmode.equals("3")){
%>
<script LANGUAGE="JavaScript">
     setTimeout("window.close()",1500);
</script>
<%
} 
%>
</html>

