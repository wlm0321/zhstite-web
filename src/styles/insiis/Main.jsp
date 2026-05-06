<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3" %>
<%@ page import="java.util.*" %>
<%@ page import="com.insigma.odin.framework.util.DateUtil" %>
<%@ page import="com.insigma.odin.framework.sysmanager.module.user.UserPwdLogUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gbk" />
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
<title>浙大网新社会保险信息管理系统</title>
<OBJECT	id=ICCInterCtl	align="CENTER" WIDTH=0 HEIGHT=0	codeBase=ICCInterActiveX.CAB#version=1,0,0,1 classid=CLSID:E1A18D2F-3C3A-496B-8A7C-2FF96AD67066></OBJECT>

<OBJECT ID="TestMfcAtl_Control"
	codeBase="../basejs/download/ImScan.CAB#version=1,0,0,0" WIDTH=222
	HEIGHT=222 classid="CLSID:6BF30F04-9F4A-4A4D-9477-987FF285B75D">
	<PARAM NAME="_Version" VALUE="65536">
	<PARAM NAME="_ExtentX" VALUE="12806">
	<PARAM NAME="_ExtentY" VALUE="1747">
	<PARAM NAME="_StockProps" VALUE="0">
</OBJECT>
<script type="text/javascript">
	var helpwin = null;
	var g_contextpath='<%=request.getContextPath()%>';
	var g_username='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
	function logout(){
	  if (confirm('确定要退出系统吗?')) 
	    window.top.location.href=g_contextpath+'/logoffAction.do';
	}
	
	function openHelpWin(){
		if (helpwin){
			try{
				helpwin.focus();
				return;
			}
			catch(e){
				helpwin = null;
			}
		}
		helpwin = window.open('help/index.jsp','帮助',''+"height=" + (screen.availHeight-150) +
	",width=" + (screen.availWidth-100)+",top=0,left=0");
		helpwin.focus();
	}
	
	function openChangePasswordWin(){
		//var win = window.open('sys/changePWAction.do','修改密码','status=no,toolbar=no,height=180,width=450');
		//win.focus();
		odin.showWindowWithSrc1('passWin', 'sys/changePWAction.do');
	}
	
</script>
<odin:head/>
<script type="text/javascript" src="basejs/dateutil.js"></script>
<script type="text/javascript" src="basejs/index.js"></script>
<script>Ext.BLANK_IMAGE_URL = '<%=request.getContextPath()%>/basejs/ext/resources/images/default/s.gif';</script>
<link href="css/index.css" rel="stylesheet" type="text/css" />
<odin:treemenu/>

</head>
<body>
<script type="text/javascript">

</script>
<div id="header">
<div id="header_top"> 
<object classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=7,0,19,0" width="1023" height="34" title="浙大网新社会保险信息管理系统">
  <param name="movie" value="img/top2.swf" />
  <param name="quality" value="high" />
  <param>
</object>

<%  
String path = request.getContextPath();  
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";  
%>
<!--<OBJECT ID="TestMfcAtl_Control"-->
<!--	codeBase="<%=basePath %>/ImScan.CAB#version=1,0,0,0" WIDTH=222-->
<!--	HEIGHT=222 classid="CLSID:6BF30F04-9F4A-4A4D-9477-987FF285B75D">-->
<!--	<PARAM NAME="_Version" VALUE="65536">-->
<!--	<PARAM NAME="_ExtentX" VALUE="12806">-->
<!--	<PARAM NAME="_ExtentY" VALUE="1747">-->
<!--	<PARAM NAME="_StockProps" VALUE="0">-->
<!--</OBJECT>-->


</div>
<!--头部菜单　header_nav-->
<div id="header_nav">
<div id="header_logo"></div>
<div id="header_bady">
<table width="706" height="33" border="0" align="right" cellpadding="0" cellspacing="0">
  <tr>
    <td align="right" class="td">欢迎您,<b><script type="text/javascript">document.write(g_username);</script></b>&nbsp;</td>
    <td width="10" valign="bottom"><img src="img/index/nav.gif" ></td>
	<td width="20"><img src="img/index/time.gif" width="15" height="15"></td>
	<td width="105" class="td" nowrap>
          <%=DateUtil.getChineseDate(Calendar.getInstance())%>
    </td>
	<td width="40" class="td">
		<%=DateUtil.getChineseWeekday(Calendar.getInstance())%>
	</td>
    <td width="10" valign="bottom"><img src="img/index/nav.gif" ></td>
    <td width="20"><img src="img/index/right.gif" width="16" height="13"></td>
    <td width="165" class="td">系统版本:<script type="text/javascript">document.write(odin.version);</script></td>
    <td width="10" valign="bottom"><img src="img/index/nav.gif" ></td>
    <td width="20"><a href="#"><img src="img/index/keyedit.gif" width="14" height="15" border="0"></a></td>
    <td width="55" class="td"><a href="javascript:openChangePasswordWin()">修改密码</a></td> 
    <td width="10" valign="bottom"><img src="img/index/nav.gif"></td>
    <td width="20"><a href="#"><img src="img/index/help.gif" width="14" height="15" border="0"></a></td>
    <td width="30" class="td"><a href="javascript:openHelpWin()">帮助</a></td> 
    <td width="10" valign="bottom"><img src="img/index/nav.gif"></td>
    <td width="20"><a href="javascript:logout()"><img src="img/index/back.gif" width="15" height="15" border="0"></a></td>
    <td width="30" class="td"><a href="javascript:logout()">退出</a></td>
  </tr>
</table>
</div>
</div>
</div>

<div id="mainmenu2">
 <table border="0" cellpadding="0" width="100%" height="100%" cellspacing="0" style="clear:both">
 	<tr>
 	<td id="mainmenu">
 	</td>
 	</tr>
 </table></div>
<div id="bizarea"></div>
<odin:window id="passWin" src="blank.html" title="修改密码"></odin:window>
<odin:window id="passWin1" src="blank.html" title="您密码从未修改，请修改密码后访问" modal="true" closable="false"></odin:window>
</body>
 <sicp3:errors/>
 
 <script>
 <%if (UserPwdLogUtil.getUpdateTime(request) == null) {%>
	Ext.onReady(function() {
		odin.showWindowWithSrc1('passWin1', 'sys/changePWAction.do');
	})
	
	<%}%>
 </script>
</html>


