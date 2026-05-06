<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>大学生批量退保</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src=UndergraduateBatchBack.js></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/undergraduatemgmt/undergraduatebatchback/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="学校">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
				<odin:select property="eac116" label="学校" codeType="EAC116"></odin:select>
			</tr>
		</table>
</odin:groupBox>
<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" title="重复参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false" pageSize="50"
	width="782" height="400" url="/com/insigma/siis/local/module/undergraduatemgmt/undergraduatebatchback/SearchPersonInfoAction.do?method=searchPersonInfo">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aac001"></odin:gridDataCol>
		<odin:gridDataCol name="eac001"></odin:gridDataCol>
		<odin:gridDataCol name="aae135"></odin:gridDataCol>
		<odin:gridDataCol name="aac003"></odin:gridDataCol>
		<odin:gridDataCol name="aac004"></odin:gridDataCol>
		<odin:gridDataCol name="eac117" />
  		<odin:gridDataCol name="eac118" />
  		<odin:gridDataCol name="eac119" />
  		<odin:gridDataCol name="eac120" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn></odin:gridRowNumColumn>
		<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="eac001" header="社保编码" width="80"></odin:gridColumn>
		<odin:gridColumn dataIndex="aae135" header="身份证" width="150"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac003" header="姓名" width="80"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac004" header="性别" width="40" editor="select"></odin:gridColumn>
		<odin:gridColumn header="系"  dataIndex="eac117" width="100"/>
  		<odin:gridColumn header="年级"  dataIndex="eac118" width="60"/>
  		<odin:gridColumn header="班级"  dataIndex="eac119" width="80"/>
  		<odin:gridColumn header="班主任"  dataIndex="eac120" width="80" isLast="true"/>	
  	</odin:gridColumnModel>
	<odin:gridJsonData>
			{
				'totalCount':0,
			 	'data':[]	
			}
	</odin:gridJsonData>
</odin:gridWithPagingTool>		
</odin:form>
</odin:base>
</body>
</html>

