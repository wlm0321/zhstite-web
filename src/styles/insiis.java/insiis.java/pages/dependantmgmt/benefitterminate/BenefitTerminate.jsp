<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="canChangeStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/dependantmgmt/benefitterminate/BenefitTerminate.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>供养待遇终止</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="canBenefitTerminate"/>
<odin:form action="/com/insigma/siis/local/module/dependantmgmt/benefitterminate/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>		
		<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			   <tr>
			     <odin:select property="aae116" label="待遇状态"  codeType="aae116" />
			     <odin:select property="eac060" label="终止原因"  codeType="eac060" required="true" filter="aaa105='2003'"/>
			     <odin:dateEdit property="eac061" label="终止年月"  format="Ym"/>   
			   </tr>
			   <tr> 
			  	 <odin:textEdit property="aae013" label="备注" colspan="6" width="543"/>
			   </tr>
			   <tr>			   	 
			   	 <odin:hidden property="aac001"/>
			   	 <odin:hidden property="aaz159"/>
			   	 <odin:hidden property="aaz001"/>
			   	 <odin:hidden property="eae003"/>
			   	 <odin:hidden property="eac059"/>
			   </tr>
			</table>
		</odin:groupBox> 	
<div id="div_grid"></div>

<odin:grid property="gridItem" applyTo="div_grid" title="待遇信息" width="785" height="160">
<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" />   
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="100"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="150"/>
  <odin:gridColumn  header="待遇金额" dataIndex="aae019" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid> 
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

