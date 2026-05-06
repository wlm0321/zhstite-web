<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土保终止支付</title>
<odin:head/>
</head>
<body>
<odin:base>
<tags:BasicLandLessInfo/>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="终止支付">
<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0" >
<odin:tabLayOut />
   <tr>
     <odin:dateEdit property="AAE031" label="终止时间" required="true" /> 
     <odin:textEdit property="PSBJLJ" label="个人账户本金累计" required="false" disabled="true"/>
   </tr>
   <tr> 
	  <odin:select property="ZZTYPE" editor="true" data="['0', '异地转出'],['1', '在职死亡'],['2', '退休死亡']" label="终止类型" required="true" />
      <odin:textEdit property="PSLXLJ" label="个人账户利息累计" required="false" disabled="true" />
   </tr>

   <tr>
   	 <odin:select property="AAE145" editor="true" data="['0', '社保直接发放'],['1', '单位代发'],['2', '社会化发放（银行）'],['3', '邮政'],['4', '代理']" label="支付方式" required="true"  />
     <odin:textEdit property="PSACJE" label="个人账户储存额" required="false" disabled="true"/>   
   </tr>
   <tr>
     <odin:select property="AIC144" editor="true" data="['1', '本人'],['2', '夫妻'],['3', '家属'],['9', '其他']" label="领取人与参保人关系" required="false" /> 
     <odin:textEdit property="YKJE" label="应扣金额" required="false" disabled="true" />  
	
   </tr>
   <tr>
     <odin:textEdit property="AIC143" label="领取人姓名" required="false" />  
     <odin:textEdit property="PSZFJE" label="个人账户支付额" required="false" disabled="true"/>
     
   </tr>
   <tr>
   <odin:textEdit property="EKC177" label="身份证号码" required="false"  />
   </tr>
   <tr>
   <odin:textEdit property="AAE013" label="备注" colspan="6" size="98" required="false"  />
   </tr>
   <tr>
   <td colspan="6"><span style='font-size:12px'>备注：个人帐户储存额 = 个人帐户本金累计 + 个人帐户利息累计</span></td>
   </tr>
</table>
</odin:groupBox>
</td>
</tr>
</table>
<table border="0" id="myform" align="center" width="750" height="10" cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="430"></td>
    <td></td>
    <td width="70"><odin:button text="&nbsp保    存&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp关    闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

