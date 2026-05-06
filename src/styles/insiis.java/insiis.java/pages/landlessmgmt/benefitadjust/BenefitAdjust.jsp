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
<title>待遇调整</title>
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
<odin:groupBox title="调资信息">
<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
   <tr>
      <odin:select property="AAE145" editor="false" data="['0', '社保直接发放'],['1', '单位代发'],['2', '社会化发放（银行）'],['3', '邮政'],['4', '代理']" label="支付方式" required="true" width="144"></odin:select>
      <odin:dateEdit property="BEYM" label="起止年月" size="32"/>
      <odin:dateEdit property="TO" label="———"/> 
   </tr>
   <tr>
	 
	  <td align="center" colspan="2"><table width="10%"><tr><td><odin:checkbox property="DBPS" label="是否调整工资档案" /></td></tr></table></td>
   </tr>
   <tr>
    <odin:textEdit property="worker2" label="备注" colspan="6" size="125"/> 
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
   <tr>
	  <td><div id="gridDiv_grid2"></div></td>
   </tr>
</table>
<odin:grid property="grid4" applyTo="gridDiv_grid2" title="详细信息" width="750" height="200">
<odin:gridDataModel>
  <odin:gridDataCol name="AAD124" />
  <odin:gridDataCol name="EAE068" />
  <odin:gridDataCol name="EAC090" />
  <odin:gridDataCol name="ADJE" type="float"/>
  <odin:gridDataCol name="AAE030" />
  <odin:gridDataCol name="AAE042" />
  <odin:gridDataCol name="EAC092" type="float"/>
  <odin:gridDataCol name="EAC093" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="yes1" header="项目编码" width="160" dataIndex="AAD124" />
  <odin:gridColumn  header="项目名称" dataIndex="EAE068"width="100" />
  <odin:gridColumn  header="原金额" dataIndex="EAC090"width="100" /> 
  <odin:gridColumn  header="调整后金额" dataIndex="ADJE"width="100" /> 
  <odin:gridColumn  header="开始年月" dataIndex="AAE030"width="100" />  
  <odin:gridColumn  header="终止年月" dataIndex="AAE042"width="100" />
  <odin:gridColumn  header="补发月数" dataIndex="EAC092"width="100" />
  <odin:gridColumn  header="补发金额" dataIndex="EAC093" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['011','退休金',10000,11000,'2007-11-1','2007-12-1',4,4000]
</odin:griddata>		
</odin:grid>
<table border="0" id="myform" align="center" width="750" height="10" cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="430"></td>
    <td></td>
    <td width="70"><odin:button text="&nbsp计    算&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp保    存&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp关    闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>  
</odin:base>
</body>
</html>

