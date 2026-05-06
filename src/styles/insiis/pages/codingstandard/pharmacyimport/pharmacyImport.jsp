<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点药店导入</title>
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
	<script type="text/javascript" src="pharmacyImport.js"></script>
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
		action="/com/insigma/siis/local/module/codingstandard/pharmacyimport/SaveAction.do?method=save"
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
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
						<odin:gridRowNumColumn />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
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

