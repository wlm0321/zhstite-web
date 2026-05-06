<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育津贴月结算门诊补发</title>

<script type="text/javascript" src="save2Stub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<script type="text/javascript" src="BenefitMonthlyBF.js"></script>


<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<tags:SysParam />
<odin:MDParam></odin:MDParam>
</head>
<body>


<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doEkc005" onPersonCleared="qkEkc005"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
	
	<odin:groupBox title="生育津贴月结算">
		<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthly/Save3Action.do?method=save3" method="post">
		<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="aac001"/>
				<odin:hidden property="aac003"/>
				<odin:hidden property="aaz308"/>
				<odin:textEdit property="ekc005" label="临床诊断" size="16" disabled="true" />
				<odin:textEdit property="amc024" label="生育医疗类别" size="16" disabled="true" />
				<odin:textEdit property="amc026" label="生育津贴类型" size="32" disabled="true" />
				<!--<odin:select property="amc024" label="生育医疗类别" codeType="AMC024" size="16" disabled="true" />
				<odin:select property="amc026" label="生育津贴类型" codeType="AMC026" size="16" disabled="true" />-->
			</tr>
			<tr>
				<odin:select property="sfyjt" editor="true" data="['1','是'],['2','否']" value="2" label="是否持有准生证" size="13" onchange="doSfyjt()"></odin:select>
				<odin:textEdit property="emc001" label="缴费基数" value="0.00" size="16" disabled="true" />
				<odin:textEdit property="eac045" label="生育津贴" value="0.00" size="16" disabled="true" onchange="doEac046()"/> 
			</tr>
			<tr>
				<odin:textEdit property="eae010" label="生育医疗费总额" value="0.00" size="16" disabled="true" />
				<odin:textEdit property="ame001" label="生育医疗费（机构）" value="0.00" size="16" disabled="true" />
				<odin:textEdit property="eac044" label="生育医疗费补差" value="0.00" size="16" disabled="true" onchange="doEac046()"/>
			</tr>
			<tr>
				<odin:textEdit property="eac046" label="支付总额" value="0.00" size="16" disabled="true" />
				<odin:dateEdit property="aae002" label="业务年月" format="Ym" size="16" required="true" ></odin:dateEdit>
				<!--<td align="right"><odin:button text="保存" handler ="save"/></td>-->
			</tr>
		</table></odin:form>
	</odin:groupBox>
</odin:base>

<script type="text/javascript">
Ext.onReady(function(){
	var date=SysParam.sysdate;
	document.all.aae002.value=date.format('Ym');
});
</script>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

