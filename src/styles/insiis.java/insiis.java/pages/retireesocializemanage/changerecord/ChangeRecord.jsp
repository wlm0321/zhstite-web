<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>变动记录</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="ChangeRecord.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<form name="clearForm">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			    <odin:hidden property="aac001"/>
				<odin:hidden property="aac003"/>
				<odin:hidden property="aac004"/>
				<odin:hidden property="aae135"/>
				<odin:hidden property="aac006"/>
			   	<tr>    
			   		<odin:textEdit property="aae002"  label="业务期"  size="20"  /> 
			   		<odin:select property="aae011"  label="经办人" codeType="AAE011" size="20"  />
					<td>
			      	  <odin:button handler="query" text="查询"></odin:button>	
			        </td>
			   	</tr> 
			</table>
		</div>
        
		
		<div id="faimlyinfo">
   	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac006" codeType="AAC006"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae005" codeType="AAE005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa011" codeType="IFA011"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa012" codeType="IFA012"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa003" codeType="IFA003"></odin:gridSelectColJs>
		
		<odin:editgrid property="grid1" title="社保信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="300" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		   <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="aae002"/>
		  <odin:gridDataCol name="aae121" />
		  <odin:gridDataCol name="aae123"/>
		  <odin:gridDataCol name="aae124" />
		  <odin:gridDataCol name="ifa014"/>
		  <odin:gridDataCol name="aae011"/>
		  <odin:gridDataCol name="aae036" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn  header="人员编码"  dataIndex="aac001" hidden="true"/> 
		  <odin:gridColumn  header="业务期"  dataIndex="aae002" edited="false" width="80"/>  
		  <odin:gridColumn  header="字段中文名"  dataIndex="aae121" edited="false" width="120"/>
		  <odin:gridColumn  header="老数据"  dataIndex="aae123"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="新数据"  dataIndex="aae124"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="修改原因"  dataIndex="ifa014"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="经办人"  dataIndex="aae011"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="经办时间"  dataIndex="aae036"  editor="text" edited="false" width="120" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		
		
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	
		</div>
		
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="查询条件" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="faimlyinfo" property="mygroupBox3" title="查询结果" collapsible="true"></odin:groupBoxNew>
 

</form>
</odin:base>
<script>
	Ext.onReady(function(){
	});
</script>
</body>
</html>
<tags:SysCalControl/>

