<%@ page contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<script src="basejs/md5.js"> </script>
<title>浙大网新社会保险信息管理系统</title>
<style type="text/css">
<!--
body{
 text-align: center;margin:0px; padding:0px;background-color: #FFFFFF; 
 font-size:12px; font-family:Verdana, Arial, Helvetica, sans-serif,宋体; background:url(img/login/bady.gif) repeat-x top;
}
.maintext{
color:#024c7e;font-size:12px; font-family:Verdana, Arial, Helvetica, sans-serif,宋体; 
}
#header{
 margin:0px auto;width:1003px; height:auto;
}
#header_top{ 
  float:left;width:1003px; height:167px; background:url(img/login/header.gif) repeat-x;
}
/*核心中间部分内容*/
#center{
 margin:0px auto;width:1003px; height:auto;
}
#center_left{
 float:left;width:533px; height:282px; background:url(img/login/login_02.jpg) no-repeat;
}
#center_right{
 float:right;width:470px; height:282px; background:url(img/login/login_03.jpg) no-repeat;
}
#center_right #text{
 float:left; padding:20px 0px 0px 5px; width:400px; height:200px; 
}
#center_right #text ul{
 float:left;list-style:none; margin:0px; padding:0px;
}
#center_right #text ul li{ 
 float:left; text-align:left; color:#024c7e; font-size:12px; width:300px; line-height:25px;margin:0px 0px 5px 0px;
}
#foot{
 margin:0px auto;width:1003px;
}
#foot_bady{
width:1003px; height:127px; background:url(img/login/foot.jpg) repeat-x top; background-color:#D4F4FF;
}
#foot_bady span{ 
  font-size:12px; color:#024c7e; text-align:center;
}
.btn{ 
 width:170px; border:1px #B2B2B2 solid; height:22px; 
}
.btn2{ 
 width:130px; border:1px #B2B2B2 solid; height:22px; 
}
-->
</style>
<script language="JavaScript"><!--
function page_init(){
	window.onresize = fitScreen;
	fitScreen();
	document.all("username").focus();
};


function submitLoginForm(){
  var username = document.logonForm.username.value;
  var passwd = document.logonForm.passwd.value;
  var verifycode = document.logonForm.verifycode.value;
  
  if (username ==null || username==""){
    alert('请输入用户名');
    document.all("username").focus();
    return false;
  }
//  if (verifycode ==null || verifycode==""){
 //   alert('请输入验证码');
  //  document.all("verifycode").focus();
 //   return false;
 // }
  
  document.logonForm.username.value = username.toLowerCase(); 
  document.logonForm.passwd.value = hex_md5(passwd);
  return true;
};

function fitScreen(){
  var height = document.body.clientHeight;
  height = height - 576 ;
  if (height < 0 )
    height = 0;
  //alert(height);
  if (height>0){
    document.all.bottom.style.height = height;
    document.all.bottom.style.visibility = 'visible';
  }
  else{
    document.all.bottom.style.height = 0;
    document.all.bottom.style.visibility = 'hidden';
  };
};

/*
function checkKey() 
{
  if(13 == window.event.keyCode){
    document.logonForm.submitbtn.click();
  }
};

document.onkeydown=checkKey;
*/
--></script>
</head>
<body onload="javascript:page_init();" >

	<div id="header">
	<div id="header_top"></div>
	</div>
	<!--中间 center-->
	<div id="center">
	<div id="center_left"></div>
	<div id="center_right">
	<div id="text">
	<form name="logonForm"
		action="<%=request.getContextPath()%>/logonAction.do" method="post" onsubmit="return submitLoginForm()">
	
	<table border="0" align="left" class="maintext">
	<tr>
		<td >
		用户名：
		</td>
		<td>
		<input name="username" id="username" type="text" class="btn" value="" tabindex="1">
		</td>
	</tr>
	<tr>
		<td>
		密&nbsp;&nbsp;&nbsp;码：
		</td>
		<td>
		<input name="passwd"  type="password" class="btn"  tabindex="2">
		</td>
	</tr>
	<tr>
		<td>
		验证码:
		</td>
		<td>
		<input name="verifycode" type="text" size="8" tabindex="3">
		<img src="/insiis/verifyCode" style="vertical-align: middle"/>
		</td>
	</tr>
	<tr>
		<td colspan="2" align="center">
		<div style="margin:8px 0px 0px 10px; width:200px; float:left;">
		  <input name="submitbtn" type="image" src="img/login/btn.gif" tabindex="4">
		</div>
		</td>
	</tr>
	</table>
	<!--
	<ul>
	<li>用户名：<input name="username" id="username" type="text" class="btn" tabindex="1"></li>
	<li>密&nbsp;&nbsp;&nbsp;码：<input name="passwd"  type="password" class="btn"  tabindex="2"></li>
	<li>验证码：<input type="text" class="btn2"  tabindex="3" readonly="readonly"> <b>2345</b>
	</li>
	</ul>
	<div style="margin:8px 0px 0px 10px; width:200px; float:left;"><input name="" type="image" src="img/login/btn.gif" tabindex="4"></div>
	  -->
	
	</form>
	</div>
	</div>
	</div>
	<div id="foot">
	<div id="foot_bady">
	<span>技术支持：浙江网新恩普软件有限公司<br>总机：0571-88911222 客服热线：0571-88933535</span>
	</div>
	</div>
<div id="bottom" style="background:url(img/login/bottom.jpg) repeat-x;"></div>
</body>
<sicp3:errors />
</html>

