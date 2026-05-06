<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<script type="text/javascript" src="checkdyStub.js"></script>
<script type="text/javascript" src="relativeNursingStop.js"></script>
<script type="text/javascript" src="getdyStub.js"></script>
<script type="text/javascript" src="getXxStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>近亲属护理终止一次性支付</title>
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
		<odin:textEdit property="eac060"  label="终止原因"  required="true"></odin:textEdit>
		<odin:dateEdit property="eac061" label="终止年月" format="Ym" required="true"></odin:dateEdit>
		<odin:dateEdit property="enc014"  label="死亡时间" format="Ymd" ></odin:dateEdit>
	</tr>
	<tr>
		<odin:textarea property="aae130"  label="备注" colspan="4"></odin:textarea>
		<odin:numberEdit property="aae019" label="应支付金额" value='0' required="true"></odin:numberEdit>
	</tr>
</table>
</odin:groupBox>
	<odin:groupBox title="支付信息">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:select property="aae145" label="收支方式" codeType="AAE145" value="11" readonly="true"></odin:select>
	</tr>
	<tr>
		<odin:select property="aaa170" label="与参保人关系" codeType="AAA170" filter="aaa105 is null" required="true"></odin:select>
		<odin:textEdit property="aaf003" label="领取人姓名" required="true"></odin:textEdit>
		<odin:textEdit property="aaf135" label="证件号码" required="true" onchange="getJcxx()"></odin:textEdit>
	</tr>
	<tr>
		<odin:select property="aaf008" label="委托发放银行" codeType="AAE008" required="true"></odin:select>
		<odin:textEdit property="aaf010" label="银行账号" required="true"></odin:textEdit>
		<odin:textEdit property="aaf005" label="领取人电话"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aaf049" label="异地开户银行"></odin:textEdit>
	</tr>
	</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>

