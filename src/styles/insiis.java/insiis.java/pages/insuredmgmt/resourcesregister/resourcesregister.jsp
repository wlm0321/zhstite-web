 <%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人力资源信息登记</title>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="resourcesregister.js"></script>
<script type="text/javascript" src="checkUserAreaStub.js"></script>
<script type="text/javascript" src="linkageAreaStub.js"></script>

<tags:BasicExcelReadAndExp/>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>
	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" isLast="true" iconCls="iconToolBarBtnClearall" />
	</odin:toolBar>
 	<odin:groupBox title="查询信息">
	<table border="0" id="query" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" onchange="changeEab009" editor="false"/>
		 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" onchange="changeEab030"  editor="false"/>
		 <odin:select property="eab030" label="所属社区/村" codeType="EAB030" editor="false"/>        	
	   </tr>
	   <tr>
	     <odin:textEdit property="aac002" label="身份证"></odin:textEdit>
	     <odin:textEdit property="hh" label="户号"></odin:textEdit>
	     <odin:select property="ryzt" label="人员状态" data="['-1','未登记'],['0','登记未审核'],['1','审核通过'],['2','审核不通过']"/>
	    
	   </tr>
	   <tr>
	   		<td></td>
	   		<td></td>
	   		<td></td>
	   		<td></td>
	   		<td></td>
	   		<td><odin:button text="查询"  handler="search"/></td> 
	   </tr>	  		   
	</table>
	</odin:groupBox> 
 
 <odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" title="查询结果"   width="800" height="330" pageSize="15"
  autoFill="false"  rowDbClick="doDbClick"url="/common/pageQueryAction.do?method=query">

<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="aab301"/>
	  <odin:gridDataCol name="eab009"/> 
	  <odin:gridDataCol name="eab030"/>
	  <odin:gridDataCol name="aac002"/> 
	  <odin:gridDataCol name="hh"/> 
	  <odin:gridDataCol name="aac003"/> 
	  <odin:gridDataCol name="ryzt" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="县（市、区）" width="80"  dataIndex="aab301" codeType="AAB301" edited="false" editor="select"/>
	  <odin:gridColumn  header="乡镇（街道）"  width="80" dataIndex="eab009" edited="false"/>
	  <odin:gridColumn  header="社区（村）" width="130" dataIndex="eab030" edited="false"/>
	  <odin:gridColumn  header="身份证" width="130" dataIndex="aac002"  edited="false"/>
	  <odin:gridColumn  header="户号" width="150" dataIndex="hh"   edited="false"/>
	  <odin:gridColumn  header="姓名" width="100" dataIndex="aac003" edited="false" />
	  <odin:gridColumn  header="人员状态" width="100" dataIndex="ryzt" edited="false" isLast="true"/>
	  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<script>
Ext.onReady(function()
			{
				checkUserArea('AAB301',checkAab301Succ,null);
				checkUserArea('EAB009',checkEab009Succ,null);
				checkUserArea('EAB030',checkEab030Succ,null);
			}
			)
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

