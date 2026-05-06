<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>征缴筹资群体定义参数维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FundColonyParaMaintain.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/fundcolonyparamaintain/SaveAction?method=save"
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
			<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
			<odin:buttonForToolBar text="保存(<u>S</u>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:groupBox title="征缴筹资群体定义参数维护">
			<table border="0" id="myform1" align="center" width="100%"
				cellpadding="0" cellspacing="0">
				<tr>
					<odin:textEdit property="eaz093" label="参数ID" readonly="true"
						value="0"></odin:textEdit>
					<odin:textEdit property="eaz094" label="参数描述"></odin:textEdit>
				</tr>
				<tr>
					<odin:textIconEdit property="aab019_s" size="80" readonly="true"
						label="单位性质串" required="false" colspan="4" iconClick="openaab019"></odin:textIconEdit>
					<odin:hidden property="aab019" />
				</tr>
				<tr>
					<odin:textIconEdit property="aaa179_s" size="80" readonly="true"
						label="从业状态串" required="false" colspan="4" iconClick="openaaa179"></odin:textIconEdit>
					<odin:hidden property="aaa179" />
				</tr>
				<tr>
					<odin:textIconEdit property="aae140_s" size="80" readonly="true"
						label="险种编码" required="false" colspan="4" iconClick="openaae140"></odin:textIconEdit>
					<odin:hidden property="aae140" />

				</tr>
				<tr>
					<odin:select property="aaa151" label="军转干" codeType="AAA151"></odin:select>
					<odin:select property="aac050" label="人员参保变更类型" codeType="AAC050"></odin:select>
				</tr>
				<tr>
					<odin:select property="eac105" label="享受待遇状态处理方式" codeType="EAC105"></odin:select>
					<odin:select property="eac070" label="享受待遇状态" codeType="EAC070"></odin:select>

				</tr>
				<tr>

					<odin:select property="eac104" label="个人缴费状态处理方式" codeType="EAC104"
						required="true"></odin:select>
					<odin:select property="aac031" label="个人缴费状态" codeType="AAC031"
						required="true"></odin:select>
				</tr>
				<tr>
					<odin:select property="eac103" label="征缴规则ID处理方式" codeType="EAC103"
						required="true"></odin:select>
					<odin:select property="aaz289" label="征缴规则ID" codeType="AAZ289"
						required="true"></odin:select>

				</tr>
				<tr>
					<odin:select property="eac106" label="参保状态处理方式" codeType="EAC106"
						required="true"></odin:select>
					<odin:select property="aac008" label="参保状态" codeType="AAC008"
						required="true"></odin:select>

				</tr>
			</table>
		</odin:groupBox>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa179" codeType="AAA179"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa151" codeType="AAA151"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac050" codeType="AAC050"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac103" codeType="EAC103"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac104" codeType="EAC104"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac105" codeType="EAC105"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac106" codeType="EAC106"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
		<odin:editgrid property="ea06" title="征缴筹资群体定义参数" width="780"
			height="240" autoFill="false" rowDbClick="doubleclick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz093" />
				<odin:gridDataCol name="eaz094" />
				<odin:gridDataCol name="aac050" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aab019" />
				<odin:gridDataCol name="aaa179" />
				<odin:gridDataCol name="aaa151" />
				<odin:gridDataCol name="eac103" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="eac104" />
				<odin:gridDataCol name="aac031" />
				<odin:gridDataCol name="eac105" />
				<odin:gridDataCol name="eac070" />
				<odin:gridDataCol name="eac106" />
				<odin:gridDataCol name="aac008" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="参数ID" width="100"
					dataIndex="eaz093" edited="false" />
				<odin:gridColumn header="参数描述" width="100" dataIndex="eaz094"
					edited="false" />
				<odin:gridColumn header="人员参保变更类型" width="100" dataIndex="aac050"
					editor="select" codeType="AAC050" edited="false" />
				<odin:gridColumn header="险种编码串" width="100" dataIndex="aae140_s"
					codeType="AAE140" edited="false" />
				<odin:gridColumn header="险种编码串" width="100" dataIndex="aae140"
					edited="false" hidden="true" />
				<odin:gridColumn header="单位性质串" width="100" dataIndex="aab019_s"
					codeType="AAB019" edited="false" />
				<odin:gridColumn header="单位性质串" width="100" dataIndex="aab019"
					edited="false" hidden="true" />
				<odin:gridColumn header="从业状态串" width="100" dataIndex="aaa179_s"
					codeType="AAA179" edited="false" />
				<odin:gridColumn header="从业状态串" width="100" dataIndex="aaa179"
					edited="false" hidden="true" />
				<odin:gridColumn header="军转干" width="100" dataIndex="aaa151"
					codeType="AAA151" editor="select" edited="false" />
				<odin:gridColumn header="征缴规则ID处理方式" width="100" dataIndex="eac103"
					codeType="EAC103" editor="select" edited="false" />
				<odin:gridColumn header="征缴规则ID" width="100" dataIndex="aaz289"
					codeType="AAZ289" editor="select" edited="false" />
				<odin:gridColumn header="个人缴费状态处理方式" width="100" dataIndex="eac104"
					codeType="EAC104" editor="select" edited="false" />
				<odin:gridColumn header="个人缴费状态" width="100" dataIndex="aac031"
					codeType="AAC031" editor="select" edited="false" />
				<odin:gridColumn header="享受待遇状态处理方式" width="100" dataIndex="eac105"
					codeType="EAC105" editor="select" edited="false" />
				<odin:gridColumn header="享受待遇状态处理方式" width="100" dataIndex="eac070"
					codeType="EAC070" editor="select" edited="false" />
				<odin:gridColumn header="参保状态处理方式" width="100" dataIndex="eac106"
					codeType="EAC106" editor="select" edited="false" required="true" />
				<odin:gridColumn header="参保状态" width="100" dataIndex="aac008"
					codeType="AAC008" editor="select" edited="false" isLast="true" />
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



