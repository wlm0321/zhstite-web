<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="hospitalModify.js"></script>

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
			<td><odin:groupBox title="定点医疗机构信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/hospitalmodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gaa002" label="医疗机构名称" size="15"
								required="true" />
							<odin:textEdit property="gaa003" label="统一社会信用代码" size="15" />
							<odin:textEdit property="gaa004" label="法定代表人" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa005" label="法人单位名称" size="15"
								required="true" />
							<odin:textEdit property="gaa006" label="主要负责人" size="15"
								required="true" />
							<odin:textEdit property="gaa007" label="地址" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gaa008" label="床位数" size="15" />
							<odin:textEdit property="gaa009" label="执业许可有效期限" size="15" />
							<odin:textEdit property="gaa010" label="经营性质" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa011" label="登记号" size="15" />
							<odin:textEdit property="gaa012" label="诊疗科目" size="15" />
							<odin:textEdit property="gaa013" label="地区" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa014" label="医疗机构类别" size="15"
								required="true" />
							<odin:textEdit property="gaa015" label="医保办邮箱" size="15" />
							<odin:textEdit property="gaa016" label="医院等级" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa017" label="医院等次" size="15" />
							<odin:textEdit property="gaa018" label="隶属关系" size="15" />
							<odin:textEdit property="gaa019" label="经济类型" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa020" label="银行开户名称" size="15"
								required="true" />
							<odin:textEdit property="gaa021" label="银行账号" size="15"
								required="true" />
							<odin:textEdit property="gaa022" label="开户银行" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa023" label="医保办电话" size="15"
								required="true" />
							<odin:textEdit property="gaa024" label="分管医保院领导" size="15"
								required="true" />
							<odin:textEdit property="gaa025" label="分管医保院领导电话" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa026" label="医保办负责人" size="15"
								required="true" />
							<odin:textEdit property="gaa027" label="医保办负责人电话" size="15"
								required="true" />
							<odin:textEdit property="gaa028" label="当前审核状态" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gaa029" label="入库状态" size="15"
								required="true" />
							<odin:hidden property="gaa001" />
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
			<odin:gridDataCol name="gaa001" />
			<odin:gridDataCol name="gaa002" />
			<odin:gridDataCol name="gaa003" />
			<odin:gridDataCol name="gaa004" />
			<odin:gridDataCol name="gaa005" />
			<odin:gridDataCol name="gaa006" />
			<odin:gridDataCol name="gaa007" />
			<odin:gridDataCol name="gaa008" />
			<odin:gridDataCol name="gaa009" />
			<odin:gridDataCol name="gaa010" />
			<odin:gridDataCol name="gaa011" />
			<odin:gridDataCol name="gaa012" />
			<odin:gridDataCol name="gaa013" />
			<odin:gridDataCol name="gaa014" />
			<odin:gridDataCol name="gaa015" />
			<odin:gridDataCol name="gaa016" />
			<odin:gridDataCol name="gaa017" />
			<odin:gridDataCol name="gaa018" />
			<odin:gridDataCol name="gaa019" />
			<odin:gridDataCol name="gaa020" />
			<odin:gridDataCol name="gaa021" />
			<odin:gridDataCol name="gaa022" />
			<odin:gridDataCol name="gaa023" />
			<odin:gridDataCol name="gaa024" />
			<odin:gridDataCol name="gaa025" />
			<odin:gridDataCol name="gaa026" />
			<odin:gridDataCol name="gaa027" />
			<odin:gridDataCol name="gaa028" />
			<odin:gridDataCol name="gaa029" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="医疗机构代码" dataIndex="gaa001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医疗机构名称" dataIndex="gaa002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="统一社会信用代码" dataIndex="gaa003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="法定代表人" dataIndex="gaa004" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="法人单位名称" dataIndex="gaa005" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="主要负责人" dataIndex="gaa006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地址" dataIndex="gaa007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="床位数" dataIndex="gaa008" width="80"
				editor="number" edited="false" />
			<odin:gridColumn header="执业许可有效期限" dataIndex="gaa009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="经营性质" dataIndex="gaa010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="登记号" dataIndex="gaa011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="诊疗科目" dataIndex="gaa012" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地区" dataIndex="gaa013" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医疗机构类别" dataIndex="gaa014" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医保办邮箱" dataIndex="gaa015" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医院等级" dataIndex="gaa016" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医院等次" dataIndex="gaa017" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="隶属关系" dataIndex="gaa018" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="经济类型" dataIndex="gaa019" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="银行开户名称" dataIndex="gaa020" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="银行账号" dataIndex="gaa021" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="开户银行" dataIndex="gaa022" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医保办电话" dataIndex="gaa023" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="分管医保院领导" dataIndex="gaa024" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="分管医保院领导电话" dataIndex="gaa025" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医保办负责人" dataIndex="gaa026" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医保办负责人电话" dataIndex="gaa027" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="当前审核状态" dataIndex="gaa028" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="入库状态" dataIndex="gaa029" width="80"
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

