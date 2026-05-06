<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<script type="text/javascript" src="checkdyStub.js"></script>
<script type="text/javascript" src="relativeNursingRecovery.js"></script>
<script type="text/javascript" src="getdyStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>近亲属护理支付暂停恢复</title>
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
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingRecovery/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aac003"/> 
<odin:groupBox title="业务信息">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:select property="aab301" codeType="AAB301" label="所属行政区代码" filter="aaa102 in ('330402','330403','330411')" 
		onchange="getEab009" required="true"></odin:select>		
		<odin:select property="eab009" codeType="EAB009" label="所属镇/街道" required="true" onchange="getEab030" ></odin:select>
		<odin:select property="eab030" codeType="EAB030" label="所属社区" required="true"></odin:select>
	</tr>
	<tr>
		<odin:select property="enc140" codeType="ENC140" label="医保类别" required="true"></odin:select>
		<odin:textEdit property="eac060" label="恢复原因" required="true"> </odin:textEdit>
		<odin:dateEdit property="eac061" format="Ym" label="恢复年月" required="true"></odin:dateEdit>
	</tr>
	<tr>
		<odin:textarea property="aae013" label="备注" colspan="6"></odin:textarea>
	</tr>
</table>
</odin:groupBox>

</odin:form>
</odin:base>
</body>
</html>


