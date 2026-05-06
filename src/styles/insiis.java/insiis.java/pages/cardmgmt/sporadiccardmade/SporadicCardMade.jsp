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
<script type="text/javascript" src="SporadicCardMade.js"></script>
<script type="text/javascript" src="getOrgPersonCardInfoStub.js"></script>
<script type="text/javascript" src="getPersonCardInfoStub.js"></script>
</head>
<body>
<odin:base>
	<tags:BasicExcelReadAndExp />
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="个人零星制卡(<u>S</u>)" handler="save"
			iconCls="iconToolBarBtnSave" />
		<odin:buttonForToolBar text="单位零星制卡(<u>S</u>)" handler="orgsave"
			iconCls="iconToolBarBtnSave" isLast="true" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:form action="/com/insigma/siis/local/module/cardmgmt/sporadiccardmade/SaveAction.do?method=save" method="post">
	
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
		cellspacing="1">
		<tr bgcolor="#ffffff">
			<td>
			<table>
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo"
						dispWidth="530" />
					<odin:hidden property="aac001" />
				</tr>
			</table>
			</td>
		</tr>
	</table>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:editgrid property="ab02" title="人员卡信息" width="784" height="420"
		autoFill="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac004" />
			<odin:gridDataCol name="eab001" />
			<odin:gridDataCol name="aae044" />
			<odin:gridDataCol name="eac051" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" dataIndex="check"
				gridName="ab02" width="30" dataIndex="check" editor="checkbox"
				edited="true" />
			<odin:gridColumn header="社保编码" dataIndex="eac001" width="80" />
			<odin:gridColumn header="身份证" dataIndex="aae135" width="100" />
			<odin:gridColumn header="姓名" dataIndex="aac003" width="80" />
			<odin:gridColumn header="人员ID" dataIndex="aac001" width="80"
				hidden="true" />
			<odin:gridColumn header="性别" dataIndex="aac004" width="80"
				editor="select" codeType="AAC004" />
		    <odin:gridColumn header="单位编码" dataIndex="eab001" width="80"/>
			<odin:gridColumn header="单位名称" dataIndex="aae044" width="140"/>
			<odin:gridColumn header="卡号" dataIndex="eac051" width="120"
				isLast="true" />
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



