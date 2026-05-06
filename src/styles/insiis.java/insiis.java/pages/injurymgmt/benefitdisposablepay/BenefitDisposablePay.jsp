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
<title>工伤一次性支付</title>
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
		   <odin:select property="ALC0279" editor="false" data="['01', '职业病'],['02', '物体打击'],['03', '物体撞伤']" label="工伤类别"required="false" disabled="true" width="144"></odin:select>
		   <odin:dateEdit property="ALC020" label="工伤发生时间" required="false" disabled="true" width="144"/> 
		   <odin:textEdit property="ALC023" label="工伤发生地点" required="false" disabled="true" width="144"/>
		   </tr>
		   <tr> 
		   <odin:textEdit property="ALC022" label="伤害部位" required="false" disabled="true" width="144"/>
		   <odin:select property="ALC021" editor="false" data="['1', '轻伤'],['2', '重伤'],['3', '死亡']" label="伤害程度" required="false" disabled="true" width="144"></odin:select>
		   <odin:textEdit property="ACSTYLE" label="致残证号" required="false" disabled="true" width="144"/>
		   </tr>
		   <tr> 
		   <odin:dateEdit property="ALC031" label="认定时间"  required="false" disabled="true"  width="144"/> 
		   <odin:textEdit property="ALC030" label="认定单位" required="false" disabled="true" width="144"/> 
		   <odin:dateEdit property="ALh031" label="伤残鉴定日期"  required="false" disabled="true"  width="144"/>
		   </tr>
		   <tr> 
		   <odin:textEdit property="ALC0212" label="鉴定单位" required="false" disabled="true" width="144"/>
		   <odin:textEdit property="ACSTYLE1" label="鉴定编号" required="false" disabled="true" width="144"/>
		   <odin:select property="ALC0211" editor="false" data="['1', '一级'],['2', '二级'],['3', '三级']" label="伤残等级" required="false" disabled="true" width="144"></odin:select>
		   </tr>	
		   <tr> 
           <odin:select property="AhC0211" editor="false" data="['1', '一级护理'],['2', '二级护理'],['3', '三级护理']" label="护理等级" required="false" disabled="true" width="144"></odin:select>
		   <odin:dateEdit property="AL1C031" label="护理日期"  required="false" disabled="true"  width="144"/> 
		   <odin:dateEdit property="A1LC031" label="工伤死亡时间"  required="false" disabled="true"  width="144"/> 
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
		   <odin:select property="ALC0271" editor="false" data="['01', '夫妻'],['02', '同事'],['03', '朋友']"  label="与参保人关系"required="true"  width="144"></odin:select>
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

