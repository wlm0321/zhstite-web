<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土保人员信息查询</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="LandlessPersonQuery.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:buttonForToolBar text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true"  text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
</odin:toolBar>
<odin:groupBox title="查询条件">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
			<odin:select property="ryzt" label="人员状态" data="['1','未到账'],['2','在保'],['3','在保终止'],['4','退休'],['5','退休暂停'],['6','退休终止'],['7','全部'],['8','城乡转流转']"></odin:select>
			<td>
				<odin:checkbox property="aae010_check" label="银行账号为空" value="0"></odin:checkbox>
			</td>
		</tr>
	</table>
</odin:groupBox>
<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" title="参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false" pageSize="50"
	width="782" height="400" url="/com/insigma/siis/local/module/landlessmgmt/landlesspersonquery/SearchPersonInfoAction.do?method=searchPersonInfo">
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aac001"></odin:gridDataCol>
		<odin:gridDataCol name="eac001"></odin:gridDataCol>
		<odin:gridDataCol name="aae135"></odin:gridDataCol>
		<odin:gridDataCol name="aac003"></odin:gridDataCol>
		<odin:gridDataCol name="aac004"></odin:gridDataCol>
		<odin:gridDataCol name="aac006"></odin:gridDataCol>
		<odin:gridDataCol name="aac033"></odin:gridDataCol>
		<odin:gridDataCol name="aab004"></odin:gridDataCol>
		<odin:gridDataCol name="aaz289"></odin:gridDataCol>
		<odin:gridDataCol name="aae010" isLast="true"></odin:gridDataCol>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn></odin:gridRowNumColumn>
		<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="eac001" header="社保编码" width="80"></odin:gridColumn>
		<odin:gridColumn dataIndex="aae135" header="身份证" width="150"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac003" header="姓名" width="60"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac004" header="性别" width="40" editor="select"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac006" header="出生日期" width="60" hidden="true"></odin:gridColumn>
		<odin:gridColumn dataIndex="aac033" header="参保时间" width="60"></odin:gridColumn>
		<odin:gridColumn dataIndex="aab004" header="单位名称" width="160"></odin:gridColumn>
		<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="100" editor="select"></odin:gridColumn>
		<odin:gridColumn dataIndex="aae010" header="银行账号" width="160" isLast="true"></odin:gridColumn>
	</odin:gridColumnModel>
	<odin:gridJsonData>
			{
				'totalCount':0,
			 	'data':[]	
			}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:base>
</body>
</html>

