<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保丧葬补贴联系单</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="jubaofuneralsubsidylist.js"></script>
<script type="text/javascript" src="findAaa038Stub.js"></script>
<script type="text/javascript" src="findAac001Stub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/jubaofuneralsubsidylist/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="工作联系单">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aac003"   label="参保人员" maxlength="50" required="true"/>
				<odin:textEdit property="aae135"   label="证件号码" maxlength="20" required="true"/>
				<odin:dateEdit property="aae031_" label="死亡时间" format="Y-m-d" required="true" onchange="findquery()"/>
				<odin:hidden property="aac001" />
				<odin:hidden property="eac001" />
				<odin:hidden property="aae031" />
			</tr>
			<tr>
				<odin:select property="eab009" label="镇、街道" codeType="EAB009" required="true"
				 	onchange="getEab030" editor="false"/>
				<odin:select property="eab030" label="村、社区" codeType="EAB030" editor="false" />
				<odin:textEdit property="aaa038"   label="丧葬补贴" maxlength="13" required="true"/>
			</tr>
			<tr>
				<odin:select property="eae021" label="关系" codeType="AAE144"  filter="AAA102 in ('1','2','5','7','99')" editor="false" required="true"/>
				<odin:textEdit property="aae133"   label="领取人姓名" maxlength="50" required="true"/>
				<odin:textEdit property="aae005"   label="联系电话" maxlength="20" />
			</tr>
			<tr>
				<odin:hidden property="aae136" />
				<odin:textEdit property="aae013"   label="备注" maxlength="200" width = "680" colspan="6"/>
			</tr>
		</table>
	</odin:groupBox>

</odin:form>
</odin:base>
</body>
</html>

