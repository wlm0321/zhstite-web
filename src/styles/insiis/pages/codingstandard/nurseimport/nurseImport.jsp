<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保护士导入</title>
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
	<script type="text/javascript" src="nurseImport.js"></script>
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
		<odin:buttonForToolBar text="盘片导入(<u>X</u>)" handler="excuteExcel" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<odin:keyMap property="testAddKey2">
		<odin:keyMapItem key="X" alt="true" fn="excuteExcel" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<odin:form
		action="/com/insigma/siis/local/module/codingstandard/nurseimport/SaveAction.do?method=save"
		method="post">
		<odin:hidden property="grid1Data" />
		<table width="100%">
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
				style="font-size: 12px; color: blue;"><b></b><br>
			</label> <label id="ppgs11" style="font-size: 12px; color: blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<br>
			<br>
			</label></div>
		</table>

		<odin:tab id="tab" width="100%" height="500" width="780"
			tabchange="beforeTabChange">

			<odin:tabModel>
				<odin:tabItem title="导入列表" id="tab1"></odin:tabItem>
				<odin:tabItem title="导入错误列表" id="tab2" isLast="true"></odin:tabItem>
			</odin:tabModel>

			<odin:tabCont itemIndex="tab1">

				<odin:editgrid property="list" topBarId="myToolBar1" title="导入列表"
					width="780" height="350" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="check" />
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
						<odin:gridColumn header="医保护士代码" dataIndex="gae001" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="姓名" dataIndex="gae002" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="医疗机构名称" dataIndex="gae003" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="性别" dataIndex="gae004" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="证件类型" dataIndex="gae005" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="证件号码" dataIndex="gae006" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="人员状态" dataIndex="gae007" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业证书编号" dataIndex="gae008" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业医疗机构名称" dataIndex="gae009" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业类别" dataIndex="gae010" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="专业技术职务" dataIndex="gae011" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="信用等级" dataIndex="gae012" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="违规行为" dataIndex="gae013" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业状态" dataIndex="gae014" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="合同起始时间" dataIndex="gae015" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="合同截止时间" dataIndex="gae016" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="当前审核状态" dataIndex="gae017" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="入库状态" dataIndex="gae018" width="80"
							editor="text" edited="false" isLast="ture" />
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
				<odin:editgrid property="list1" topBarId="myToolBar1" width="780"
					height="350" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="error" />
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
						<odin:gridColumn header="医保护士代码" dataIndex="gae001" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="姓名" dataIndex="gae002" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="医疗机构名称" dataIndex="gae003" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="性别" dataIndex="gae004" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="证件类型" dataIndex="gae005" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="证件号码" dataIndex="gae006" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="人员状态" dataIndex="gae007" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业证书编号" dataIndex="gae008" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业医疗机构名称" dataIndex="gae009" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业类别" dataIndex="gae010" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="专业技术职务" dataIndex="gae011" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="信用等级" dataIndex="gae012" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="违规行为" dataIndex="gae013" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="执业状态" dataIndex="gae014" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="合同起始时间" dataIndex="gae015" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="合同截止时间" dataIndex="gae016" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="当前审核状态" dataIndex="gae017" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="入库状态" dataIndex="gae018" width="80"
							editor="text" edited="false" isLast="ture" />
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
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

