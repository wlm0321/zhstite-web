<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
<table width=98% align=center>
<tr>
<td>
<odin:groupBox title="各地名胜">
<table width="100%" align="center">
<odin:tabLayOut />
<tr>
<odin:textEdit property="" label="上海"/>
<odin:textEdit property="" label="杭州"/>
<odin:textEdit property="" label="北京"/>
</tr>
<tr>
<odin:select property="zjlx2" editor="false" data="['1', '学生'],['2', '师傅']" label="人员"></odin:select>
<odin:dateEdit property="" label="出生日期"/>
<odin:select property="zjlx" editor="false" data="['1', '男'],['2', '女'],['3', '军官正'],['4', '其他证件']" label="性别"></odin:select>
 
</tr>

</table>
</odin:groupBox>
</td>
</tr>
</table>
<odin:gridWithCheckBox property="grid1" title="险种信息" width="750" height="160">
<odin:gridDataModel>
  <odin:gridDataCol name="good" type="float"/>
  <odin:gridDataCol name="bad" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
<odin:gridSmColumn/>
  <odin:gridColumn dataIndex="本次参保时间"/>
  <odin:gridColumn header="本次退保时间" dataIndex="bad" isLast="true"/>
</odin:gridColumnModel>

<odin:griddata>
['',''],
['',''],
['',''],
['',''],
['','']
</odin:griddata>

</odin:gridWithCheckBox>
<table border="0" id="myform" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="500"><odin:button text="打印单据" handler ="doSave"/></td>
    <td></td>
    <td width="40"><odin:button text="操作日志" handler ="doSave" /></td>
    <td width="40"><odin:button text="清屏" handler ="doSave" /></td>
    <td width="40"><odin:button text="保存" handler ="doSave" /></td>
    <td width="40"><odin:button text="关闭" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

