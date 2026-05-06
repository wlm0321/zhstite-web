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
<title>失业待遇转出审核</title> 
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
<odin:window id="window" src="/pages/unemploymentmgmt/benefitdevolve/BenefitDevolve.jsp" width="750" height="500"></odin:window>

<odin:groupBox title="查询" width="90%">
	<table border="0" id="myform" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="psname" label="姓名" size="10" />   
		 <odin:textEdit property="iscode" label="身份证" size="15" />
		 <odin:textEdit property="aac001" label="社保编号" size="15" />
		 <odin:dateEdit property="AIC162" label="失业年月" size="15" /> 
  		 <td width="60" align="center"><odin:button text="&nbsp查询&nbsp" handler ="doSave" /></td>
	   </tr>
	</table>
</odin:groupBox>

<div style="padding-left:10px">
<odin:gridWithPagingTool sm="checkbox" autoFill="false" rowDbClick="doRDbClick" forceNoScroll="false" url="/pages/oldagemgmt/enterbenefitverify/PageOldAge.jsp" property="grid5" pageSize="15" title="待遇审核" width="738" height="400">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="EAC012" />
  <odin:gridDataCol name="AAC003" />
  <odin:gridDataCol name="LXZJE" type="float"/>
  <odin:gridDataCol name="RTYLJ" isLast="true" type="float"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridSmColumn />
  <odin:gridColumn id="yes" header="社保编号" width="80" dataIndex="EAC012" />
  <odin:gridColumn header="姓名" dataIndex="AAC003" width="80"/>
  <odin:gridColumn header="转出月数" dataIndex="LXZJE" width="120"/>
  <odin:gridColumn header="转出金额" dataIndex="RTYLJ" isLast="true" width="80"/>
</odin:gridColumnModel>		
</odin:gridWithPagingTool>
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

