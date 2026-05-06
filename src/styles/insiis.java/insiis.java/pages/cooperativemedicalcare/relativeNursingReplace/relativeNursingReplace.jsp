<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<script type="text/javascript" src="relativeNursingReplace.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>近亲属护理终止补发</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:separator></odin:separator>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br/>
<br/>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingStop/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aac003"/>
<odin:groupBox title="录入信息">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:textEdit property="eac060"  label="补发原因"  required="true"></odin:textEdit>
		<odin:textEdit property="aae019" label="补发金额" value='0' required="true"></odin:textEdit>
		<odin:textarea property="aae130"  label="备注" colspan="4"></odin:textarea>
	</tr>
</table>
</odin:groupBox>
	<odin:groupBox title="支付信息">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:select property="aae145" label="支付方式" codeType="AAE145" value="11" readonly="true"></odin:select>
	</tr>
	<tr>
		<odin:select property="aae008" label="委托发放银行" codeType="AAE008"  required="true"></odin:select>
		<odin:textEdit property="aae010" label="银行账号" required="true"></odin:textEdit>
		<odin:textEdit property="eaz010" label="异地开户银行"></odin:textEdit>
	</tr>
	</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>

