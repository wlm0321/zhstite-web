<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保日间手术病种导入</title>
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
	<script type="text/javascript" src="daySurgeryImport.js"></script>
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
		action="/com/insigma/siis/local/module/codingstandard/daysurgeryimport/SaveAction.do?method=save"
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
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

