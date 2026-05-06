<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保医师信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="physicianModify.js"></script>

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
			<td><odin:groupBox title="医保医师信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/physicianmodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gad002" label="姓名" size="15"
								required="true" />
							<odin:textEdit property="gad003" label="医疗机构名称" size="15"
								required="true" />
							<odin:textEdit property="gad004" label="性别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gad005" label="证件类型" size="15"
								required="true" />
							<odin:textEdit property="gad006" label="证件号码" size="15"
								required="true" />
							<odin:textEdit property="gad007" label="人员状态" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gad008" label="医师资格证书编码" size="15"
								required="true" />
							<odin:textEdit property="gad009" label="医师执业证书编码" size="15"
								required="true" />
							<odin:textEdit property="gad010" label="执业医疗机构名称" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gad011" label="执业类别" size="15"
								required="true" />
							<odin:textEdit property="gad012" label="执业范围" size="15"
								required="true" />
							<odin:textEdit property="gad013" label="执业级别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gad014" label="专业技术职务" size="15"
								required="true" />
							<odin:textEdit property="gad015" label="信用等级" size="15" />
							<odin:textEdit property="gad016" label="违规行为" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gad017" label="执业状态" size="15"
								required="true" />
							<odin:textEdit property="gad018" label="合同起始时间" size="15" />
							<odin:textEdit property="gad019" label="合同截止时间" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gad020" label="当前审核状态" size="15"
								required="true" />
							<odin:textEdit property="gad021" label="入库状态" size="15"
								required="true" />
							<odin:hidden property="gad001" />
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
			<odin:gridDataCol name="gad001" />
			<odin:gridDataCol name="gad002" />
			<odin:gridDataCol name="gad003" />
			<odin:gridDataCol name="gad004" />
			<odin:gridDataCol name="gad005" />
			<odin:gridDataCol name="gad006" />
			<odin:gridDataCol name="gad007" />
			<odin:gridDataCol name="gad008" />
			<odin:gridDataCol name="gad009" />
			<odin:gridDataCol name="gad010" />
			<odin:gridDataCol name="gad011" />
			<odin:gridDataCol name="gad012" />
			<odin:gridDataCol name="gad013" />
			<odin:gridDataCol name="gad014" />
			<odin:gridDataCol name="gad015" />
			<odin:gridDataCol name="gad016" />
			<odin:gridDataCol name="gad017" />
			<odin:gridDataCol name="gad018" />
			<odin:gridDataCol name="gad019" />
			<odin:gridDataCol name="gad020" />
			<odin:gridDataCol name="gad021" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="医保药师代码" dataIndex="gad001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="姓名" dataIndex="gad002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医疗机构名称" dataIndex="gad003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="性别" dataIndex="gad004" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="证件类型" dataIndex="gad005" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="证件号码" dataIndex="gad006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="人员状态" dataIndex="gad007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医师资格证书编码" dataIndex="gad008" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医师执业证书编码" dataIndex="gad009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业医疗机构名称" dataIndex="gad010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业类别" dataIndex="gad011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业范围" dataIndex="gad012" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业级别" dataIndex="gad013" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="专业技术职务" dataIndex="gad014" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="信用等级" dataIndex="gad015" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="违规行为" dataIndex="gad016" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业状态" dataIndex="gad017" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="合同起始时间" dataIndex="gad018" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="合同截止时间" dataIndex="gad019" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="当前审核状态" dataIndex="gad020" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="入库状态" dataIndex="gad021" width="80"
				editor="text" edited="false" isLast="true" />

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


