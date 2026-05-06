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
<title>失业待遇转出</title>
<odin:head/>
</head>
<body>
<odin:base>
<tags:BasicEmpInfo/>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="失业待遇信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="month" label="累计缴费月数" disabled="true" size="10" />
			     <odin:textEdit property="c3ashs_" label="本次发放月数" disabled="true" size="10"/>
			     <odin:textEdit property="cashs_" label="已领月数" disabled="true" size="10"/>
			   </tr>			   
			</table>
		</odin:groupBox>
        <table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
		<odin:groupBox title="待遇转出信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="mon1ths" label="待遇转出月数" disabled="true" />
			     <odin:textEdit property="ca1shs" label="待遇转出金额" disabled="true" />
			     <td width="254"></td>
			   </tr>			   
			</table>
		</odin:groupBox>
     </td>
  </tr>
</table>
<odin:grid property="grid1" applyTo="div_grid" title="缴费明细" width="780" height="160">
<odin:gridDataModel>
  <odin:gridDataCol name="company" />
  <odin:gridDataCol name="price" />   
  <odin:gridDataCol name="change"/>
  <odin:gridDataCol name="lastChange" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  id="yes" header="单位" dataIndex="company" width="100"/>
  <odin:gridColumn  header="缴费开始时间" dataIndex="price" width="100"/>
  <odin:gridColumn  header="缴费结束时间"  dataIndex="change" width="100"/>
  <odin:gridColumn  header="月数" dataIndex="lastChange" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['浙大网新','2007-1-1','2008-1-1',10]

</odin:griddata>		
</odin:grid>

<table border="0" id="myform"  width="100%" height="10" cellpadding="0" cellspacing="0">
   <br><br><br>
   <tr>
    <td width="510"></td>
    <td></td>
    <td width="60"><odin:button text="&nbsp计算&nbsp" handler ="doSave" /></td>
    <td width="60"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>
  

</odin:base>
</body>
</html>

