<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>工伤异地康复转出登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InjuryRehabilitationOut.js"></script>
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
<odin:form action="com/insigma/siis/local/module/injurymgmt/rehabilitationout/SaveAction.do?method=save" method="post">
<!--<odin:hidden property="aae135"/> 人员证件编码 
<odin:hidden property="aac003"/> 人员姓名 
<odin:hidden property="aaz001"/> 单位ID 
-->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aaz159"/> <!--  人员参保关系ID   -->
<odin:hidden property="aac001"/><!--  人员ID  -->
<odin:hidden property="aab001"/><!-- 单位编码 -->
<odin:groupBox title="转出登记信息">			
<table width="100%">
	<tr> 
		<odin:select property="eac071" label="转移类型" codeType="eac071" filter="aaa102 in ('2','3')" required="true"></odin:select>
		<odin:select property="elc074" label="康复类别" codeType="elc074" required="true"></odin:select>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="人员基本信息">			
<table width="100%">
	<tr> 
		<odin:textEdit property="aac003" label="姓名" readonly="true"/>
		<odin:select property="aac004" label="性别" codeType="aac004" readonly="true"></odin:select>
		<odin:dateEdit property="aac006" label="出生日期" readonly="true"/>
	</tr>
	<tr>
		<odin:textEdit property="aae135" label="证件号码" readonly="true"></odin:textEdit>
		<odin:textEdit property="eac001"label="社保编码" readonly="true"></odin:textEdit>
		<odin:textEdit property="aac010"label="参保地"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="eac014" label="联系人"></odin:textEdit>
		<odin:textEdit property="aae005" label="联系电话"></odin:textEdit>
		<odin:textEdit property="aae006"label="地址"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aae007" label="邮政编码"></odin:textEdit>
		<odin:textEdit property="aac076" label="单位名称"></odin:textEdit>
		<odin:textEdit property="aae004"label="单位联系人"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aae008"label="单位联系电话"></odin:textEdit>
		<odin:textEdit property="aae009" label="单位地址"></odin:textEdit>
		<odin:textEdit property="aae010"label="单位邮码"></odin:textEdit>
	</tr>
	 
</table>
</odin:groupBox>
<odin:groupBox title="对方社保信息">			
<table width="100%">
	<tr>
		<odin:textEdit property="aac077"label="社保名称"></odin:textEdit>
		<odin:textEdit property="aac080" label="开户银行"></odin:textEdit>
		<odin:textEdit property="eac072"label="银行开户名"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aac078"label="社保银行帐号"></odin:textEdit>
		<odin:textEdit property="aae011" label="社保联系人"></odin:textEdit>
		<odin:textEdit property="aae012"label="联系电话"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aae014"label="社保地址"></odin:textEdit>
		<odin:textEdit property="aae015" label="邮政编码"></odin:textEdit>
		<odin:textEdit property="aae159"label="电子邮箱"></odin:textEdit>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="医疗信息">			
<table width="100%">
	<tr>
		<odin:textEdit property="aae044"label="医疗机构名称"></odin:textEdit>
		<odin:textEdit property="ekc004" label="疾病名称"></odin:textEdit>
		
	</tr>
	<tr>
		<odin:textEdit property="aae013"label="备注" colspan="8" width="545"></odin:textEdit>
	</tr>
</table>
</odin:groupBox>
</odin:form>     	   	
</odin:base>
</body>
</html>


