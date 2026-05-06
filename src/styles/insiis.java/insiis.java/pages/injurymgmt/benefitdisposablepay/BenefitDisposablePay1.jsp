<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤供养一次性支付</title>
<odin:head/>
</head>
<body>
<odin:base>
<tags:BasicOldAgeInfo/>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="工伤人员信息" >
		   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0" >
		   <tr> 
		   <odin:select property="ALK0279" editor="false" data="['01', '直接发放'],['02', '邮政代理'],['03', '社会发放']" label="社会化管理方式"required="true"  width="144"></odin:select>
		   <odin:select property="ALA0279" editor="false" data="['01', '杭州'],['02', '宁波'],['03', '义务']" label="长期生活地"required="true"  width="144"></odin:select>
		   <odin:select property="ALB0279" editor="false" data="['01', '社保发放'],['02', '代理发放'],['03', '邮政代理']" label="支付方式"required="true"  width="144"></odin:select>
		   </tr>
		   <tr> 
		   <odin:select property="ALC0279" editor="false" data="['01', '儿女'],['02', '夫妻'],['03', '父母']" label="供养关系"required="false" disabled="true" width="144"></odin:select>
		   <odin:select property="ALC021" editor="false" data="['1', '护理'],['2', '补贴'],['3', '社会发放']" label="供养类型" required="false" disabled="true" width="144"></odin:select>
		   <odin:textEdit property="ACSTYLE" label="供养费" required="false" disabled="true" width="144"/>
		   </tr>	
		   <tr> 
           <odin:select property="AhC0211" editor="false" data="['1', '鳏'],['2', '寡'],['3', '孤']" label="鳏寡孤身" required="false" disabled="true" width="144"></odin:select>
		   <odin:select property="AhCB211" editor="false" data="['1', '中国银行'],['2', '建设银行'],['3', '农业银行']" label="银行行号" required="false" disabled="true" width="144"></odin:select>
		   <odin:textEdit property="BACCOUNT" label="银行账号"  width="144"/>
		   </tr>	
		   <tr> 
		   <td colspan="4">
		   <table>
		   <tr>
		   <odin:dateEdit property="BEDATE" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp起止年月" required="true"  width="144"/>
		   <td nowrap>---</td>
		   <odin:dateEdit property="ABD" width="144" />
		   </tr>
		   </table>
		   </td>
		   </tr>	   	   
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="业务信息" >
		   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0" >
		   <tr> 
           <odin:textEdit property="ALC0213" label="一次性待遇总和" required="false" disabled="true" width="144"/>
           <odin:textEdit property="ALC0223" label="- 已领取工资总和" required="true"  width="144"/>
		   <odin:textEdit property="ALC0233" label="= 剩余可领取金额" required="false" disabled="true" width="144"/>
		   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="领取人信息" >
		   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0" >
		   <tr> 
		   <odin:select property="ALC0271" editor="false" data="['01', '夫妻'],['02', '同事'],['03', '朋友']" label="与参保人关系"required="true"  width="144"></odin:select>
		   <odin:textEdit property="ALC0201" label="领取人姓名" required="true"  width="144"/> 
		   <odin:textEdit property="ALj0233" label="有关证件号码" required="true"  width="144"/>
		   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
<table border="0" id="myform" align="center" width="750" height="10" cellpadding="0" cellspacing="0">
   <tr>
    <td width="430"></td>
    <td></td>
    <td width="70"><odin:button text="&nbsp计  算&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp保  存&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp关  闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>  
</odin:base>
</body>
</html>

