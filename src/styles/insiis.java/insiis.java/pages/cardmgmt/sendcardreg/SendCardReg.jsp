<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="SendCardReg.js"></script>
<script type="text/javascript" src="getCardInfoByaac001Stub.js"></script>
<script type="text/javascript" src="getCardInfoByAaz001Stub.js"></script>
</head>
<body>
<odin:base>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="发卡(<u>S</u>)" handler="save"
			iconCls="iconToolBarBtnSave" isLast="true" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:form action="/com/insigma/siis/local/module/cardmgmt/sendcardreg/SaveAction.do?method=save" method="post">
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<odin:hidden property="aac001"/>
	<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
		cellspacing="1">
		<tr bgcolor="#ffffff">
			<td>
			<table>
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo"
						dispWidth="530" />
				</tr>
				<tr>
					<odin:textEdit property="eaz044" label=" 领卡人姓名" required="true"></odin:textEdit>
					<odin:textEdit property="eaz045" label="领卡人身份证" required="true"
						width="450"></odin:textEdit>
				</tr>
			</table>
			</td>
		</tr>
	</table>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:editgrid property="ab02" title="人员卡信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="780" height="470" pageSize="200">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac004" />
			<odin:gridDataCol name="eac051" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="人员ID" width="50" dataIndex="aac001"
				hidden="true" editor="text" />
			<odin:gridColumn header="姓名" width="50" dataIndex="aac003"
				edited="false" editor="text" />
			<odin:gridColumn header="身份证" width="80" dataIndex="aae135"
				edited="false" />
			<odin:gridColumn header="性别" dataIndex="aac004" width="50"
				editor="select" codeType="AAC004" />
			<odin:gridColumn header="卡号" width="80" dataIndex="eac051"
				edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	</odin:form>
</odin:base>
</body>
</html>



