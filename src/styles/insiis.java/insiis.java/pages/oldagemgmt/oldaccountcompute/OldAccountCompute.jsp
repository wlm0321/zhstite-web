<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老账户结息</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OldAccountCompute.js"></script>
<script type="text/javascript" src="getAaz159ByIdStub.js"></script>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
</head>
<body>
<odin:base>
	
	
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清空(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar isLast="true" text="结息(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
        </table>	
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/oldaccountcompute/SaveAction.do?method=save" method="post">
<table>
	<tr>
		
		<odin:hidden property="aac001"/>
		<odin:hidden property="eac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="aae135"/>
	</tr>
</table>		
		
		
		<odin:groupBox title="结息条件">
			<table>
			 <odin:hidden property="aaz159"/>
			 <tr>
			    <td><odin:select property="aae140" label="险种" required="true" codeType="AAE140" /><td>
			    <td><odin:select property="eac040" label="结算类型" required="true" codeType="EAC040"/><td>
			    <td><odin:dateEdit property="eac038" label="结算年月" required="true" format="Ym"></odin:dateEdit><td>
			 </tr>
			</table>
		</odin:groupBox>
		
</odin:form>
<script>
	Ext.onReady(function(){	
	});
</script>
</odin:base>
</body>
</html>


