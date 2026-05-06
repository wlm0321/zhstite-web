<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<% 

String cardid=request.getParameter("cardid");
String ctxpathemp = request.getContextPath();

%>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>修改当前社保卡密码</title>
<script src="<sicp3:rewrite forward='md5'/>"> </script>
<script src="<sicp3:rewrite forward='globals'/>"> </script>
<odin:head/>
</head>

<body  style="overflow-y:hidden;overflow-x:hidden">
<odin:base>

 <OBJECT ID="TecsunOcx"
CLASSID="CLSID:D49BD385-AA5B-4DA3-9903-10CEDBCA3151" CODEBASE="<%=ctxpathemp %>/TecsunOcx.ocx">
</OBJECT>

<odin:form action="/sys/userAction?method=alterPassword">
<table width="94%" align="center">
<tr>
<td>
	<odin:groupBox title="更改密码" >
	<table width="100%">
	<tr>
		<td colspan="2" height="10"></td>
	</tr>
	<tr>
		<td width="60%">
			<table width="100%">
				<tr>
					<odin:textEdit label="卡号" readonly="true" property="username" value="<%=cardid%>"></odin:textEdit>
				</tr>
				<tr>
					<odin:textEdit label="旧密码" required="true" inputType="password" property="passwd" value="" tabindex="0" maxlength="6"></odin:textEdit>
				</tr>
				<tr>
					<odin:textEdit label="新密码" required="true" inputType="password" property="newpasswd" value="" maxlength="6"></odin:textEdit>
				</tr>
				<tr>
					<odin:textEdit label="确认密码" required="true" inputType="password" property="confirm" value="" maxlength="6"></odin:textEdit>
				</tr>
			</table>
		</td>
		<td width="50%">
			<table width="100%">
			<!--  
				<tr>
					<td><img src="/insiis/images/xiugai.gif" onclick="ConfirmPassword()"></td>
				</tr>
				<tr>
					<td height="4"></td>
				</tr>
				<tr>
					<td><img src="/insiis/images/qingkong.gif" onclick="clearInput()"></td>
				</tr>
				-->
				
				
				<tr>
					<td><input type="button" name="down1" value="修  改" onclick="javascript:ConfirmPassword()" id="Button2"></td>
				</tr>
				
				<tr>
					<td height="6"></td>
				</tr>
				<tr>
					<td><input type="button" name="down1" value="清  空" onclick="javascript:rewirtePasWord()" id="Button3" height="20"></td>
				</tr>
				
				<tr>
					<td height="6"></td>
				</tr>
				
				<tr>
					<td><input type="button" name="down1" value="关  闭" onclick="javascript:closew()" id="Button3" height="20"></td>
				</tr>
				
			
			</table>		
		</td>
	</tr>
	<tr>
		<td colspan="2" height="12"></td>
	</tr>
	<tr>
			   			<td align="center" colspan="6" >
							<div style="color:red;font-size:12">* 注意: 输入密码必须是六位的数字!!!</div>
						</td>
    </tr>
	</table>	
	</odin:groupBox>	
</td>	
</tr>
</table>
</odin:form>
<script>

/** 首次载入列表数据开始 */
Ext.onReady(function(){
	//
});
function ConfirmPassword(){
	  var username = document.sysUserForm.username.value;
	 
	  
	  if((null == username) ||( "" == username)){
	  	odin.cueCheckObj = document.sysUserForm.username;
	  	odin.alert("用户卡号不能为空,先读卡！",odin.doFocus);
	    return false;
	  }
	  
	  if(username.length>9){
	     odin.alert("只能对CUP卡进行密码修改，IC卡不能进行密码修改操作！");
	     return false;
	  
	  }
	  var pd = document.sysUserForm.newpasswd.value;
	  var confirm = document.sysUserForm.confirm.value;
	  var opd = document.sysUserForm.passwd.value;
	  if(opd==""){
	    odin.alert("旧密码不能为空！",odin.doFocus);
	    return false;
	  }
	  if(opd.length!=6){
	     odin.alert("输入旧密码位数不对！",odin.doFocus);
	     return false;
	  
	  }
	  
	  if(pd==""){
	  
	    odin.alert("新密码不能为空！",odin.doFocus);
	    return false;
	  }else if(pd.length!=6){
	     
	    odin.alert("输入新密码位数不对！",odin.doFocus);
	    return false;
	  }
	  
	  if(confirm==""){
	  
	    odin.alert("确认密码不能为空！",odin.doFocus);
	    return false;
	  }else if(confirm.length!=6){
	    odin.alert("输入确认密码位数不对！",odin.doFocus);
	    return false;
	  }
	  
	  if(pd != confirm){
	  	odin.cueCheckObj = document.sysUserForm.newpasswd;
	  	odin.alert("新密码和确认密码不一致！",odin.doFocus);
	    return false;
	  }
	  
	  var ErrMsg;
	  
	  //debugger;  打开读写器 ，通过ErrMsg属性取得出错信息
      //返回值：0 成功，其它失败
	  var port=document.all('TecsunOcx').Ts_iOpenPort();
     if(port!=0){//打开读写器“0” 成功，其他不成功
       ErrMsg=document.all('TecsunOcx').ErrMsg;
       document.all('TecsunOcx').Ts_iClosePort();
       alert(ErrMsg);
       return false;
      }
   
  /*    
  
  var rc_flag=document.all('TecsunOcx').Ts_iReadCardNo('123456');
  if(rc_flag!=0){
     ErrMsg=document.all('TecsunOcx').ErrMsg;
     document.all('TecsunOcx').Ts_iClosePort();
     alert(ErrMsg);
     return false;
  }
  
  var ReadCardMsg="";
  ReadCardMsg=document.all('TecsunOcx').ReadCardMsg;
  ReadCardMsg=ReadCardMsg.replace(/[ ]/g,""); 
  username=username.replace(/[ ]/g,"");
  alert(ReadCardMsg);
  alert(username);
  if(ReadCardMsg != username){
     alert("卡号不一致！请确认");
     document.all('TecsunOcx').Ts_iClosePort();
     return false;
  }
   */   
      
  //debugger; 卡控制函数:修改卡密码，重装密码，较验密码 ，通过ErrMsg属性取得出错信息
  //参数1:加密机IP
  //参数2:加密端口号
  //参数3:        01-修改密码,02-重装密码,03-校验密码
  //参数4:密码值  01时:旧密码|新密码   02时: 新密码        03时: 旧密码
  //返回值：0 成功，其它失败
     
      var para4=""+opd+"|"+pd;
      
      var flag=document.all('TecsunOcx').Ts_iCardControl("192.168.1.237","6666","01",para4);
     
      if(flag!=0){
      
          
           if(flag==-303){//未插卡
           
               document.all('TecsunOcx').Ts_iClosePort();
               alert("请确认是否已插卡！");
              
               return false;
     
           }
     
     
     
     
         ErrMsg=document.all('TecsunOcx').ErrMsg;
         document.all('TecsunOcx').Ts_iClosePort();
         odin.alert("旧密码不正确！");
         return false;
      }
  
  
     //debugger; 关闭读写器 ，通过ErrMsg属性取得出错信息
     //返回值：0 成功，其它失败
     var closep=document.all('TecsunOcx').Ts_iClosePort();
     if(closep!=0){
        ErrMsg=document.all('TecsunOcx').ErrMsg;
        odin.alert(ErrMsg);
        return false;
     }
     
     odin.alert("修改成功！");
	  
	 
}

function rewirtePasWord(){
	  
	  document.getElementById("passwd").value="";
	  document.getElementById("newpasswd").value="";
	  document.getElementById("confirm").value="";

}


function closew(){
   window.close();
}
</script>

</odin:base>
<odin:response onSuccess="doSuccess"/>
</body>
</html>

