<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>221土征退抵扣（2000,8000）</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="landincomement.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>
<script type="text/javascript" src="checkAac001Ac38Stub.js"></script>


</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/landpayment/IncomesaveAction.do?method=incomesave" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	

	
	
	<table width="100%">
		<tr>
			<td><odin:groupBox title="土征金额">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="aic020" label="需要领取的土保的金额"  value="0" required="ture"></odin:textEdit>
					</tr>
					<odin:hidden property="aac001"/>
					<odin:hidden property="aac001_1"/>
					<odin:hidden property="eac001"/>
					<odin:hidden property="aae135"/>
					<odin:hidden property="aac003"/>
					<odin:hidden property="aaa121"/>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>		
	
	
	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	 document.all.aaa121.value='A21001';
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

