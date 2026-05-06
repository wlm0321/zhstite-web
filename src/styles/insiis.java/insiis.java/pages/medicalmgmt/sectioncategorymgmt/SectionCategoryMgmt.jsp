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
		<odin:gridSelectColJs name="EKB009" selectData="['1', '使用'],['2', '停用']"></odin:gridSelectColJs>
		<odin:editgrid property="gri6d8" autoFill="false" width="783" height="200" title="科室分类信息">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="EKB030" />
		  <odin:gridDataCol name="EKB024" />
		  <odin:gridDataCol name="EKB009" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="科室分类编号" dataIndex="EKB030" width="100"/>
		  <odin:gridEditColumn  header="科室分类名称" dataIndex="EKB024" editor="text" width="200"/>
		  <odin:gridEditColumn  header="有效标志" dataIndex="EKB009" width="80" selectData="['1', '使用'],['2', '停用']" editor="select" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['1','','','','',,,,,,,,]
		</odin:griddata>		
		</odin:editgrid>
		
		
		<odin:groupBox title="科室明细信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <odin:textEdit property="EKB030" label="科室分类编号" readonly="true"/>
			     <odin:textEdit property="EKB024" label="科室分类名称" ></odin:textEdit>
				 <odin:select property="EKB009" label="有效标志" />
			   </tr>		   
			</table>
		</odin:groupBox>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="新增" handler ="doSave" /></td>
    <td width="40"><odin:button text="保存" handler ="doSave" /></td>
   </tr>
</table> 

</odin:base>
</body>
</html>

