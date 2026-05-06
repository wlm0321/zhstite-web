<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>转入</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="RollIn.js"></script>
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

<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/rollin/SaveAction.do?method=save" method="post">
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
					
					<td>
			      	  <odin:button handler="query" text="查询"></odin:button>	
			        </td>
			   	</tr> 
			</table>
		</div>
        
		
		<div id="faimlyinfo">
   	<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="eab0092" codeType="EAB009"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="eab0302" codeType="EAB030"></odin:gridSelectColJs>
   
	<odin:editgrid property="grid1" title="社保信息(注：第一个选择框为是否要转入该人员，第二个选择框为是否要退回该人员)" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="400" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="check"/>
		<odin:gridDataCol name="check2"/>
		  <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135" />
		  <odin:gridDataCol name="eab009"/>
		  <odin:gridDataCol name="eab0092" />
		  <odin:gridDataCol name="eab0302"/>
		  <odin:gridDataCol name="aae006"/>
		  <odin:gridDataCol name="aae005" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="grid1"   dataIndex="check" width="40"  editor="checkbox" edited="true" />
			<odin:gridColumn header="selectall" gridName="grid1"   dataIndex="check2" width="40"  editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="人员编码"  dataIndex="aac001" hidden="true"/> 
		  <odin:gridColumn  header="姓名"  dataIndex="aac003" edited="false" width="80"/>  
		  <odin:gridColumn  header="身份证号码"  dataIndex="aae135" edited="false" width="120"/>
		  <odin:gridColumn  header="原所属镇街道"  dataIndex="eab009"  editor="select" edited="false" width="80" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/>
		  <odin:gridColumn  header="转入后所属镇街道"  dataIndex="eab0092" codeType="EAB009" editor="select" edited="false" width="80" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)"/>
		  <odin:gridColumn  header="转入后所属村社区"  dataIndex="eab0302" codeType="EAB030" editor="select" edited="true" width="80"/>
		  <odin:gridColumn  header="常年居住地"  dataIndex="aae006"  editor="text" edited="true" width="140"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="true" width="80" isLast="true"/>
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
 

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	});
</script>
</body>
</html>
<tags:SysCalControl/>

