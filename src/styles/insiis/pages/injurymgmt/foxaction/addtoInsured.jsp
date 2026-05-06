<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤参保补充登记</title>
<odin:head/>
<script type="text/javascript" src="addtoInsured.js"></script>
<script type="text/javascript" src="selectAab001Stub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<odin:keyMap property="testAddKey">
	    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>

	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>

	<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="saves" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	
	<odin:form action="/com/insigma/siis/local/module/injurymgmt/foxaction/SaveAction.do?method=save">
		<odin:hidden property="aac001"/>
		<odin:hidden property="flag"/>
		<odin:hidden property="biaoji"/>
		<table width="98%" align="center">
			<tr>
			  <td>
				<odin:groupBox title="工伤基本信息">
					<table  align="center" width="100%"  cellpadding="0" cellspacing="0">
					   <odin:tabLayOut/>
					   <tr>
					     <odin:textEdit property="eac001" label="人员编码"></odin:textEdit>
					     <tags:BasicCorpInfoSimple selectSuccess="doChange"/> 	
					   </tr>
					</table>
				</odin:groupBox>
			  </td>
			</tr>
		</table>
	</odin:form>
</odin:base>
</body>
</html>

