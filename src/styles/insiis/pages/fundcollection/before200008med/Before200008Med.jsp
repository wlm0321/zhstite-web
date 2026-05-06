<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>2000年8月补缴医疗</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Before200008Med.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="getMedInsInfStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/before200008med/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="计算(<U>C</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="2000年8月前补缴医疗">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
				<odin:select property="aaz001" label="单位名称" required="true"/>  						
				<odin:hidden property="aac001"/>
				<odin:hidden property="aaa121" value="A20044"/>
				<odin:select property="aae140" label="险种类型" codeType="AAE140" readonly="true"></odin:select>
				<!-- <odin:select property="aaa121"  label="补缴类型" codeType="AAA121" value="A20044" readonly="true"/>-->		
			</tr>
			<tr>
				<odin:hidden property="aaz157"/>
				<odin:hidden property="aaz159"/>
				<odin:hidden property="aae180"/>
				<odin:dateEdit property="aac007" label="参加工作日期" format="Ym" readonly="true"></odin:dateEdit>
				<odin:textEdit property="rate" label="补缴基数" value="20" readonly="true"></odin:textEdit>
				<odin:select property="eaa035" label="缴费方式" codeType="EAA035" value="2" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="aab033" label="征收方式" codeType="AAB033" value="3" readonly="true"></odin:select>
				<odin:dateEdit property="aae041" label="补缴开始年月" format="Ym"></odin:dateEdit>
				<odin:dateEdit property="aae042" label="补缴结束年月" format="Ym" value="200007" readonly="true"></odin:dateEdit>

			</tr>
			<tr>
				<odin:textEdit property="eac003" label="补缴月数" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae022" label="个人应缴金额" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae058" label="补缴总金额" readonly="true"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

