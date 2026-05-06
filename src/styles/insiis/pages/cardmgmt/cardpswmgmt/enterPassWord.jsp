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
<title>输入密码窗口</title>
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
	<odin:groupBox title="输入密码" >
	<table width="100%">
	<tr>
		<td colspan="2" height="10"></td>
	</tr>
	<tr>
		<td width="100%">
			<table width="100%">
				
				<tr>
					<odin:textEdit label="请输入密码" required="true" inputType="password" property="newpasswd" value="" maxlength="6"></odin:textEdit>
					<td><input type="button" name="down1" value="确  定" onclick="javascript:ConfirmPassword()" id="Button2" onkeydown="javascript:enterkey()" ></td>
					<td><input type="button" name="down1" value="重  置" onclick="javascript:rewirtePasWord()" id="Button3" height="20"></td>
				</tr>
				
			</table>
		</td>
		
	</tr>
	<tr>
		<td colspan="2" height="12"></td>
	</tr>
	<tr>
			   			<td align="center" colspan="6" >
							<div style="color:red;font-size:12">* 注意: 输入密码后请按确定按钮，或者单击重置,初始密码为"123456"</div>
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
function enterkey(){
var entercode=window.event.keyCode;
 
  if(entercode=="13"){
     ConfirmPassword();
  }
}

function ConfirmPassword(){

    var psw=document.getElementById("newpasswd").value;
    if(psw==""||psw==null){
       odin.alert("输入密码不能为空！");
       return false;
    }
    
    if(psw.length!=6){
       odin.alert("输入密码位数不对！");
       return false;
    }
    
    window.returnValue=psw;
    window.close();


}

function rewirtePasWord(){
	 
	 
	  
	  var ErrMsg;
	  
	  //debugger;  打开读写器 ，通过ErrMsg属性取得出错信息
      //返回值：0 成功，其它失败
	  var port=document.all('TecsunOcx').Ts_iOpenPort();
     if(port!=0){//打开读写器“0” 成功，其他不成功
       ErrMsg=document.all('TecsunOcx').ErrMsg;
       document.all('TecsunOcx').Ts_iClosePort();
       odin.alert(ErrMsg);
       return false;
      }
      
     //debugger;  读卡号,通过ReadCardMsg 属性取得 读卡内容。 ErrMsg取得出错信息
	//参数1:卡密码
	//Ts_iReadCardNo('密码')
    //返回值：0 成功，其它失败
    /*
  var rc_flag=document.all('TecsunOcx').Ts_iReadCardNo('123456');
  if(rc_flag!=0){
     ErrMsg=document.all('TecsunOcx').ErrMsg;
     document.all('TecsunOcx').Ts_iClosePort();
     alert(ErrMsg);
     return false;
  }
  var ReadCardMsg=document.all('TecsunOcx').ReadCardMsg;
  
  //根据返回的信息取卡号
  if(ReadCardMsg!=username){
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
     
      var para4="123456";
      var flag=document.all('TecsunOcx').Ts_iCardControl('192.168.1.237','6666','02',para4);
      if(flag!=0){
        
         ErrMsg=document.all('TecsunOcx').ErrMsg;
         document.all('TecsunOcx').Ts_iClosePort();
         odin.alert("密码重置不成功！");
         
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
     
     window.returnValue="1";
     window.close();
}
</script>

</odin:base>
<odin:response onSuccess="doSuccess"/>
</body>
</html>

