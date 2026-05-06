<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工会互助人员导入</title>
<odin:head />
<tags:BasicExcelReadAndExp />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
	<script type="text/javascript" src="PersonImport.js"></script>
	<script type="text/javascript" src="checkStub.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="下载模板(<u>X</u>)" handler="otpExcel"
			iconCls="iconToolBarBtnExcel" />
		<odin:buttonForToolBar text="盘片导入(<u>X</u>)" handler="excuteExcel" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<odin:keyMap property="testAddKey2">
		<odin:keyMapItem key="X" alt="true" fn="excuteExcel" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<odin:form
		action="/com/insigma/siis/local/module/unionrescue/personimport/SaveAction.do?method=save"
		method="post">
		<odin:hidden property="grid1Data" />
		<table width="100%">
			<tr>
				<td><odin:groupBox title="基础信息">
					<table border="0" id="org" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:numberEdit property="aae001" label="年度" maxlength="4"
								onchange="aae001Change()" required="true" />
							<odin:select property="aab301" label="区" codeType="AAB301"
								filter="aaa102 in('330400', '330402', '330411', '330403')" required="true" />
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>

			<tr valign="top">
				<td><odin:groupBox title="盘片导入">
					<table border="0" id="yw2" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<td><odin:panel title="盘片格式和代码查询" property="panel0"
								contentEl="div0" collapsible="true" collapsed="false"
								frame="true" /></td>
						</tr>
						<tr>
							<td><label id="fileTitle"
								style="font-size: 12px; color: black;"><b>文件路径:</b></label> <input
								type="file" id="upfile" name="upfile" size="70"
								onchange="excuteExcel()" /></td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>

			<div id="div0"><label id="ppgs1"
				style="font-size: 12px; color: blue;"><b>盘片格式:</b><br>
			</label> <label id="ppgs11" style="font-size: 12px; color: blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<序号>
			<姓名> <证件号码> <工作单位> <备注><br>
			<br>
			</label></div>
		</table>

		<odin:tab id="tab" width="100%" height="500" width="780"
			tabchange="beforeTabChange">

			<odin:tabModel>
				<odin:tabItem title="导入人员列表" id="tab1"></odin:tabItem>
				<odin:tabItem title="导入人员错误列表" id="tab2" isLast="true"></odin:tabItem>
			</odin:tabModel>

			<odin:tabCont itemIndex="tab1">

				<odin:gridSelectColJs name="eab019" codeType="EAB019"></odin:gridSelectColJs>
				<odin:editgrid property="list" topBarId="myToolBar1" title="导入人员列表"
					width="780" height="350" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="num" />
						<odin:gridDataCol name="aac001" />
						<odin:gridDataCol name="check" />
						<odin:gridDataCol name="error" />
						<odin:gridDataCol name="aac003" />
						<odin:gridDataCol name="aae135" />
						<odin:gridDataCol name="aab004" />
						<odin:gridDataCol name="aae013" isLast="true" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
						<odin:gridColumn header="序号" dataIndex="num" editor="number"
							width="45" />
						<odin:gridColumn header="人员ID" dataIndex="aac001" editor="number"
							width="80" edited="false" hidden="true" />
						<odin:gridColumn header="error" dataIndex="error" editor="text"
							width="40" hidden="true" />
						<odin:gridColumn header="姓名" dataIndex="aac003" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="证件号码" dataIndex="aae135" width="135"
							editor="text" edited="false" />
						<odin:gridColumn header="工作单位" dataIndex="aab004" width="100"
							editor="text" edited="false" />
						<odin:gridColumn header="备注" dataIndex="aae013" isLast="true"
							editor="text" width="100" edited="false" />
					</odin:gridColumnModel>
					<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>
				</odin:editgrid>
			</odin:tabCont>

			<odin:tabCont itemIndex="tab2">
				<odin:toolBar property="myToolBar1">
					<odin:separator />
					<odin:fill></odin:fill>
					<odin:separator />
					<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"
						isLast="true"></odin:buttonForToolBar>
				</odin:toolBar>
				<odin:gridSelectColJs name="eab019" codeType="EAB019"></odin:gridSelectColJs>
				<odin:editgrid property="list1" topBarId="myToolBar1" width="780"
					height="350" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="num" />
						<odin:gridDataCol name="error" />
						<odin:gridDataCol name="aac001" />
						<odin:gridDataCol name="check" />
						<odin:gridDataCol name="aac003" />
						<odin:gridDataCol name="aae135" />
						<odin:gridDataCol name="aab004" />
						<odin:gridDataCol name="aae013" isLast="true" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="序号" dataIndex="num" editor="number"
							width="45" />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
						<odin:gridColumn header="人员ID" dataIndex="aac001" width="80"
							editor="number" edited="false" hidden="true" />
						<odin:gridColumn header="checkall" dataIndex="check" width="40"
							editor="checkbox" hidden="true" />
						<odin:gridColumn header="姓名" dataIndex="aac003" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="证件号码" dataIndex="aae135" width="135"
							editor="text" edited="false" />
						<odin:gridColumn header="工作单位" dataIndex="aab004" width="100"
							editor="text" edited="false" />
						<odin:gridColumn header="备注" dataIndex="aae013" width="100"
							editor="text" isLast="true" edited="false" />
					</odin:gridColumnModel>
					<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>
				</odin:editgrid>
			</odin:tabCont>

		</odin:tab>

		<iframe id="downloadURL" height="0" width="0" src=""></iframe>
	</odin:form>
	<script>
	Ext.onReady(function(){
		var date =SysParam.sysdate;
		document.all.aae001.value=date.format('Y')+1;
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

