<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保护士信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="nurseModify.js"></script>

	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="查询" handler="query" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:hidden property="saveData" />
	<table width="98%" align="center">
		<tr>
			<td><odin:groupBox title="医保护士信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/nursemodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gae002" label="姓名" size="15"
								required="true" />
							<odin:textEdit property="gae003" label="医疗机构名称" size="15"
								required="true" />
							<odin:textEdit property="gae004" label="性别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gae005" label="证件类型" size="15"
								required="true" />
							<odin:textEdit property="gae006" label="证件号码" size="15"
								required="true" />
							<odin:textEdit property="gae007" label="人员状态" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gae008" label="执业证书编号" size="15"
								required="true" />
							<odin:textEdit property="gae009" label="执业医疗机构名称" size="15"
								required="true" />
							<odin:textEdit property="gae010" label="执业类别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gae011" label="专业技术职务" size="15"
								required="true" />
							<odin:textEdit property="gae012" label="信用等级" size="15" />
							<odin:textEdit property="gae013" label="违规行为" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gae014" label="执业状态" size="15"
								required="true" />
							<odin:textEdit property="gae015" label="合同起始时间" size="15" />
							<odin:textEdit property="gae016" label="合同截止时间" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gae017" label="当前审核状态" size="15"
								required="true" />
							<odin:textEdit property="gae018" label="入库状态" size="15" />
							<odin:hidden property="gae001" />
						</tr>

					</table>
				</odin:form>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="list" width="790" height="400"
		autoFill="false" rowDbClick="doDbClick" sm="row" title=""
		url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gae001" />
			<odin:gridDataCol name="gae002" />
			<odin:gridDataCol name="gae003" />
			<odin:gridDataCol name="gae004" />
			<odin:gridDataCol name="gae005" />
			<odin:gridDataCol name="gae006" />
			<odin:gridDataCol name="gae007" />
			<odin:gridDataCol name="gae008" />
			<odin:gridDataCol name="gae009" />
			<odin:gridDataCol name="gae010" />
			<odin:gridDataCol name="gae011" />
			<odin:gridDataCol name="gae012" />
			<odin:gridDataCol name="gae013" />
			<odin:gridDataCol name="gae014" />
			<odin:gridDataCol name="gae015" />
			<odin:gridDataCol name="gae016" />
			<odin:gridDataCol name="gae017" />
			<odin:gridDataCol name="gae018" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="医保护士代码" width="80" dataIndex="gae001"
				editor="text" edited="false" />
			<odin:gridColumn header="姓名" width="80" dataIndex="gae002"
				editor="text" edited="false" />
			<odin:gridColumn header="医疗机构名称" width="100" dataIndex="gae003"
				editor="text" edited="false" />
			<odin:gridColumn header="性别" width="100" dataIndex="gae004"
				editor="text" edited="false" />
			<odin:gridColumn header="证件类型" width="100" dataIndex="gae005"
				editor="text" edited="false" />
			<odin:gridColumn header="证件号码" width="100" dataIndex="gae006"
				editor="text" edited="false" />
			<odin:gridColumn header="人员状态" width="100" dataIndex="gae007"
				editor="text" edited="false" />
			<odin:gridColumn header="执业证书编号" width="100" dataIndex="gae008"
				editor="text" edited="false" />
			<odin:gridColumn header="执业医疗机构名称" width="100" dataIndex="gae009"
				editor="text" edited="false" />
			<odin:gridColumn header="执业类别" width="100" dataIndex="gae010"
				editor="text" edited="false" />
			<odin:gridColumn header="专业技术职务" width="100" dataIndex="gae011"
				editor="text" edited="false" />
			<odin:gridColumn header="信用等级" width="100" dataIndex="gae012"
				editor="text" edited="false" />
			<odin:gridColumn header="违规行为" width="100" dataIndex="gae013"
				editor="text" edited="false" />
			<odin:gridColumn header="执业状态" width="100" dataIndex="gae014"
				editor="text" edited="false" />
			<odin:gridColumn header="合同起始时间" width="100" dataIndex="gae015"
				editor="number" edited="false" />
			<odin:gridColumn header="合同截止时间" width="100" dataIndex="gae016"
				editor="text" edited="false" />
			<odin:gridColumn header="当前审核状态" width="100" dataIndex="gae017"
				editor="text" edited="false" />
			<odin:gridColumn header="入库状态" width="100" dataIndex="gae018"
				editor="text" edited="false" isLast="ture" />

		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:gridWithPagingTool>

</odin:base>
</body>
</html>
<tags:SysParam />

