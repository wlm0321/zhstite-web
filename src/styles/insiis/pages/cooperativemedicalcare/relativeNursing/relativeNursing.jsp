<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<script type="text/javascript" src="checkSameStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="relativeNursing.js"></script>
<script type="text/javascript" src="getPersonByIdStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>企业养老待遇核定</title>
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
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursing/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aac003"/>
<odin:groupBox title="基本信息">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:select property="aab301" codeType="AAB301" label="所属行政区代码" filter="aaa102 in ('330402','330403','330411')" 
		onchange="getEab009" required="true"></odin:select>
		<odin:select property="eab009" codeType="EAB009" label="所属镇/街道" onchange="getEab030" ></odin:select>
		<odin:select property="eab030" codeType="EAB030" label="所属社区" ></odin:select>
	</tr>
	<tr>
		<odin:select property="enc140" codeType="ENC140" label="医保类别" required="true"></odin:select>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="待遇核定">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:select property="enc100" label="人员类别" codeType="ENC100"></odin:select>
		<odin:select property="enc011" label="支付类别" codeType="ENC011" value='1'></odin:select>
		<odin:dateEdit property="enc012" label="护理开始年月" format="Ymd"></odin:dateEdit>
	</tr>
	<tr>
		<odin:select property="enc015" label="购买护理费用(元/月)" value="600" data="['300', '300'],['600', '600']"
		 required="true"></odin:select>
		<odin:numberEdit property="enc016" label="补发月数"></odin:numberEdit>
		<odin:numberEdit property="enc017" label="补发金额"></odin:numberEdit>
	</tr>
	<tr>
		<odin:textarea property="aae013" label="备注" colspan="6"></odin:textarea>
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

