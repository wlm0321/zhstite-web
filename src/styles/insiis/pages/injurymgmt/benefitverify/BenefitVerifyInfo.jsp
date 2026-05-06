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
<title>工伤待遇审核详细信息</title>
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
<odin:groupBox title="工伤待遇审核详细信息">
 <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:select property="ALC027" data="['01', '一级待遇'],['02', '二级待遇'],['03', '三级待遇']" label="工伤待遇类别" width="139" />  
     <odin:select property="AAE145" editor="true" data="['1', '社保直接发放'],['2', '单位代发'],['3', '社会化发放（银行）'],['4', '邮政'],['5', '代理']" label="支付方式" width="139" required="false" disabled="true"></odin:select>
	 <odin:select property="AAE146" editor="true" data="['1', '社区管理'],['2', '社保机构管理'],['3', '依托企业管理'],['9', '其他方式管理']" label="社会化管理方式" width="139" required="false" disabled="true"></odin:select> 
   </tr>
   <tr> 
   <odin:select property="ALA040" editor="true" data="['1', '杭州'],['2', '宁波'],['3', '绍兴'],['4', '义乌']" label="本人长期生活地" width="139" required="false" disabled="true"></odin:select>
   <odin:dateEdit property="EGC026" label="参加工伤日期" width="122" required="false" disabled="true"/>
   <odin:dateEdit property="EAC026" label="开始年月" width="122" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:select property="AAE008" editor="true" data="['1', '中国建设银行'],['2', '中国工商银行'],['3', '中国邮政'],['4', '中国农业银行']" label="代发机构" width="139" required="false" disabled="true"></odin:select>
   <odin:textEdit property="EAC093" label="前12月平均基数" width="139" required="false" disabled="true"/>
   <odin:textEdit property="EGC093" label="本次支付合计" width="139" required="false" disabled="true"/>
   </tr>
   <tr> 
   <odin:textEdit property="EAH093" label="账号" width="139" required="false" disabled="true"/>
   <odin:textEdit property="AAE007" label="邮政编码" width="139" required="false" disabled="true"/>
   </tr>
   <tr>              
   <odin:textEdit property="HAC093" label="联系人姓名" width="139" required="false" disabled="true"/>
   <odin:textEdit property="AAE005" label="联系人电话" width="139" required="false" disabled="true"/>
   </tr>
   <tr>               
   <odin:textEdit property="AAE006" label="备注" colspan="4" size="69" required="false" disabled="true"/>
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

