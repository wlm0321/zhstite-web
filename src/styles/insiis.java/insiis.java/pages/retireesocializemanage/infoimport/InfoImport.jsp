<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休人员基本信息</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="InfoImport.js"></script>
<script type="text/javascript" src="contrastInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" isLast="true"/>
	<odin:opLogButtonForToolBar/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/basicinfoquery/SaveAction.do?method=save" method="post">
		<div id="faimlyinfo">
		
		<odin:groupBox title="盘片导入(盘片格式 <姓名><身份证><社保编号>" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				   </tr>
				   <tr>
				  
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
		
			 <odin:toolBar property="myToolBar1">
			 			<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="全部导出" handler="daochu1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
	
	<odin:editgrid property="grid1" title="正确列表" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135"/>
		  <odin:gridDataCol name="eac001" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="身份证号码"  dataIndex="aae135" editor="text" edited="false" width="160"/>
		  <odin:gridColumn  header="社保编码" dataIndex="cw" editor="text" edited="false" width="120" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	
		 
			 <odin:toolBar property="myToolBar2">
						<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="全部导出" handler="daochu2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>				
	
	<odin:editgrid property="grid2" title="错误列表" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar2"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		 
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135"/>
		  <odin:gridDataCol name="eac001"/>
		  <odin:gridDataCol name="cw" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="120"/>
		  <odin:gridColumn  header="身份证号码"  dataIndex="aae135"  editor="text" edited="false" width="160"/>
		  <odin:gridColumn  header="社保编码"  dataIndex="eac001"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="错误信息" dataIndex="cw"  editor="text" edited="false"  width="200" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		
		
		
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
		</div>
		
		<odin:groupBoxNew contentEl="faimlyinfo" property="mygroupBox3" title="导入信息对比" collapsible="true"></odin:groupBoxNew>
 

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
<!--	    Ext.getCmp('mygroupBox2').show();-->
<!--	    Ext.getCmp('mygroupBox1').show();-->
<!--	    document.all.aac001.value='<%=request.getParameter("aac001")%>';-->
<!--	    var aac001=document.all.aac001.value;-->
<!--	    if(aac001!="null"&&aac001!=""){-->
<!--			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',-->
<!--			                   {'personId':aac001},-->
<!--			                   intelligentSearch_setPersonDetails,-->
<!--			                   null);-->
<!--	    }-->
<!--		getMedicalYearPara(getMedicalYearParaSuccess,getMedicalYearParaFail);	-->
	});
</script>
</body>
</html>
<tags:SysCalControl/>

