<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="BenefitBatchAdjust.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇批量调整</title>


<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitbatchadjust/SaveAction.do?method=save" method="post">
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<br><table><tr><td height="8"></td></tr></table>
	<tags:SysParam/>
		<table border="0" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<td><odin:groupBox title="调资信息">
					<table border="0" align="center" width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />

						<tr>
							<odin:hidden property="aaz001"/>
							<odin:textEdit property="ajc151" label="本次核定失业金" />
							<odin:textEdit property="ajc076" label="本次核定医疗补助金"  />
							<odin:dateEdit property="aae041" label="调整开始年月"  format="Ym" />

						</tr>

											
						<tr>
							
							<odin:textEdit property="aae013" colspan="4" label="备注" width="433"/>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>

		</table>
	</odin:form>
	<script>
	Ext.onReady(function(){
		document.all.aae041.value=Date.addMonthYM(SysParam.pjym,1);
	});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

