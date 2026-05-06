<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新冠费用导入</title>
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
	<script type="text/javascript" src="covid19PaymentImport.js"></script>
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
		action="/com/insigma/siis/local/module/medicalmgmt/covid19paymentimport/SaveAction.do?method=save"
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
				</odin:groupBox>
			</td>
			</tr>
		<div id="div0"><label id="ppgs1" style="font-size: 12px; color: blue;"><b></b><br>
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
						<odin:gridDataCol name="error" />
						<odin:gridDataCol name="num" />
						<odin:gridDataCol name="aae002" />
						<odin:gridDataCol name="aab303" />
						<odin:gridDataCol name="aab302" />
						<odin:gridDataCol name="aab300" />
						<odin:gridDataCol name="aab301" />
						<odin:gridDataCol name="aaz107" />
						<odin:gridDataCol name="aaz108" />
						<odin:gridDataCol name="aae004" />
						<odin:gridDataCol name="aka101" />
						<odin:gridDataCol name="aab301" />
						<odin:gridDataCol name="aka130" />
						<odin:gridDataCol name="aaz216" />
						<odin:gridDataCol name="ake010" />
						<odin:gridDataCol name="aac003" />
						<odin:gridDataCol name="aaa029" />
						<odin:gridDataCol name="aae135" />
						<odin:gridDataCol name="aac002" />
						<odin:gridDataCol name="aac004" />
						<odin:gridDataCol name="aae005" />
						<odin:gridDataCol name="aab304" />
						<odin:gridDataCol name="akc191" />
						<odin:gridDataCol name="ekc005" />
						<odin:gridDataCol name="akc196" />
						<odin:gridDataCol name="ekc006" />
						<odin:gridDataCol name="akc197" />
						<odin:gridDataCol name="ekc007" />
						<odin:gridDataCol name="akc198" />
						<odin:gridDataCol name="ekz013" />
						<odin:gridDataCol name="eke130" />
						<odin:gridDataCol name="eke131" />
						<odin:gridDataCol name="akc264" />
						<odin:gridDataCol name="akc253" />
						<odin:gridDataCol name="eke060" />
						<odin:gridDataCol name="akb081" />
						<odin:gridDataCol name="elc007" />
						<odin:gridDataCol name="ake039" />
						<odin:gridDataCol name="ake029" />
						<odin:gridDataCol name="eke045" />
						<odin:gridDataCol name="akb067" />
						<odin:gridDataCol name="akb068" />
						<odin:gridDataCol name="aae013" isLast="true" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" dataIndex="check"
							editor="checkbox" width="30" edited="false" hidden="true" />
						<odin:gridColumn header="error" dataIndex="error" editor="text"
							width="40" hidden="true" />
						<odin:gridColumn header="序号" dataIndex="num" width="45" 
							editor="number" edited="false"/>
						<odin:gridColumn header="清算期别" dataIndex="aae002" width="80" 
							editor="text" edited="false" />
						<odin:gridColumn header="就医省" dataIndex="aab303" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="就医地" dataIndex="aab302" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="参保省" dataIndex="aab300" width="60"
							editor="text" edited="false" />
					    <odin:gridColumn header="参保地" dataIndex="aab301" width="60"
							editor="text" edited="false" />
					    <odin:gridColumn header="医疗机构本地代码" dataIndex="aaz107" width="100"
					    	editor="number" edited="false" />
						<odin:gridColumn header="医疗机构异地代码" dataIndex="aaz108" width="100"
					    	editor="number" edited="false" />
						<odin:gridColumn header="医疗机构名称" dataIndex="aae044" width="100"
							editor="text" edited="false" />
						<odin:gridColumn header="医院等级" dataIndex="aka101" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="医疗类别" dataIndex="akb023" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="结算信息id" dataIndex="aaz216" width="80"
					    	editor="number" edited="false" />
						<odin:gridColumn header="结算日期" dataIndex="ake010" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="患者姓名" dataIndex="aac003" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="证件号码" dataIndex="aaa029" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="年龄" dataIndex="aac002" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="性别" dataIndex="aac004" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="联系方式" dataIndex="aae005" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="就医地点" dataIndex="aab304" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="诊断类型" dataIndex="akc191" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院主诊断" dataIndex="ekc005" width="100"
							editor="text" edited="false" />
						<odin:gridColumn header="出院主诊断编码" dataIndex="akc196" width="100"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断1" dataIndex="ekc006" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断编码1" dataIndex="akc197" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断2" dataIndex="ekc007" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断编码2" dataIndex="akc198" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="离院方式" dataIndex="ekz013" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="险种" dataIndex="aae140" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="入院日期" dataIndex="eke130" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="出院日期" dataIndex="eke131" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="总医疗费用" dataIndex="akc264" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="非医疗费用" dataIndex="akc253" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="不合理费用" dataIndex="eke060" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="核准总医疗费用" dataIndex="akb081" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="医保支付总额" dataIndex="elc007" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="职工居民医保支付金额" dataIndex="ake039" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="补充保险支付金额" dataIndex="ake029" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="医疗救助金额" dataIndex="eke045" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="个人负担金额" dataIndex="akb067" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="地方财政补助金额" dataIndex="akb068" width="60"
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
						<odin:gridDataCol name="check" />
						<odin:gridDataCol name="error" />
						<odin:gridDataCol name="num" />
						<odin:gridDataCol name="aae002" />
						<odin:gridDataCol name="aab303" />
						<odin:gridDataCol name="aab302" />
						<odin:gridDataCol name="aab300" />
						<odin:gridDataCol name="aab301" />
						<odin:gridDataCol name="aaz107" />
						<odin:gridDataCol name="aaz108" />
						<odin:gridDataCol name="aae004" />
						<odin:gridDataCol name="aka101" />
						<odin:gridDataCol name="aab301" />
						<odin:gridDataCol name="aka130" />
						<odin:gridDataCol name="aaz216" />
						<odin:gridDataCol name="ake010" />
						<odin:gridDataCol name="aac003" />
						<odin:gridDataCol name="aaa029" />
						<odin:gridDataCol name="aae135" />
						<odin:gridDataCol name="aac002" />
						<odin:gridDataCol name="aac004" />
						<odin:gridDataCol name="aae005" />
						<odin:gridDataCol name="aab304" />
						<odin:gridDataCol name="akc191" />
						<odin:gridDataCol name="ekc005" />
						<odin:gridDataCol name="akc196" />
						<odin:gridDataCol name="ekc006" />
						<odin:gridDataCol name="akc197" />
						<odin:gridDataCol name="ekc007" />
						<odin:gridDataCol name="akc198" />
						<odin:gridDataCol name="ekz013" />
						<odin:gridDataCol name="eke130" />
						<odin:gridDataCol name="eke131" />
						<odin:gridDataCol name="akc264" />
						<odin:gridDataCol name="akc253" />
						<odin:gridDataCol name="eke060" />
						<odin:gridDataCol name="akb081" />
						<odin:gridDataCol name="elc007" />
						<odin:gridDataCol name="ake039" />
						<odin:gridDataCol name="ake029" />
						<odin:gridDataCol name="eke045" />
						<odin:gridDataCol name="akb067" />
						<odin:gridDataCol name="akb068" />
						<odin:gridDataCol name="aae013" isLast="true" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="checkall" dataIndex="check" width="40"
							editor="checkbox" hidden="true" />
						<odin:gridColumn header="错误信息" dataIndex="error" width="250"
							editor="text" edited="false" />
						<odin:gridColumn header="序号" dataIndex="num" width="45" 
							editor="number" edited="false"/>
						<odin:gridColumn header="清算期别" dataIndex="aae002" width="80" 
							editor="text" edited="false" />
						<odin:gridColumn header="就医省" dataIndex="aab303" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="就医地" dataIndex="aab302" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="参保省" dataIndex="aab300" width="60"
							editor="text" edited="false" />
					    <odin:gridColumn header="参保地" dataIndex="aab301" width="60"
							editor="text" edited="false" />
					    <odin:gridColumn header="医疗机构本地代码" dataIndex="aaz107" width="80"
					    	editor="number" edited="false" />
						<odin:gridColumn header="医疗机构异地代码" dataIndex="aaz108" width="80"
					    	editor="number" edited="false" />
						<odin:gridColumn header="医疗机构名称" dataIndex="aae044" width="100"
							editor="text" edited="false" />
						<odin:gridColumn header="医院等级" dataIndex="aka101" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="医疗类别" dataIndex="akb023" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="结算信息id" dataIndex="aaz216" width="80"
					    	editor="number" edited="false" />
						<odin:gridColumn header="结算日期" dataIndex="ake010" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="患者姓名" dataIndex="aac003" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="证件号码" dataIndex="aaa029" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="年龄" dataIndex="aac002" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="性别" dataIndex="aac004" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="联系方式" dataIndex="aae005" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="就医地点" dataIndex="aab304" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="诊断类型" dataIndex="akc191" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院主诊断" dataIndex="ekc005" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院主诊断编码" dataIndex="akc196" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断1" dataIndex="ekc006" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断编码1" dataIndex="akc197" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断2" dataIndex="ekc007" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="出院次诊断编码2" dataIndex="akc198" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="离院方式" dataIndex="ekz013" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="险种" dataIndex="aae140" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="入院日期" dataIndex="eke130" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="出院日期" dataIndex="eke131" width="80"
							editor="text" edited="false" />
						<odin:gridColumn header="总医疗费用" dataIndex="akc264" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="非医疗费用" dataIndex="akc253" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="不合理费用" dataIndex="eke060" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="核准总医疗费用" dataIndex="akb081" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="医保支付总额" dataIndex="elc007" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="职工居民医保支付金额" dataIndex="ake039" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="补充保险支付金额" dataIndex="ake029" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="医疗救助金额" dataIndex="eke045" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="个人负担金额" dataIndex="akb067" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="地方财政补助金额" dataIndex="akb068" width="60"
							editor="text" edited="false" />
						<odin:gridColumn header="备注" dataIndex="aae013" width="60"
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
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

