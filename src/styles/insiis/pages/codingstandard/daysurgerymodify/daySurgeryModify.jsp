<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保日间手术病种信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<script type="text/javascript" src="daySurgeryModify.js"></script>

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
			<td><odin:groupBox title="医保日间手术病种信息">

				<odin:form
					action="/com/insigma/siis/local/module/codingstandard/daysurgerymodify/SaveAction.do?method=save"
					method="post">

					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="gag001" label="ID" size="15"
								required="true" />
							<odin:textEdit property="gag002" label="国家病种代码" size="15"
								required="true" />
							<odin:textEdit property="gag003" label="国家病种名称" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gag004" label="映射后病种代码（医保版ICD-10）"
								size="15" required="true" />
							<odin:textEdit property="gag005" label="映射后病种名称（医保版ICD-10）"
								size="15" required="true" />
							<odin:textEdit property="gag006" label="国家手术代码" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gag007" label="国家手术名称" size="15" />
							<odin:textEdit property="gag008" label="映射后病种代码（医保版ICD-9-CM3）"
								size="15" required="true" />
							<odin:textEdit property="gag009" label="映射后病种名称（医保版ICD-9-CM3）"
								size="15" required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gag010" label="地方病种代码" size="15"
								required="true" />
							<odin:textEdit property="gag011" label="地方病种名称" size="15"
								required="true" />
							<odin:textEdit property="gag012" label="地方手术代码" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gag013" label="地方手术名称" size="15"
								required="true" />
							<odin:textEdit property="gag014" label="覆盖范围" size="15"
								required="true" />
							<odin:textEdit property="gag015" label="生效日期" size="15"
								required="true" />
						</tr>
						<tr>
							<odin:textEdit property="gag016" label="失效日期" size="15" />
							<odin:textEdit property="gag017" label="是否有效" size="15"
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
			<odin:gridDataCol name="gag001" />
			<odin:gridDataCol name="gag002" />
			<odin:gridDataCol name="gag003" />
			<odin:gridDataCol name="gag004" />
			<odin:gridDataCol name="gag005" />
			<odin:gridDataCol name="gag006" />
			<odin:gridDataCol name="gag007" />
			<odin:gridDataCol name="gag008" />
			<odin:gridDataCol name="gag009" />
			<odin:gridDataCol name="gag010" />
			<odin:gridDataCol name="gag011" />
			<odin:gridDataCol name="gag012" />
			<odin:gridDataCol name="gag013" />
			<odin:gridDataCol name="gag014" />
			<odin:gridDataCol name="gag015" />
			<odin:gridDataCol name="gag016" />
			<odin:gridDataCol name="gag017" isLast="ture" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="ID" dataIndex="gag001" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家病种代码" dataIndex="gag002" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家病种名称" dataIndex="gag003" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="映射后病种代码（医保版ICD-10）" dataIndex="gag004"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="映射后病种名称（医保版ICD-10）" dataIndex="gag005"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="国家手术代码" dataIndex="gag006" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="国家手术名称" dataIndex="gag007" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="映射后病种代码（医保版ICD-9-CM3）" dataIndex="gag008"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="映射后病种名称（医保版ICD-9-CM3）" dataIndex="gag009"
				width="80" editor="text" edited="false" />
			<odin:gridColumn header="地方病种代码" dataIndex="gag010" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方病种名称" dataIndex="gag011" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方手术代码" dataIndex="gag012" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="地方手术名称" dataIndex="gag013" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="覆盖范围" dataIndex="gag014" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="生效日期" dataIndex="gag015" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="失效日期" dataIndex="gag016" width="80"
				editor="text" edited="false" />
			<odin:gridColumn header="是否有效" dataIndex="gag017" width="80"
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

