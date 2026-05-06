<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构导入</title>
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
	<script type="text/javascript" src="hospitalImport.js"></script>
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
		action="/com/insigma/siis/local/module/codingstandard/hospitalimport/SaveAction.do?method=save"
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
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

