<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>财务社保账户维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FinanceAccountMaintain.js"></script>
<script type="text/javascript" src="getFinanceAccountStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/financemgmt/financeaccountmaintain/SaveAction.do?method=save" method="post">
	<div id="btnToolBarDiv" style="height:0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="清屏" handler="deleteChange"/>
		<odin:buttonForToolBar  text="查询" handler="get"/>
		<odin:buttonForToolBar  text="新增" handler="add"/>
		<odin:buttonForToolBar isLast="true" text="保存"  handler="save"/>
	</odin:toolBar>
	<odin:groupBox title="财务社保账户维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="ead014" value="0"/>
				<odin:textEdit property="aae009" label="社保账户名称"></odin:textEdit>
				<odin:select property="ead015" label="账户类型" codeType="EAD015"></odin:select>
				<odin:select property="aae008" label="开户银行" codeType="AAE008"></odin:select>
			</tr>
			<tr>
				<odin:textEdit property="aae010" label="账号"></odin:textEdit>
				<odin:select property="ead005" label="账套编码" codeType="EAD005"></odin:select>
				<odin:textEdit property="ead004" label="科目编码"></odin:textEdit>
			</tr>
			<tr>
				<odin:textEdit property="ead006" label="科目名称"></odin:textEdit>
				<odin:select property="ead011" label="借贷方向" codeType="EAD011"></odin:select>
				<odin:select property="ead007" label="是否部门核算" codeType="EAD007"></odin:select>
			</tr>
			<tr>
				<odin:select property="ead008" label="是否项目核算" codeType="EAD008"></odin:select>
				<odin:select property="ead009" label="是否客户往来" codeType="EAD009"></odin:select>
				<odin:select property="ead010" label="是否供应商往来" codeType="EAD010"></odin:select>
			</tr>
			<tr>
				<odin:select property="ead145" label="项目核算编码" codeType="EAD145"  onfocus="filterEAD145()"></odin:select>
				<odin:select property="aae100" label="有效标记" codeType="AAE100"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="ead015" codeType="EAD015"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead005" codeType="EAD005"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead011" codeType="EAD011"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead007" codeType="EAD007"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead008" codeType="EAD008"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead009" codeType="EAD009"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead010" codeType="EAD010"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead145" codeType="EAD145"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:grid property="ad03" width="784" height="300" rowDbClick="doubleclick" title="财务社保账户信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="ead014"></odin:gridDataCol>
			<odin:gridDataCol name="aae009"></odin:gridDataCol>
			<odin:gridDataCol name="ead015"></odin:gridDataCol>
			<odin:gridDataCol name="aae008"></odin:gridDataCol>
			<odin:gridDataCol name="aae010"></odin:gridDataCol>
			<odin:gridDataCol name="ead005"></odin:gridDataCol>
			<odin:gridDataCol name="ead004"></odin:gridDataCol>
			<odin:gridDataCol name="ead006"></odin:gridDataCol>
			<odin:gridDataCol name="ead011"></odin:gridDataCol>
			<odin:gridDataCol name="ead007"></odin:gridDataCol>
			<odin:gridDataCol name="ead008"></odin:gridDataCol>
			<odin:gridDataCol name="ead009"></odin:gridDataCol>
			<odin:gridDataCol name="ead010"></odin:gridDataCol>
			<odin:gridDataCol name="ead145"></odin:gridDataCol>
			<odin:gridDataCol name="aae100" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="ead014" header="ID" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae009" header="社保账户名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead015" header="账户类型" width="30" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae008" header="开户银行" width="30" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae010" header="账号"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead005" header="账套编码" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead004" header="科目编码" width="30"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead006" header="科目名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead011" header="借贷方向" width="30" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead007" header="是否部门核算" hidden="true" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead008" header="是否项目核算" hidden="true" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead009" header="是否客户往来" hidden="true" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead010" header="是否供应商往来" hidden="true" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead145" header="项目核算编码" hidden="true" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae100" header="有效标记" width="30" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

