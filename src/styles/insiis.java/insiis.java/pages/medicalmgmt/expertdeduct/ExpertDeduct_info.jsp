<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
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

<odin:groupBox >
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut/>
   <tr>   
	 <odin:textEdit property="AKA060" label="明细序号" />
	 <odin:textEdit property="AKA066" label="项目类别" />
	 <odin:textEdit property="AKA061" label="项目编号" />	 
   </tr>
   <tr>   
	 <odin:textEdit property="AKA0601" label="项目名称" />
	 <odin:textEdit property="AKA0661" label="单价" />
	 <odin:textEdit property="AKA0611" label="数量" />	 
   </tr>
   <tr>   
	 <odin:textEdit property="AKA0602" label="总费用" />
	 <odin:textEdit property="AKA0662" label="自付比例" />
	 <odin:textEdit property="AKA0612" label="医保费用" />	 
   </tr>
   <tr>   
	 <odin:textEdit property="AKA0603" label="扣除金额" />
	 <odin:textEdit property="AKA0663" label="扣除说明" colspan="4" size="70"/>
   </tr>
   
</table>
</odin:groupBox> 


<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"><odin:button text="操作日志" handler ="doSave"/></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="保存" handler ="doSave" /></td>
    <td width="40"><odin:button text="打印" handler ="doSave" /></td>
    <td width="40"><odin:button text="关闭" handler ="doSave" /></td>
   </tr>
</table> 

</odin:base>
</body>
</html>

