<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>残疾人登记模块</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="disabilityRegister.js"></script>
<script type="text/javascript" src="createEac001Stub.js"></script>
<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
<script type="text/javascript" src="getBirthdayStub.js"></script>
<script type="text/javascript" src="getSexStub.js"></script>
<script type="text/javascript" src="getEac001Stub.js"></script>
<script type="text/javascript" src="createAac001Stub.js"></script>
<script type="text/javascript" src="getPerInfo_QmcbStub.js"></script>
<script type="text/javascript" src="seleOneAllInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
<!--	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	-->
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="PersonInfo" onPersonCleared=""/>
<odin:form action="com/insigma/siis/local/module/cooperativemedicalcare/disbility/SaveAction.do?method=save" method="post">

<odin:groupBox title="基本信息">
		<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		 <odin:textEdit property="aac003" label="姓名" required="true" />		    
					 <odin:textEdit property="aae135" label="身份证号码" required="true" onchange="CheckIdCard()"/>	
					 <odin:select property="aac004" label="性别" codeType="AAC004" required="true" readonly="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:dateEdit property="aac006a" label="出生年月" required="true" onchange="setAac006a()"></odin:dateEdit>
			  		<odin:select property="aac005" label="民族" codeType="AAC005" required="true"></odin:select>
			  		<odin:select property="aac009" label="户口性质" codeType="AAC009" required="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" required="true"  onchange="getEac131()"></odin:select>
			  		<odin:select property="eac131" label="村/社区" codeType="EAC131" required="true" ></odin:select>
			  		<odin:textEdit property="eac132" label="组" ></odin:textEdit>
			  </tr><!--
			  <tr>
			  	<odin:select property="aae147" label="本人定居生活地" codeType="aae147"></odin:select>
			  </tr>
			  --><tr>
			  		<odin:textEdit property="aae006" label="家庭地址" colspan="4" size=""></odin:textEdit>
			  		<odin:hidden property="aac001"/>
			  		<odin:hidden property="aac006"/>
			  		<odin:hidden property="eac001"/>
			  		<odin:hidden property="aab008"/>
			  		<odin:hidden property="aae041"/>
			  </tr>
		</table>
</odin:groupBox>
<odin:groupBox title="残疾人信息">
	<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
		<tr>
			<odin:select property="eac134" label="残疾人类型" required="true" codeType="CJLX"></odin:select>
			<odin:textEdit property="ald001" label="残疾人编号" required="true" onchange="checkDisbilityNum()"></odin:textEdit>
			<odin:dateEdit property="aab008a" label="发证日期" required="true" onchange="setAab008()"></odin:dateEdit>			
		</tr>
		<tr>
			<odin:dateEdit property="aae041a" label="待遇享受日期" required="true" onchange="setAae041()"></odin:dateEdit>
		</tr>
	</table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

