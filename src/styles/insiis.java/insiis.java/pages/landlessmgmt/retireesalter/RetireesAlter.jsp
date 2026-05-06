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
<title>退休人员基本信息变更</title>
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
<table width="98%" align="center" >
<tr><td>
<odin:groupBox title="基本信息">
<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0" >
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="EAC012" label="社保编号" required="true" /> 
     <td align="center" colspan="4"><table width="70%"><tr><td>
     <odin:textEdit property="AAB001" label="单位编号"  size="21" required="true" />
	 <odin:textEdit property="AAB004" label=""  size="48" required="false" disabled="true"/>
     </td></tr></table></td>
   </tr>
   <tr> 
     <odin:textEdit property="EAC109" label="身份证号码"   required="false" />
     <odin:dateEdit property="AAC006" label="出生日期"   required="true" />
     <odin:dateEdit property="AAC030" label="首次参保日期" required="true" />
   </tr>

   <tr>
     <odin:textEdit property="AAC003" label="姓名" required="true" />   
	 <odin:select property="AAC004" editor="false" data="['1', '男'],['2', '女'],['9', '未说明']" label="性别" required="true" ></odin:select> 
	 <odin:select property="EABSQC" editor="false" data="['1', '轻伤'],['2', '重伤'],['3', '死亡']" label="社区或村" required="true"  ></odin:select>   
   </tr>
   <tr> 
	 <odin:select property="EABJD" editor="false" data="['1', '华星路'],['2', '绍兴路'],['3', '文一路']" label="乡镇街道" required="true"  ></odin:select>
	 <td colspan="4">&nbsp</td>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr></table>

<table width="98%" align="center">
<tr><td>
<odin:groupBox title="退休人员登记信息">
<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:dateEdit property="AIC162" label="退休时间" required="true" /> 
     <odin:dateEdit property="BGDATE" label="待遇开始享受年月" required="true" />  
     <odin:select property="AIC161" editor="true" data="['10', '离休'],['11', '红军离休'],['12', '抗战离休'],['13', '建国前老工人退休']" label="退休类别" required="true" /> 
   </tr>
   <tr>
   <odin:select property="AAE147" editor="true" data="['1', '本统筹地区'],['2', '省内跨统筹地区'],['3', '军官正'],['4', '跨省(外省)']" label="长期生活地" required="true" />
   <odin:dateEdit property="EAC088" label="参加革命工作日期" required="false" />
   <odin:select property="AAE146" editor="true" data="['1', '社区管理'],['2', '社保机构管理'],['3', '依托企业管理'],['9', '其他方式管理']" label="社会化管理方式" required="true"  />
   </tr>
   <tr> 
   <odin:select property="AAE145" editor="false" data="['1', '社保直接发放'],['2', '单位代发'],['3', '社会化发放（银行）'],['4', '邮政'],['5', '代理']" label="支付方式" required="true"  />
   <odin:select property="AAE0082" editor="false" data="['1', '中国银行'],['1', '工商银行']" label="代发机构" required="true" ></odin:select>
   <odin:textEdit property="EAB021" label="银行账号" required="false" />
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<table width="98%" align="center">
<tr><td>
<odin:groupBox title="联系人信息">
<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr> 
    <odin:textEdit property="AAE004" label="联系人姓名" required="false"  />
    <odin:textEdit property="AAE007" label="邮政编码" required="false"  />
    <odin:textEdit property="AAE005" label="联系人电话" required="false"  />      
   </tr>
   <tr>
    <odin:textEdit property="AAE006" label="联系人地址" required="false"  colspan="6" size="128"/>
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

