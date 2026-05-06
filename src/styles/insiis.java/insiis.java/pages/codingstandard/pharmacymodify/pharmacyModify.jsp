<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点药店信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="pharmacyModify.js"></script>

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
			<td><odin:groupBox title="定点药店信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/pharmacymodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gab002" label="零售药店名称" size="15"
								required="true" />
							<odin:textEdit property="gab003" label="统一社会信用代码" size="15"
								required="true" />
							<odin:textEdit property="gab004" label="法定代表人" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gab005" label="注册资本" size="15"
								required="true" />
							<odin:textEdit property="gab006" label="法定代表人证件类型" size="15"
								required="true" />
							<odin:textEdit property="gab007" label="法定代表人证件号" size="15" />
						</tr>
						<tr>
							<odin:textEdit property="gab008" label="住所" size="15"
								required="true" />
							<odin:textEdit property="gab009" label="药品经营许可证号" size="15"
								required="true" />
							<odin:textEdit property="gab010" label="经营方式" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gab011" label="发证日期" size="15"
								required="true" />
							<odin:textEdit property="gab012" label="有效期至" size="15"
								required="true" />
							<odin:textEdit property="gab013" label="经营范围" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gab014" label="企业负责人" size="15"
								required="true" />
							<odin:textEdit property="gab015" label="企业负责人联系方式" size="15"
								required="true" />
							<odin:textEdit property="gab016" label="经营状态" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gab017" label="地区" size="15"
								required="true" />
							<odin:textEdit property="gab018" label="开户银行" size="15" />
							<odin:textEdit property="gab019" label="银行开户名称" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gab020" label="银行账号" size="15"
								required="true" />
							<odin:textEdit property="gab021" label="医保联系人" size="15"
								required="true" />
							<odin:textEdit property="gab022" label="医保联系人电话" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gab023" label="邮箱" size="15" />
							<odin:textEdit property="gab024" label="当前审核状态" size="15"
								required="true" />
							<odin:textEdit property="gab025" label="入库状态" size="15"
								required="true" />
						</tr>
						<odin:hidden property="gab001" />

					</table>
				</odin:form>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="list" width="790" height="400"
		autoFill="false" rowDbClick="doDbClick" sm="row" title=""
		url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="gab001" />
			<odin:gridDataCol name="gab002" />
			<odin:gridDataCol name="gab003" />
			<odin:gridDataCol name="gab004" />
			<odin:gridDataCol name="gab005" />
			<odin:gridDataCol name="gab006" />
			<odin:gridDataCol name="gab007" />
			<odin:gridDataCol name="gab008" />
			<odin:gridDataCol name="gab009" />
			<odin:gridDataCol name="gab010" />
			<odin:gridDataCol name="gab011" />
			<odin:gridDataCol name="gab012" />
			<odin:gridDataCol name="gab013" />
			<odin:gridDataCol name="gab014" />
			<odin:gridDataCol name="gab015" />
			<odin:gridDataCol name="gab016" />
			<odin:gridDataCol name="gab017" />
			<odin:gridDataCol name="gab018" />
			<odin:gridDataCol name="gab019" />
			<odin:gridDataCol name="gab020" />
			<odin:gridDataCol name="gab021" />
			<odin:gridDataCol name="gab022" />
			<odin:gridDataCol name="gab023" />
			<odin:gridDataCol name="gab024" />
			<odin:gridDataCol name="gab025" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="零售药店代码" dataIndex="gab001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="零售药店名称" dataIndex="gab002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="统一社会信用代码" dataIndex="gab003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="法定代表人" dataIndex="gab004" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="注册资本" dataIndex="gab005" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="法定代表人证件类型" dataIndex="gab006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="法定代表人证件号" dataIndex="gab007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="住所" dataIndex="gab008" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="药品经营许可证号" dataIndex="gab009" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="经营方式" dataIndex="gab010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="发证日期" dataIndex="gab011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="有效期至" dataIndex="gab012" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="经营范围" dataIndex="gab013" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="企业负责人" dataIndex="gab014" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="企业负责人联系方式" dataIndex="gab015" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="经营状态" dataIndex="gab016" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地区" dataIndex="gab017" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="开户银行" dataIndex="gab018" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="银行开户名称" dataIndex="gab019" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="银行账号" dataIndex="gab020" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医保联系人" dataIndex="gab021" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="医保联系人电话" dataIndex="gab022" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="邮箱" dataIndex="gab023" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="当前审核状态" dataIndex="gab024" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="入库状态" dataIndex="gab025" width="80"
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

