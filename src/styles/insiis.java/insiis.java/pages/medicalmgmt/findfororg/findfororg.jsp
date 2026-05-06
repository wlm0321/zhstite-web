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
 
<script type="text/javascript" src="findfororg.js"></script>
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
			  
			     <odin:textEdit property="aac003" label="姓名" > </odin:textEdit> 
			 <odin:textEdit property="eac001" label="社保编码"></odin:textEdit>
			     <odin:textEdit property="aae135" label="身份证号" ></odin:textEdit> 
			 
			   </tr>
			        <tags:BasicCorpInfoSimple selectSuccess="getOrgInf" dispWidth="235" />
				
			    <odin:select property="cbzt" label="参保状态"  data="['0', '正常'],['1', '中断'],['2', '终止'] "></odin:select>
			   
			      
			    <td><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>	   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
 <odin:gridSelectColJs name="eac070" codeType="eac070"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="eab014" codeType="eab014"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
  <odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
   <odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs> 
     <odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs> 
     		<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	
		        
		</odin:toolBar>
<odin:editgrid property="grid1"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="参保信息"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eac070" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="aac008" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="eab014" />
  
  <odin:gridDataCol name="aab004" />
  <odin:gridDataCol name="cbzt" />
  <odin:gridDataCol name="aab019" />

  <odin:gridDataCol name="aab301" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 
   <odin:gridColumn  header="姓名" dataIndex="aac003"  edited="true" editor="text"  width="70"  />
    <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="true"    width="90" editor="text"  />
      <odin:gridColumn  header="性别" dataIndex="aac004"   codeType="aac004" editor="select"    width="70"  />
   <odin:gridColumn  header="身份证号" dataIndex="aae135" edited="true"  editor="text"   width="150"  />
 
   <odin:gridColumn  header="险种" dataIndex="eae020"   codeType="eae020" editor="select"  width="70"  />
 
   <odin:gridColumn  header="工作单位" dataIndex="aab004"   width="170"  />
  <odin:gridColumn  header="单位编码" dataIndex="aab001"   width="70"  />
 
   <odin:gridColumn  header="待遇享受状态" dataIndex="aac008"   codeType="aac008" hidden="true"  editor="select"   width="70"  />
   
    <odin:gridColumn  header="参保状态" dataIndex="eac070"    codeType="eac070" editor="select"  width="70"  />
 
    <odin:gridColumn  header="参保状态" dataIndex="cbzt"   width="70"  />
   <odin:gridColumn  header="单位类型" dataIndex="aab019"    codeType="aab019" editor="select"  width="70"  />
    <odin:gridColumn  header="单位属性" dataIndex="eab014"    codeType="eab014" editor="select"  width="70"  />
   <odin:gridColumn  header="所属行政区" dataIndex="aab301"   codeType="aab301" editor="select"   width="70"  />
         
    
  <odin:gridColumn  header="备注" dataIndex="aae013" editor="text" width="100" hidden="true" isLast="true"/>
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

