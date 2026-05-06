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
<script type="text/javascript" src="BlackListParaMaintain.js"></script>
<script type="text/javascript" src="getBlackListInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form
		action="/com/insigma/siis/local/module/insuredmgmt/blacklistparamaintain/SaveAction.do?method=save"
		method="post">
	<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
    </table>
    <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="search" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
		<odin:buttonForToolBar text="保存(<u>S</u>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="黑名单处理规则参数维护">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="eaz087" label="规则参数ID" value="0" readonly="true"></odin:textEdit>
				<odin:select property="aaa121" label="业务类型" codeType="AAA121"></odin:select>
				<odin:select property="aac050" label="变更类型" codeType="AAC050"></odin:select>
			</tr>
			<tr>
				<odin:textEdit property="eaz086" label="处理顺序号" value="1"></odin:textEdit>
				<odin:select property="eaz025" label="黑名单类型" codeType="EAZ025"></odin:select>
				<odin:select property="eaz028" label="处理类型" codeType="EAZ028"></odin:select>
			</tr>
			<tr>
				<odin:select property="eaz084" label="开始时间类型" codeType="EAZ084"></odin:select>
				<odin:select property="eaz085" label="结束时间类型" codeType="EAZ085"></odin:select>
				<odin:select property="eaz026" label="黑名单状态类型" codeType="EAZ026" value="1"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac050" codeType="AAC050"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz025" codeType="EAZ025"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz028" codeType="EAZ028"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz084" codeType="EAZ084"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz085" codeType="EAZ085"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz026" codeType="EAZ026"></odin:gridSelectColJs>
	<odin:editgrid property="aa08" title="黑名单处理规则参数" width="780"
		height="385" autoFill="false" rowDbClick="doubleclick">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="eaz087" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="aac050" />
			<odin:gridDataCol name="eaz086" />
			<odin:gridDataCol name="eaz025" />
			<odin:gridDataCol name="eaz028" />
			<odin:gridDataCol name="eaz084" />
			<odin:gridDataCol name="eaz085" />
			<odin:gridDataCol name="eaz026" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="规则参数ID" width="85"
				dataIndex="eaz087" edited="false" />
			<odin:gridColumn header="业务类型" width="85" dataIndex="aaa121"
				codeType="AAA121" editor="select" edited="false" />
			<odin:gridColumn header="变更类型" width="85" dataIndex="aac050"
				codeType="AAC050" editor="select" edited="false" />
			<odin:gridColumn header="处理顺序号" width="85" dataIndex="eaz086"
				edited="false" />
			<odin:gridColumn header="黑名单类型" width="85" dataIndex="eaz025"
				codeType="EAZ025" editor="select" edited="false" />
			<odin:gridColumn header="处理类型" width="85" dataIndex="eaz028"
				codeType="EAZ028" editor="select" edited="false" />
			<odin:gridColumn header="开始时间类型" width="85" dataIndex="eaz084"
				codeType="EAZ084" editor="select" edited="false" />
			<odin:gridColumn header="结束时间类型" width="85" dataIndex="eaz085"
				codeType="EAZ085" editor="select" edited="false" />
			<odin:gridColumn header="黑名单状态类型" width="85" dataIndex="eaz026"
				codeType="EAZ026" editor="select" edited="false" isLast="true" />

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



