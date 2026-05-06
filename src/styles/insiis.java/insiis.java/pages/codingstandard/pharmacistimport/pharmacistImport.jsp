<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保药师导入</title>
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
	<script type="text/javascript" src="pharmacistImport.js"></script>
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
		action="/com/insigma/siis/local/module/codingstandard/pharmacistimport/SaveAction.do?method=save"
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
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

