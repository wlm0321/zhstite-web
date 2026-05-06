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
<title>工伤医疗费审核</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
              function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
			  function doRDbClick(grid,rowIndex,e)
              {
                  Ext.getCmp('window').show(Ext.getCmp('window'));
              }
</script>
<odin:window id="window" src="/pages/injurymgmt/benefitverify/BenefitVerifyInfo1.jsp" width="750" height="500"></odin:window>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="查询" width="98%">
	<table border="0" id="myform" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="psname" label="姓名" size="10" />   
		 <odin:textEdit property="iscode" label="身份证" size="15" />
		 <odin:textEdit property="aac001" label="社保编号" size="15" />
		 <odin:select property="ALC027" data="['01', '一级待遇'],['02', '二级待遇'],['03', '三级待遇']" label="工伤待遇类别" size="15" /> 
  		 <td width="60" align="center"><odin:button text="&nbsp查询&nbsp" handler ="doSave" /></td>
	   </tr>
	</table>
</odin:groupBox>
</td>
</tr></table>
<div style="padding:10px">
<odin:gridWithPagingTool sm="checkbox" autoFill="false" rowDbClick="doRDbClick" forceNoScroll="false" url="/pages/injurymgmt/benefitverify/PageInjury.jsp" property="grid5" pageSize="15" title="待遇审核" width="738" height="350">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="EAC012" />
  <odin:gridDataCol name="AAC003" />
  <odin:gridDataCol name="ALC027" />
  <odin:gridDataCol name="AIC161" />
  <odin:gridDataCol name="LXZJE" type="float"/>
  <odin:gridDataCol name="RTYLJ" isLast="true" type="float"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridSmColumn />
  <odin:gridColumn id="yes" header="社保编号" width="80" dataIndex="EAC012" />
  <odin:gridColumn header="姓名" dataIndex="AAC003" width="80"/>
  <odin:gridColumn header="工伤类别" dataIndex="ALC027" width="80"/>
  <odin:gridColumn header="退休类别" dataIndex="AIC161" width="80"/>
  <odin:gridColumn header="离退休时账户总金额" dataIndex="LXZJE" width="120"/>
  <odin:gridColumn header="核定养老金" dataIndex="RTYLJ" isLast="true" width="80"/>
</odin:gridColumnModel>		
</odin:gridWithPagingTool>
</div>
<table border="0" id="myform1" align="center" width="750"  cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="460"></td>
    <td></td>
    <td width="60"><odin:button text="保 存" handler ="doSave" /></td>
    <td width="60"><odin:button text="关 闭" handler ="doSave" /></td>
   </tr>
</table>  
</odin:base>
</body>
</html>

