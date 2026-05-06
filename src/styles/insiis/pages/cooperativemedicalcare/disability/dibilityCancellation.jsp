<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head> 
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>残疾人注销登记模块</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkStub.js"></script>
<script type="text/javascript" src="disbilityCancellation.js"></script>
</head>
<body onload="setFlag()">
<odin:base>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="com/insigma/siis/local/module/cooperativemedicalcare/disbility/CancellationDisbilityAction.do?method=cancellationDisbility" method="post">
	<odin:groupBox title="信息查询">
		<table>
			<tr>
				<odin:textEdit property="aac003" label="姓名" required="true" />		    
				<odin:textEdit property="aae135" label="身份证号码" required="true" onchange="selectOne()"/>	
				<odin:textEdit property="ald001" label="残疾人编码" required="true" onchange="selectOne()"/>
				<odin:hidden property="aac001"/>
				<odin:hidden property="flag"/>
				<odin:hidden property="ald003"/>
				<odin:hidden property="ald004"/>
			</tr>			
		</table>
		</odin:groupBox>
		<odin:groupBox title="注销过程">
		<table>
			<tr>
				<odin:select property="ald002" label="注销原因" codeType="ALD002" required="true"></odin:select>
				<odin:dateEdit property="ald003a" label="注销时间" onchange="setAld003()" required="true"></odin:dateEdit>
			</tr>
			<tr>
				<odin:textarea property="aae013" label="备注" colspan="2"></odin:textarea>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

