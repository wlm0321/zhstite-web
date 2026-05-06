<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>GB05</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="workerModify.js"></script>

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
			<td><odin:groupBox title="医保系统工作人员信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/workermodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gaf001" label="单位名称" size="15"
								required="true" />
							<odin:textEdit property="gaf002" label="人员编码" size="15"
								required="true" />
							<odin:textEdit property="gaf003" label="姓名" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaf004" label="证件类型" size="15"
								required="true" />
							<odin:textEdit property="gaf005" label="证件号码" size="15"
								required="true" />
							<odin:textEdit property="gaf006" label="性别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaf007" label="民族" size="15" />
							<odin:textEdit property="gaf008" label="政治面貌" size="15"
								required="true" />
							<odin:textEdit property="gaf009" label="学历" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaf010" label="专业" size="15"
								required="true" />
							<odin:textEdit property="gaf011" label="部门" size="15" />
							<odin:textEdit property="gaf012" label="职务" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gaf013" label="职务职级" size="15" />
							<odin:textEdit property="gaf014" label="职称" size="15" />
							<odin:textEdit property="gaf015" label="人员状态" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gaf016" label="当前审核状态" size="15"
								required="true" />
							<odin:textEdit property="gaf017" label="入库状态" size="15"
								required="true" />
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
			<odin:gridDataCol name="gaf001" />
			<odin:gridDataCol name="gaf002" />
			<odin:gridDataCol name="gaf003" />
			<odin:gridDataCol name="gaf004" />
			<odin:gridDataCol name="gaf005" />
			<odin:gridDataCol name="gaf006" />
			<odin:gridDataCol name="gaf007" />
			<odin:gridDataCol name="gaf008" />
			<odin:gridDataCol name="gaf009" />
			<odin:gridDataCol name="gaf010" />
			<odin:gridDataCol name="gaf011" />
			<odin:gridDataCol name="gaf012" />
			<odin:gridDataCol name="gaf013" />
			<odin:gridDataCol name="gaf014" />
			<odin:gridDataCol name="gaf015" />
			<odin:gridDataCol name="gaf016" />
			<odin:gridDataCol name="gaf017" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="单位名称" width="80" dataIndex="gaf001"
				editor="text" edited="false" />
			<odin:gridColumn header="人员编码" width="80" dataIndex="gaf002"
				editor="text" edited="false" />
			<odin:gridColumn header="姓名" width="100" dataIndex="gaf003"
				editor="text" edited="false" />
			<odin:gridColumn header="证件类型" width="100" dataIndex="gaf004"
				editor="text" edited="false" />
			<odin:gridColumn header="证件号码" width="100" dataIndex="gaf005"
				editor="text" edited="false" />
			<odin:gridColumn header="性别" width="100" dataIndex="gaf006"
				editor="text" edited="false" />
			<odin:gridColumn header="民族" width="100" dataIndex="gaf007"
				editor="text" edited="false" />
			<odin:gridColumn header="政治面貌" width="100" dataIndex="gaf008"
				editor="text" edited="false" />
			<odin:gridColumn header="学历" width="100" dataIndex="gaf009"
				editor="text" edited="false" />
			<odin:gridColumn header="专业" width="100" dataIndex="gaf010"
				editor="text" edited="false" />
			<odin:gridColumn header="部门" width="100" dataIndex="gaf011"
				editor="text" edited="false" />
			<odin:gridColumn header="职务" width="100" dataIndex="gaf012"
				editor="text" edited="false" />
			<odin:gridColumn header="职务职级" width="100" dataIndex="gaf013"
				editor="text" edited="false" />
			<odin:gridColumn header="职称" width="100" dataIndex="gaf014"
				editor="text" edited="false" />
			<odin:gridColumn header="人员状态" width="100" dataIndex="gaf015"
				editor="text" edited="false" />
			<odin:gridColumn header="当前审核状态" width="100" dataIndex="gaf016"
				editor="text" edited="false" />
			<odin:gridColumn header="入库状态" width="100" dataIndex="gaf017"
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

