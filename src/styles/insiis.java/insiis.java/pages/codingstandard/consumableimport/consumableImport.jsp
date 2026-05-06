<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保医用耗材导入</title>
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
	<script type="text/javascript" src="consumableImport.js"></script>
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
		action="/com/insigma/siis/local/module/codingstandard/consumableimport/SaveAction.do?method=save"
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
						<odin:gridDataCol name="gan001" />
						<odin:gridDataCol name="gan002" />
						<odin:gridDataCol name="gan003" />
						<odin:gridDataCol name="gan004" />
						<odin:gridDataCol name="gan005" />
						<odin:gridDataCol name="gan006" />
						<odin:gridDataCol name="gan007" />
						<odin:gridDataCol name="gan008" />
						<odin:gridDataCol name="gan009" />
						<odin:gridDataCol name="gan010" />
						<odin:gridDataCol name="gan011" />
						<odin:gridDataCol name="gan012" />
						<odin:gridDataCol name="gan013" />
						<odin:gridDataCol name="gan014" />
						<odin:gridDataCol name="gan015" />
						<odin:gridDataCol name="gan016" />
						<odin:gridDataCol name="gan017" />
						<odin:gridDataCol name="gan018" />
						<odin:gridDataCol name="gan019" />
						<odin:gridDataCol name="gan020" />
						<odin:gridDataCol name="gan021" />
						<odin:gridDataCol name="gan022" />
						<odin:gridDataCol name="gan023" />
						<odin:gridDataCol name="gan024" />
						<odin:gridDataCol name="gan025" />
						<odin:gridDataCol name="gan026" />
						<odin:gridDataCol name="gan027" />
						<odin:gridDataCol name="gan028" />
						<odin:gridDataCol name="gan029" />
						<odin:gridDataCol name="gan030" />
						<odin:gridDataCol name="gan031" />
						<odin:gridDataCol name="gan032" />
						<odin:gridDataCol name="gan033" />
						<odin:gridDataCol name="gan034" />
						<odin:gridDataCol name="gan035" />
						<odin:gridDataCol name="gan036" />
						<odin:gridDataCol name="gan037" />
						<odin:gridDataCol name="gan038" />
						<odin:gridDataCol name="gan039" />
						<odin:gridDataCol name="gan040" />
						<odin:gridDataCol name="gan041" />
						<odin:gridDataCol name="gan042" />
						<odin:gridDataCol name="gan043" />
						<odin:gridDataCol name="gan044" />
						<odin:gridDataCol name="gan045" />
						<odin:gridDataCol name="gan046" />
						<odin:gridDataCol name="gan047" />
						<odin:gridDataCol name="gan048" />
						<odin:gridDataCol name="gan049" />
						<odin:gridDataCol name="gan050" />
						<odin:gridDataCol name="gan051" />
						<odin:gridDataCol name="gan052" />
						<odin:gridDataCol name="gan053" />
						<odin:gridDataCol name="gan054" />
						<odin:gridDataCol name="gan055" />
						<odin:gridDataCol name="gan056" />
						<odin:gridDataCol name="gan057" />
						<odin:gridDataCol name="gan058" />
						<odin:gridDataCol name="gan059" />
						<odin:gridDataCol name="gan060" />
						<odin:gridDataCol name="gan061" />
						<odin:gridDataCol name="gan062" />
						<odin:gridDataCol name="gan063" />
						<odin:gridDataCol name="gan064" />
						<odin:gridDataCol name="gan065" />
						<odin:gridDataCol name="gan066" />
						<odin:gridDataCol name="gan067" />
						<odin:gridDataCol name="gan068" />
						<odin:gridDataCol name="gan069" />
						<odin:gridDataCol name="gan070" />
						<odin:gridDataCol name="gan071" isLast="ture" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
						<odin:gridColumn header="序号" dataIndex="gan001" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的产品代码" dataIndex="gan002"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的分类" dataIndex="gan003"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的二级目录" dataIndex="gan004"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的产品名称" dataIndex="gan005"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的投标企业" dataIndex="gan006"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="统一社会信用代码" dataIndex="gan007" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="企业名称" dataIndex="gan008" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家医保耗材分类编码" dataIndex="gan009" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台流水号" dataIndex="gan010" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台UDI-DI" dataIndex="gan011" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台的规格型号ID" dataIndex="gan012"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="国家平台的规格" dataIndex="gan013" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台的型号" dataIndex="gan014" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家医保医用耗材分类名称" dataIndex="gan015"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="注册备案号" dataIndex="gan016" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台的单件产品名称" dataIndex="gan017"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="是否可单独收费" dataIndex="gan018" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="是否可医保报销" dataIndex="gan019" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="收费名称" dataIndex="gan020" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan021"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan022" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan023"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan024"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan025" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan026"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan027"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan028" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan029"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan030"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan031" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan032"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan033"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan034" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan035"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan036"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan037" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan038"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan039"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan040" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan041"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan042"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan043" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan044"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan045"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan046" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan047"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan048"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan049" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan050"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan051"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan052" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan053"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan054"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan055" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan056"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan057"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan058" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan059"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan060"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan061" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan062"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan063"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan064" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan065"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan066"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan067" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan068"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan069"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan070" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan071"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan036"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan037" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan038"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan039"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan040" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan041"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan042"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan043" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan044"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan045"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan046" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan047"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan048"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan049" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan050"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan051"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan052" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan053"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan054"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan055" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan056"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan057"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan058" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan059"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan060"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan061" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan062"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan063"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan064" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan065"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan066"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan067" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan068"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan069"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan070" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan071"
							width="80" editor="text" edited="false" isLast="ture" />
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
						<odin:gridDataCol name="gan001" />
						<odin:gridDataCol name="gan002" />
						<odin:gridDataCol name="gan003" />
						<odin:gridDataCol name="gan004" />
						<odin:gridDataCol name="gan005" />
						<odin:gridDataCol name="gan006" />
						<odin:gridDataCol name="gan007" />
						<odin:gridDataCol name="gan008" />
						<odin:gridDataCol name="gan009" />
						<odin:gridDataCol name="gan010" />
						<odin:gridDataCol name="gan011" />
						<odin:gridDataCol name="gan012" />
						<odin:gridDataCol name="gan013" />
						<odin:gridDataCol name="gan014" />
						<odin:gridDataCol name="gan015" />
						<odin:gridDataCol name="gan016" />
						<odin:gridDataCol name="gan017" />
						<odin:gridDataCol name="gan018" />
						<odin:gridDataCol name="gan019" />
						<odin:gridDataCol name="gan020" />
						<odin:gridDataCol name="gan021" />
						<odin:gridDataCol name="gan022" />
						<odin:gridDataCol name="gan023" />
						<odin:gridDataCol name="gan024" />
						<odin:gridDataCol name="gan025" />
						<odin:gridDataCol name="gan026" />
						<odin:gridDataCol name="gan027" />
						<odin:gridDataCol name="gan028" />
						<odin:gridDataCol name="gan029" />
						<odin:gridDataCol name="gan030" />
						<odin:gridDataCol name="gan031" />
						<odin:gridDataCol name="gan032" />
						<odin:gridDataCol name="gan033" />
						<odin:gridDataCol name="gan034" />
						<odin:gridDataCol name="gan035" />
						<odin:gridDataCol name="gan036" />
						<odin:gridDataCol name="gan037" />
						<odin:gridDataCol name="gan038" />
						<odin:gridDataCol name="gan039" />
						<odin:gridDataCol name="gan040" />
						<odin:gridDataCol name="gan041" />
						<odin:gridDataCol name="gan042" />
						<odin:gridDataCol name="gan043" />
						<odin:gridDataCol name="gan044" />
						<odin:gridDataCol name="gan045" />
						<odin:gridDataCol name="gan046" />
						<odin:gridDataCol name="gan047" />
						<odin:gridDataCol name="gan048" />
						<odin:gridDataCol name="gan049" />
						<odin:gridDataCol name="gan050" />
						<odin:gridDataCol name="gan051" />
						<odin:gridDataCol name="gan052" />
						<odin:gridDataCol name="gan053" />
						<odin:gridDataCol name="gan054" />
						<odin:gridDataCol name="gan055" />
						<odin:gridDataCol name="gan056" />
						<odin:gridDataCol name="gan057" />
						<odin:gridDataCol name="gan058" />
						<odin:gridDataCol name="gan059" />
						<odin:gridDataCol name="gan060" />
						<odin:gridDataCol name="gan061" />
						<odin:gridDataCol name="gan062" />
						<odin:gridDataCol name="gan063" />
						<odin:gridDataCol name="gan064" />
						<odin:gridDataCol name="gan065" />
						<odin:gridDataCol name="gan066" />
						<odin:gridDataCol name="gan067" />
						<odin:gridDataCol name="gan068" />
						<odin:gridDataCol name="gan069" />
						<odin:gridDataCol name="gan070" />
						<odin:gridDataCol name="gan071" isLast="ture" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
						<odin:gridColumn header="序号" dataIndex="gan001" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的产品代码" dataIndex="gan002"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的分类" dataIndex="gan003"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的二级目录" dataIndex="gan004"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的产品名称" dataIndex="gan005"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="浙江省药械采购平台的投标企业" dataIndex="gan006"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="统一社会信用代码" dataIndex="gan007" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="企业名称" dataIndex="gan008" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家医保耗材分类编码" dataIndex="gan009" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台流水号" dataIndex="gan010" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台UDI-DI" dataIndex="gan011" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台的规格型号ID" dataIndex="gan012"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="国家平台的规格" dataIndex="gan013" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台的型号" dataIndex="gan014" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家医保医用耗材分类名称" dataIndex="gan015"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="注册备案号" dataIndex="gan016" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="国家平台的单件产品名称" dataIndex="gan017"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="是否可单独收费" dataIndex="gan018" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="是否可医保报销" dataIndex="gan019" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="收费名称" dataIndex="gan020" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan021"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan022" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan023"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan024"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan025" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan026"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan027"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan028" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan029"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan030"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan031" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan032"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan033"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan034" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan035"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan036"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan037" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan038"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan039"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan040" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan041"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan042"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan043" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan044"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan045"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan046" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan047"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan048"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan049" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan050"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan051"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan052" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan053"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan054"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan055" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan056"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan057"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan058" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan059"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan060"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan061" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan062"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan063"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan064" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan065"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan066"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan067" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan068"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan069"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan070" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan071"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan036"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan037" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan038"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan039"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan040" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan041"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan042"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan043" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan044"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan045"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan046" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan047"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan048"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan049" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan050"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan051"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan052" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan053"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan054"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan055" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan056"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan057"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan058" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan059"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan060"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan061" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan062"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan063"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan064" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan065"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan066"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan067" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan068"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算名称" dataIndex="gan069"
							width="80" editor="text" edited="false" />
						<odin:gridColumn header="现收费项目编码" dataIndex="gan070" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="现浙江省医保材料结算代码" dataIndex="gan071"
							width="80" editor="text" edited="false" isLast="ture" />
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

