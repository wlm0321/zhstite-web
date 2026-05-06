<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>制卡情况查询</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MadeCardInfoQuery.js"></script>
<script type="text/javascript" src="getMadeCardInfoStub.js"></script>
</head>
<body>
<odin:base>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill/>
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query"
			iconCls="iconToolBarBtnQuery" isLast="true"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<odin:hidden property="aae135" />
	<odin:hidden property="aac001" />
	<odin:groupBox title="查询条件">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple/>
				<odin:select property="eac052" label="卡状态" codeType="EAC052"></odin:select>
			    
			</tr>
			<tr>
			<odin:dateEdit property="eac116" label="制卡时间"></odin:dateEdit>
				<td><input type="checkbox" name="nophoto" 
					onclick="changeNoPhoto()" />无照片</td>
				<td><input type="checkbox" name="havephoto"
					onclick="changeHavePhoto()" checked='checked'/>有照片</td>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac052" codeType="EAC052"></odin:gridSelectColJs>
	<odin:grid property="ab02" width="782" height="420" title="发卡情况信息" rowDbClick="showphoto">
		<odin:gridDataModel>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="eac051"></odin:gridDataCol>
			<odin:gridDataCol name="eac115"></odin:gridDataCol>
			<odin:gridDataCol name="eac116"></odin:gridDataCol>
			<odin:gridDataCol name="eac052"></odin:gridDataCol>
			<odin:gridDataCol name="eaz044"></odin:gridDataCol>
			<odin:gridDataCol name="eaz045" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aac001" width="150" header="人员ID" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" width="150" header="身份证"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" width="60" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" width="50" header="性别"
				editor="select" codeType="AAC004"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac051" width="150" header="卡号"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac115" width="80" header="制卡人"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac116" width="80" header="制卡时间"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac052" width="50" header="卡状态"
				editor="select" codeType="EAC052"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz044" width="80" header="领卡人姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz045" width="100" header="领卡人身份证"
				isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:base>
</body>
</html>

