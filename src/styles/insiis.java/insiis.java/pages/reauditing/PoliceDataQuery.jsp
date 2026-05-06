<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>公安数据查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PoliceDataQuery.js"></script>
</head>
<body>
<odin:base>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
 
  
 
<table width="98%">
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <td><odin:textEdit property="xm" label="姓名" > </odin:textEdit> </td>
			     <td><odin:textEdit property="sfzh" label="身份证号"></odin:textEdit></td>
			    <td><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>	
			    <td><odin:button text="清空(<U>Q</U>)" handler ="doReset" /></td> 
			   </tr>
			     
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
 
  <odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
		</odin:toolBar>
<odin:editgrid property="grid1"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="参保信息"   width="740" height="670"    autoFill="false"  pageSize="500" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
  <odin:gridDataCol name="sfzh" />
  <odin:gridDataCol name="xm" />
  <odin:gridDataCol name="xb" />
  <odin:gridDataCol name="mz" />
  <odin:gridDataCol name="cbrq" />
  <odin:gridDataCol name="hjssq" />
  <odin:gridDataCol name="hjssjd" />
  <odin:gridDataCol name="nbbh" />
  <odin:gridDataCol name="ryzt" isLast="true"  />
</odin:gridJsonDataModel>
<odin:gridColumnModel>

   <odin:gridColumn  header="身份证号" dataIndex="sfzh"  edited="flase" editor="text"  width="70"  />
    <odin:gridColumn  header="姓名" dataIndex="xm" edited="flase"    width="60" editor="text"  />
      <odin:gridColumn  header="性别" dataIndex="xb"   editor="text"   width="50"  />
   <odin:gridColumn  header="名族" dataIndex="mz" edited="flase"  editor="text"   width="90"  />
   <odin:gridColumn  header="出生日期" dataIndex="cbrq"    editor="text"  width="100"  />
   <odin:gridColumn  header="户籍所属区" dataIndex="hjssq"  editor="text"  width="80"  />
  <odin:gridColumn  header="户籍所属街道" dataIndex="hjssjd" editor="text"   width="150"  />
   <odin:gridColumn  header="农保街道编号" dataIndex="nbbh"    editor="text"    width="70"  />
    <odin:gridColumn  header="人员状态" dataIndex="ryzt"    editor="text"   width="70"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>			
</odin:editgrid>
<script>
</script>
</odin:base>
</body>
</html>

