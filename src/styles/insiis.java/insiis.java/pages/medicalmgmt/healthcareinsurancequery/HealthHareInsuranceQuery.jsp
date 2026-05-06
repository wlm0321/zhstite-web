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
<title>医保参保查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
 
<script type="text/javascript" src="HealthHareInsuranceQuery.js"></script>
</head>
<body>
<odin:base>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
 
  
 
<table width="98%">
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			  <odin:select property="eae0201" label="&nbsp;险种"     data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）'],['42', '基保'],['43', '基保（离休）']  " size="10" colspan="1"/>
			  <odin:select property="XIN021" label="待遇类型" codeType="akc021"></odin:select>
			  <odin:select property="aaa154" label="劳模类别" codeType="aaa154"></odin:select>	 
			  		   
			   </tr>
			   <tr>
			   <odin:dateEdit property="xsdysj" label="待遇享受时间" onkeydown="doTab(this)" onblur="doTime(this)"></odin:dateEdit>
			   <odin:hidden property="aaa123"></odin:hidden>
			   <td><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>	   	
			   </tr>
			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
		<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aaa154" codeType="AAA154"></odin:gridSelectColJs>     
     	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				       
		</odin:toolBar>
	<odin:editgrid property="grid1"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="参保信息"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
  <odin:gridJsonDataModel>
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aaa154" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 
   <odin:gridColumn  header="姓名" dataIndex="aac003"  edited="true" editor="text"  width="70"  />
    <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="true"    width="90" editor="text"  />
     <odin:gridColumn  header="性别" dataIndex="aac004"   codeType="aac004" editor="select"    width="40"  />
   <odin:gridColumn  header="身份证号" dataIndex="aae135" edited="true"  editor="text"   width="150"  />
     <odin:gridColumn  header="险种" dataIndex="aae140"   codeType="aae140" editor="select"  width="100"  />
   <odin:gridColumn  header="医保小险种" dataIndex="eae020"   codeType="eae020" editor="select"  width="70"  />
    <odin:gridColumn  header="待遇类别" dataIndex="akc021"    codeType="akc021" editor="select"  width="90"  />
    <odin:gridColumn  header="开始时间" dataIndex="aae030" edited="false"    width="80"   />
    <odin:gridColumn  header="终止时间" dataIndex="aae031" edited="false"    width="90"  editor="date" />
   <odin:gridColumn  header="劳模类型" dataIndex="aaa154"   codeType="aaa154" editor="select"   width="120"  isLast="true" />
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

