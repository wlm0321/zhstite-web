<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>困境儿童救助</title>
<odin:head/>
<script type="text/javascript" src="Childrendifficultie.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="getSalvageStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:SysParam/>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>



<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:form action="/com/insigma/siis/local/module/civilrelief/childrendifficulties/SaveAction.do?method=save" method="post">
<odin:groupBox title="困境儿童录入">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		
		<odin:textEdit property="aae135" label="身份证"  maxlength="18" required="true" onchange="doSelect();"></odin:textEdit>
		<odin:select property="hxk002" label="救助类别" codeType="HXK002" width="250" onchange="doChange();"></odin:select>
		<odin:numberEdit property="hkc038" label="救助金额" decimalPrecision="2" readonly="true"></odin:numberEdit>
	</tr>
	<tr>
		<odin:hidden property="hxk003"/>
		<odin:textEdit property="aac001" label="人员编码"></odin:textEdit>
		<odin:textEdit property="hkc001" label="业务号"></odin:textEdit>
		
	</tr>
	<tr>
		<odin:select property="aae008" label="发放银行" codeType="AAE008" required="true" width="100"></odin:select>
		<odin:textEdit property="aae010" label="银行账户" required="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textarea property="aae013" label="备注" ></odin:textarea>
		<odin:hidden property="aaz002"/>  
	</tr>
</table>	
</odin:groupBox>
</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
	
	});
</script>
</body>
</html>

