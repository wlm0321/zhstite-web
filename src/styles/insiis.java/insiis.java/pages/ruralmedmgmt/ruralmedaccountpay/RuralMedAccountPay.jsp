<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民医疗账户提现</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedAccountPay.js"></script>
<script type="text/javascript" src="getInsinfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedaccountpay/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="城乡居民医疗账户提现">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
			</tr>
			<tr>
				<odin:hidden property="aac001"/>
				<odin:hidden property="eaz078"/>
				<odin:textEdit property="eac001" label="社保编码" readonly="true"></odin:textEdit>
				<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae135" label="身份证号" readonly="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit property="eaz088" label="户号" readonly="true"></odin:textEdit>
				<odin:select property="eaz079" label="户别" codeType="EAZ079" readonly="true"></odin:select>
				<odin:select property="aaa156" label="与户主关系" codeType="AAA156" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eab009" label="镇(街道)" codeType="EAB009" readonly="true"></odin:select>
				<odin:select property="eaz076" label="街村委会" codeType="EAZ076" readonly="true"></odin:select>
				<odin:select property="eaz077" label="街路巷" codeType="EAZ077" readonly="true"></odin:select>
			</tr>
			<tr>
				
				<odin:select property="aae140" label="险种" codeType="AAE140" readonly="true"></odin:select>
				<odin:select property="aaz289" label="征缴规则" codeType="AAZ289" size="74" colspan="4" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:textEdit property="aae022" label="个人缴费" readonly="true"></odin:textEdit>
				<odin:textEdit property="ekc001" label="医保卡余额" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae239" label="利息" readonly="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit property="medcard" label="医保卡提现金额" readonly="true"></odin:textEdit>
				<odin:textEdit property="aae241" label="退回统筹" readonly="true"></odin:textEdit>
				<odin:textEdit property="total" label="提现金额" readonly="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit property="eaz040" label="退费原因" value="死亡"></odin:textEdit>
				<odin:dateEdit property="alc040" label="死亡时间"></odin:dateEdit>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

