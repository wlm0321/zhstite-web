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
<title>供属待遇核定审核</title> 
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
<odin:window id="window" src="/pages/oldagemgmt/dependantbenefitconfirm/DependantBenefitConfirm.jsp" width="750" height="500"></odin:window>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="查询" width="90%">
	<table border="0" id="myform" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="psname" label="姓名" width="120" />   
		 <odin:textEdit property="iscode" label="身份证" width="120" />
		 <odin:textEdit property="aac001" label="社保编号" width="120" /> 
		 <odin:select property="AIC332" editor="true" data="['01', '正常退休(农民)'],['02', '精简'],['03', '孤寡老人']" label="供养类型" width="120"></odin:select>
	   </tr>
	   <tr>
	   <td colspan="4">
	   <table>
	   <tr>
	     <odin:dateEdit property="AIC162" label="享受起止时间" width="120" />
	     <td nowrap>---</td>
	     <odin:dateEdit property="AIH162"  width="120" />
	     </tr>
	     </table>
	     </td>
		 <odin:select property="AIC312" editor="true" data="['01', '子女'],['02', '夫妻'],['03', '父母'],['04', '其他']" label="供养关系" width="120"></odin:select>
  		 <td width="40"></td><td width="60" align="center"><odin:button text="&nbsp查询&nbsp" handler ="doSave" /></td>
	   </tr>
	</table>
</odin:groupBox>
</tr></table>
<div style="padding-left:10px">
<odin:gridWithPagingTool sm="checkbox" autoFill="false" rowDbClick="doRDbClick" forceNoScroll="false" url="/pages/oldagemgmt/enterbenefitverify/PageOldAge.jsp" property="grid5" pageSize="15" title="待遇审核" width="738" height="400">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="EAC012" />
  <odin:gridDataCol name="AAC003" />
  <odin:gridDataCol name="GYBGDATE" />
  <odin:gridDataCol name="GYEDDATE" />
  <odin:gridDataCol name="RTYLJ" isLast="true" type="float"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridSmColumn />
  <odin:gridColumn id="yes" header="社保编号" width="80" dataIndex="EAC012" />
  <odin:gridColumn header="姓名" dataIndex="AAC003" width="80"/>
  <odin:gridColumn header="供养开始时间" dataIndex="GYBGDATE" width="80"/>
  <odin:gridColumn header="供养结束时间" dataIndex="GYEDDATE" width="120"/>
  <odin:gridColumn header="供养费" dataIndex="RTYLJ" isLast="true" width="80"/>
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

