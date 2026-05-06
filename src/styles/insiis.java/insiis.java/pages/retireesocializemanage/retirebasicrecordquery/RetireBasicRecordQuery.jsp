<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休基础档案查询</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="RetireBasicRecordQuery.js"></script>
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
			   		<odin:select property="eab009" codeType="eab009" label="所属镇街道"  size="20"  filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/> 
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态"  size="20"  />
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
	<odin:editgrid property="grid1" title="社保信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
			 <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="aae004"/>
		  <odin:gridDataCol name="aab001" />
		  <odin:gridDataCol name="aab004"/>
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			 <odin:gridColumn  header="人员编码"  dataIndex="aac001" hidden="true"/> 
		  <odin:gridColumn  header="专管员"  dataIndex="aae004" edited="false" width="80"/>  
		  <odin:gridColumn  header="单位编码"  dataIndex="aab001" edited="false" width="80"/>
		  <odin:gridColumn  header="单位名称"  dataIndex="aab004"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="社保编码"  dataIndex="eac001"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="证件号码"  dataIndex="aae135"  editor="text" edited="false" width="140" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>	 
				
   	<odin:gridSelectColJs name="ifa001" codeType="IFA001"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa002" codeType="IFA002"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa003" codeType="IFA003"></odin:gridSelectColJs>
   	
   	<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="eab030" codeType="EAB030"></odin:gridSelectColJs>
   	
   	<odin:gridSelectColJs name="ifa005" codeType="IFA005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa006" codeType="IFA006"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa007" codeType="IFA007"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa008" codeType="IFA008"></odin:gridSelectColJs>
       
<odin:editgrid property="grid2" title="镇街道社会化管理信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
			 <odin:gridDataCol name="aac001"/>
			  <odin:gridDataCol name="aac003"/>
			   <odin:gridDataCol name="aae135"/>
		  <odin:gridDataCol name="ifa001"/>
		  <odin:gridDataCol name="ifa002"/>
		  <odin:gridDataCol name="ifa003"/>
		  <odin:gridDataCol name="aae006"/>
		  <odin:gridDataCol name="aae007"/>
		  <odin:gridDataCol name="aae005"/>
		  <odin:gridDataCol name="eab009"/>
		  <odin:gridDataCol name="eab030"/>
		  <odin:gridDataCol name="ifa005"/>
		  <odin:gridDataCol name="ifa006"/>
		  <odin:gridDataCol name="ifa007"/>
		  <odin:gridDataCol name="ifa008" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="人员编码"  dataIndex="aac001" width="80"   hidden="true"/>
			<odin:gridColumn  header="人员编码"  dataIndex="aac003" width="80"  />
			<odin:gridColumn  header="人员编码"  dataIndex="aae135" width="140"  />
		  <odin:gridColumn  header="政治面貌"  dataIndex="ifa001" codeType="IFA001" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="文化程度"  dataIndex="ifa002" codeType="IFA002" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="健康状况"  dataIndex="ifa003" codeType="IFA003" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="常年居住地"  dataIndex="aae006" width="140"/>
		  <odin:gridColumn  header="邮编"  dataIndex="aae007" width="80"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005" width="120"/>
		  <odin:gridColumn  header="所在镇街道"  dataIndex="eab009" codeType="EAB009" editor="select" edited="false" width="100" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/>
		  <odin:gridColumn  header="所在村社区"  dataIndex="eab030" codeType="EAB030" editor="select" edited="false" width="100"/>
		  <odin:gridColumn  header="特长技能或兴趣爱好"  dataIndex="ifa005" codeType="IFA005" editor="select" edited="false" width="160"/>
		  <odin:gridColumn  header="档案存放部门"  dataIndex="ifa006" codeType="IFA006" editor="select" edited="false" width="120"/>
		  <odin:gridColumn  header="退休后目前发挥"  dataIndex="ifa007" codeType="IFA007" editor="select" edited="false" width="120"/>
		  <odin:gridColumn  header="特殊人员情况" dataIndex="ifa008" codeType="IFA008" editor="select" edited="false"   width="100" isLast="true"/>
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

