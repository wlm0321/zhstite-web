<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保药师信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="pharmacistModify.js"></script>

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
			<td><odin:groupBox title="医保药师信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/pharmacistmodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gac002" label="姓名" size="15"
								required="true" />
							<odin:textEdit property="gac003" label="医疗机构名称" size="15"
								required="true" />
							<odin:textEdit property="gac004" label="性别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gac005" label="证件类型" size="15"
								required="true" />
							<odin:textEdit property="gac006" label="证件号码" size="15"
								required="true" />
							<odin:textEdit property="gac007" label="人员状态" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gac008" label="执业地区" size="15"
								required="true" />
							<odin:textEdit property="gac009" label="执业类别" size="15"
								required="true" />
							<odin:textEdit property="gac010" label="执业范围" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gac011" label="执业单位" size="15"
								required="true" />
							<odin:textEdit property="gac012" label="注册证号" size="15"
								required="true" />
							<odin:textEdit property="gac013" label="资格证号" size="15"
								required="true" />

						</tr>
						<tr>
							<odin:textEdit property="gac014" label="注册日期" size="15"
								required="true" />
							<odin:textEdit property="gac015" label="有效期至" size="15" />
							<odin:textEdit property="gac016" label="资格证书类别" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gac017" label="信用等级" size="15" />
							<odin:textEdit property="gac018" label="违规行为" size="15" />
							<odin:textEdit property="gac019" label="执业状态" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gac020" label="合同起始时间" size="15" />
							<odin:textEdit property="gac021" label="合同截止时间" size="15" />
							<odin:textEdit property="gac022" label="当前审核状态" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gac023" label="入库状态" size="15"
								required="true" />
							<odin:hidden property="gac001" />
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
			<odin:gridDataCol name="gac001" />
			<odin:gridDataCol name="gac002" />
			<odin:gridDataCol name="gac003" />
			<odin:gridDataCol name="gac004" />
			<odin:gridDataCol name="gac005" />
			<odin:gridDataCol name="gac006" />
			<odin:gridDataCol name="gac007" />
			<odin:gridDataCol name="gac008" />
			<odin:gridDataCol name="gac009" />
			<odin:gridDataCol name="gac010" />
			<odin:gridDataCol name="gac011" />
			<odin:gridDataCol name="gac012" />
			<odin:gridDataCol name="gac013" />
			<odin:gridDataCol name="gac014" />
			<odin:gridDataCol name="gac015" />
			<odin:gridDataCol name="gac016" />
			<odin:gridDataCol name="gac017" />
			<odin:gridDataCol name="gac018" />
			<odin:gridDataCol name="gac019" />
			<odin:gridDataCol name="gac020" />
			<odin:gridDataCol name="gac021" />
			<odin:gridDataCol name="gac022" />
			<odin:gridDataCol name="gac023" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="医保药师代码" dataIndex="gac001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="姓名" dataIndex="gac002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医疗机构名称" dataIndex="gac003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="性别" dataIndex="gac004" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="证件类型" dataIndex="gac005" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="证件号码" dataIndex="gac006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="人员状态" dataIndex="gac007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业地区" dataIndex="gac008" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业类别" dataIndex="gac009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业范围" dataIndex="gac010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业单位" dataIndex="gac011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="注册证号" dataIndex="gac012" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="资格证号" dataIndex="gac013" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="注册日期" dataIndex="gac014" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="有效期至" dataIndex="gac015" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="资格证书类别" dataIndex="gac016" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="信用等级" dataIndex="gac017" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="违规行为" dataIndex="gac018" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="执业状态" dataIndex="gac019" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="合同起始时间" dataIndex="gac020" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="合同截止时间" dataIndex="gac021" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="当前审核状态" dataIndex="gac022" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="入库状态" dataIndex="gac023" width="80"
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


