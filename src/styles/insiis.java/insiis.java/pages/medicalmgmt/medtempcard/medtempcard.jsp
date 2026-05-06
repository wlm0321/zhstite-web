<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>市民卡信息变更</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="medtempcard.js"></script>
<script type="text/javascript" src="insertcardStub.js"></script>
<script type="text/javascript" src="deletecardStub.js"></script>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medtempcard/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="确定(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:groupBox title="">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                    <odin:textEdit property="eac051" label="卡号"  width="160" />
	                    <odin:hidden property="aac001"/>
	                    <odin:hidden property="aac003"/>
	                    <td>
	                    <odin:button text="新增"  handler="insert_s"/>
	                    </td>
	                    
				   </tr>			    		   			    		   
				</table>
</odin:groupBox>


</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

