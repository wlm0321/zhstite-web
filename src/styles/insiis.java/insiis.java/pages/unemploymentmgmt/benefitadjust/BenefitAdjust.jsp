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
<title>失业待遇调整</title>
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

<table width="98%" align="center">
  <tr>
     <td>
        <table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="xiangmu" data="['1','失业金调整项目']" label="调整项目"  required="true"/>  
				 <odin:textEdit property="month" label="调整金额" required="true"/>
			   </tr>			   
			   <tr>
				 <odin:dateEdit property="sdate" label="调整开始时间"  required="true" />
				 <odin:dateEdit property="edate" label="调整结束时间"  required="true" />
			   </tr>			   
			</table>
		</odin:groupBox>
     </td>
  </tr>
</table>


<table border="0" id="myform"  width="100%" height="10" cellpadding="0" cellspacing="0">
   <br><br><br>
   <tr>
    <td width="510"></td>
    <td></td>
    <td width="60"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>
  
<odin:grid property="grid1" applyTo="div_grid" title="项目明细" width="780" height="160">
<odin:gridDataModel>
  <odin:gridDataCol name="company" />
  <odin:gridDataCol name="lastChange" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  id="yes" header="项目" dataIndex="company" width="100"/>
  <odin:gridColumn  header="金额" dataIndex="lastChange" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['失业金',500],
        ['医疗补助金',800]

</odin:griddata>		
</odin:grid>
</odin:base>
</body>
</html>

