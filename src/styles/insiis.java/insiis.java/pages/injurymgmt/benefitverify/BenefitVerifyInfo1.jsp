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
<title>工伤医疗费审核详细信息</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="工伤医疗费审核详细信息">
 <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:select property="ALC027" data="['01', '一级待遇'],['02', '二级待遇'],['03', '三级待遇']" label="工伤待遇类别" size="15" />  
     <odin:select property="AAE145" editor="true" data="['1', '社保直接发放'],['2', '单位代发'],['3', '社会化发放（银行）'],['4', '邮政'],['5', '代理']" label="支付方式" width="122" required="false" disabled="true"></odin:select>
	 <odin:dateEdit property="EAC026" label="入院日期" width="122" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:dateEdit property="EGC0236" label="出院日期" width="122" required="false" disabled="true"/>
   <odin:textEdit property="EGC0923" label="医院名称" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EGC0193" label="可报销费用" width="139" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:textEdit property="EGC0939" label="医疗费用总额" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EAC0938" label="冲抵费用" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EGC0937" label="剔除费用" width="139" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:textEdit property="PSJE6" label="门诊费用合计" width="139"/>
   <odin:textEdit property="EGC0935" label="药品费用合计" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EGC0934" label="康复费用合计" width="139" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:textEdit property="EGC0933" label="住院费用合计" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EKC0292" label="治疗费用合计" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EGC0931" label="合计" width="139" required="false" disabled="true"/>
   </tr>
</table>
</odin:groupBox>
</td>
</tr>
</table>
<table border="0" id="myform1" align="center" width="750"  cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="260"></td>
    <td></td>
    <td width="60"><odin:button text="关 闭" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

