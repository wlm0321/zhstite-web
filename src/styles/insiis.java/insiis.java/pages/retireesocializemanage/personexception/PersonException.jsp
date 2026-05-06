<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>每年生存状态认证异常人员</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="PersonException.js"></script>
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
	<odin:buttonForToolBar  text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/personexception/SaveAction.do?method=save" method="post">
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
					<td>
			      	  <odin:button handler="query" text="查询"></odin:button>	
			        </td>
			   	</tr> 
			</table>
		</div>
        
		
		<div id="faimlyinfo">
   	<odin:gridSelectColJs name="eab009" codeType="EAB009" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa020" codeType="IFA020"></odin:gridSelectColJs>
	
		<odin:editgrid property="grid1" title="社保信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="300" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="eab009"/>
		  <odin:gridDataCol name="aab001"/>
		  <odin:gridDataCol name="aab004"/>
		  <odin:gridDataCol name="eac001"/>
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135"/>
		  <odin:gridDataCol name="ifa020" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn  header="人员编码"  dataIndex="aac001" hidden="true"/> 
		  <odin:gridColumn  header="镇街道"  dataIndex="eab009"  editor="select" edited="false" width="80" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/>  
		  <odin:gridColumn  header="单位编码"  dataIndex="aab001" edited="false" width="100"/>
		  <odin:gridColumn  header="单位名称"  dataIndex="aab004"  editor="text" edited="false" width="140"/>
		  <odin:gridColumn  header="社保编码"  dataIndex="eac001"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="证件号码"  dataIndex="aae135"  editor="text" edited="false" width="140"/>
		  <odin:gridColumn  header="异常状态"  dataIndex="ifa020"  editor="select" edited="true" codeType="IFA020" width="100" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	
		</div>
		
		 <div id="beiz">
			<table border="0" id="myform3" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   	<tr>    
			   		<odin:textEdit property="beizhu"  label="备注"  size="120"  /> 
			   	</tr> 
			</table>
		</div>
		
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="查询条件" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="faimlyinfo" property="mygroupBox2" title="查询结果" collapsible="true"></odin:groupBoxNew>
 		<odin:groupBoxNew contentEl="beiz" property="mygroupBox3" title="其他信息" collapsible="true"></odin:groupBoxNew>

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	});
</script>
</body>
</html>
<tags:SysCalControl/>

