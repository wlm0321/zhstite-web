<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>职工补缴申请</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="isTreatmentStub.js"></script>
<script type="text/javascript" src="PlanWithinBack.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
<script type="text/javascript" src="getEab014Stub.js"></script>
<script type="text/javascript" src="isRepeatPaymentStub.js"></script>

</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/planwithinback/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="效验(<U>J</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table width="100%">
		<tr>
			<td><odin:groupBox title="">
			    <table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnits" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="aac003" label="姓名"  readonly="true"></odin:textEdit>
						<odin:select property="aae140" label="险种" codeType="AAE140"  required="true"/>
					   <odin:select property="eaz133" label="汇总方式" codeType="EAZ133"    required="true"></odin:select>
					</tr>
					<tr>
						<odin:select property="aab033" label="征收方式" editor="false" data="['2','税务征收'],['3','经办机构自收']" required="true" onchange="setAab033"/>
						<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true"></odin:select>	
						<odin:numberEdit property="aae022" label="补缴金额" decimalPrecision="2"  required="true"></odin:numberEdit>
					</tr>
					<tr>
					
					<td colspan="6">						
						<table>
							<tr>
								<odin:dateEdit property="eaz036"
									label="&nbsp&nbsp&nbsp&nbsp起止年月" format="Ym" size="20" required="true"/>
								<td nowrap>--</td>
								<odin:dateEdit property="eaz037" format="Ym" size="20" required="true"/>
							</tr>
						</table>
						</td>
					</tr>
					<odin:hidden property="aac001"/>
					<odin:hidden property="aaa115"/>

				</table>
			</odin:groupBox></td>
		</tr>
	</table> 

</odin:form>
	
</odin:base>
<script type="text/javascript">

Ext.onReady(function(){

	odin.setSelectValue('aab033', "3");
	odin.setSelectValue('eaz133', "2");
	odin.setSelectValue('eaa035', "1");
	setAab033();
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


