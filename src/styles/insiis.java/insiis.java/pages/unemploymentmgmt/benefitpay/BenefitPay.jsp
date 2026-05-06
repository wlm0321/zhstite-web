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
<title>失业待遇支付确认</title>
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
<odin:groupBox title="查询" width="90%">
	<table border="0" id="myform" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:dateEdit property="AIC162" label="业务日期"  required="true"/>
		 <odin:select property="AHC092"  data="['1', '正常失业待遇'],['2', '转入失业待遇']" label="登记类型"  ></odin:select> 
  		 <td width="60" align="center"><odin:button text="&nbsp查询&nbsp" handler ="doSave" /></td>
	   </tr>
	</table>
</odin:groupBox>
     </td>
  </tr>
</table>

<odin:gridWithCheckBox property="grid1" title="失业支付的信息" width="765" height="250">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third" />
  <odin:gridDataCol name="fourth" />
  <odin:gridDataCol name="fifth" />
  <odin:gridDataCol name="sixth" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridSmColumn />
  <odin:gridColumn  id="yes" header="支付年月"  dataIndex="first" />
  <odin:gridColumn  header="姓名" dataIndex="second" />
  <odin:gridColumn  header="失业金"  dataIndex="third" />
  <odin:gridColumn  header="医疗补助金" dataIndex="fourth" />
  <odin:gridColumn  header="支付总额" dataIndex="fifth" />
  <odin:gridColumn  header="支付标志" dataIndex="sixth" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['200708','仙道','400.00','80.00','480.00','未支付']
</odin:griddata>		
</odin:gridWithCheckBox>

<table border="0" id="myform" align="center" width="765"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="580"></td>
    <td width="70" align="center"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="70" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 

</odin:base>
</body>
</html>

