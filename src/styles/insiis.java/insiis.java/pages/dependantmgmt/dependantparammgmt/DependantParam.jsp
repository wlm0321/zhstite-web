<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="retriveDependantParamStub.js"></script>
<script type="text/javascript" src="DependantParam.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK"> 
<title>供养参数维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<odin:form action="/com/insigma/siis/local/module/dependantmgmt/dependantparammgmt/SaveAction.do?method=save" method="post">
<odin:hidden property="delData"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="retriveInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br><br>
<table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:gridSelectColJs name="eac049" codeType="EAC049"></odin:gridSelectColJs>
<odin:editgrid sm="checkbox" property="gridItem" applyTo="div_grid" title="调资项目" width="765" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="eac049" />
  <odin:gridDataCol name="aae019"  isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="供养类型"  dataIndex="eac049" codeType="EAC049" editor="select" edited="false" width="150"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019"  editor="number" edited="true" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<br>
<table border="0" id="myform3" align="center" width="765"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="460"></td>
    <td width="70" align="center"><odin:button text="增加项目" handler ="addProject"/></td>
    <td width="70" align="center"><odin:button text="减少项目" handler ="reduceProject"/></td>
   </tr>
</table>  
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

