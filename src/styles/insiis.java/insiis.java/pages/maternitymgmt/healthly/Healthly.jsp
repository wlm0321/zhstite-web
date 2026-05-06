<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>准生证登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Healthly.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>

</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected ="doSelect"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:form action="com/insigma/siis/local/module/maternitymgmt/healthly/SaveAction.do?method=save" method="post">
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aab001"/><!-- 单位编码 -->
<odin:hidden property="aab004"/><!-- 单位名称 -->
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:groupBox title="准生证登记信息">			
<table width="100%">
	<tr> 
		<odin:textEdit property="amc021" label="生育证号" required="true"/>
		<odin:textEdit property="emc002" label="核发部门"></odin:textEdit>
		<odin:dateEdit property="emc003" label="发证日期" />
	</tr>
	<tr>
		<odin:textEdit property="eac082" label="配偶姓名"></odin:textEdit>
		<odin:textEdit property="eac079" label="配偶社保编码"></odin:textEdit>
		<odin:select property="eac080" label="配偶证件类型" codeType="eac080"/>
	</tr>
	<tr>
		<odin:textEdit property="eac081" label="配偶证件号码"></odin:textEdit>
		<odin:select property="amc027" label="晚育标志" codeType="amc027"></odin:select>
	</tr>
	
</table>
</odin:groupBox>
</odin:form>     	   	
</odin:base>
</body>
</html>


