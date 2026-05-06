<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script type="text/javascript" src="BenefitItems.js"></script> 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇项目</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<tags:SysParam/>
<odin:base>
		<table width="100%">
			<tr>
				<td width="750" align="left" valign="top">
					<div id="grid1"></div>
				</td>			
			</tr>
		</table>
		  
  <odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="" />
			<odin:fill></odin:fill>		
			<odin:buttonForToolBar text="打印" handler="print" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
		
		
		
		
		
		
<odin:gridSelectColJs name="eae005" codeType="eae005" ></odin:gridSelectColJs>
<odin:grid property="project" applyTo="grid1" counting="true" grouping="true" groupCol="hz" title="待遇信息" width="770" height="520"        topBarId="btnToolBar">
<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />  
  <odin:gridDataCol name="hz" /> 
  <odin:gridDataCol name="aae041" />
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="aae019" />
  <odin:gridDataCol name="eae005" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="80"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="100"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="开始年月" dataIndex="aae041" width="80"/>
  <odin:gridColumn  header="结束年月" dataIndex="aae042" width="80"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" width="80" />
  <odin:gridColumn  header="统筹类型" dataIndex="eae005" editor="select" edited="false" codeType="eae005" width="80" />
  <odin:gridColumn  header="备注" dataIndex="aae013" width="180" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>








</odin:base>
</body>
</html>

