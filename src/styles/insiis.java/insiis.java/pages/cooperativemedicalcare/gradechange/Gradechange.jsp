<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊人员居民医保档次变更</title>
<odin:head />
<script type="text/javascript" src="Gradechange.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/gradechange/SaveAction.do?method=save" method="post">
	<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table width="98%" align="center">
		<tr>
			<td><odin:groupBox title="人员信息">
				<table align="center" width="100%" cellpadding="0" cellspacing="0"
					border="0">
					<odin:tabLayOut />
					<tr>
						<tags:BasicCorpInfoSimple dispWidth="230" />
					</tr>
					<tr>
						<odin:textEdit property="eac001" label="社保编码" readonly="true" />
						<odin:textEdit property="aac003" label="姓名" readonly="true" />
						<odin:textEdit property="aae135" label="身份证" readonly="true" />
				    </tr>
				    <tr>		
						<odin:select property="aae140" label="参保险种" codeType="AAE140"
							readonly="true" />
						<odin:dateEdit property="aac007" label="参保工作时间" readonly="true" />
						<odin:select property="aaz289" label="参保费率" codeType="AAZ289"
							readonly="true" />
							<odin:hidden property="aac001" />
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>
</odin:form>
</odin:base>
</body>
</html>


