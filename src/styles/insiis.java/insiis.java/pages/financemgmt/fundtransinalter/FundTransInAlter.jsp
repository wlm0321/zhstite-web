<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>

<title>异地基金转入修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<script type="text/javascript" src="FundTransInAlter.js"></script>
	<script type="text/javascript" src="getAd54InfoStub.js"></script>
	<script type="text/javascript" src="getAd55InfoStub.js"></script>
	<script type="text/javascript" src="getPersonNameStub.js"></script>
	<div id="btnToolBarDiv"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏" handler="clear" />
		<odin:buttonForToolBar text="查询" handler="query" />
		<odin:buttonForToolBar text="保存" handler="doSave" isLast="true" />
	</odin:toolBar>
	<odin:form
		action="/com/insigma/siis/local/module/financemgmt/fundtransinalter/SaveAction.do?method=save"
		method="post">
		<odin:groupBox title="查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<odin:dateEdit property="start" label="开始时间"></odin:dateEdit>
					<odin:dateEdit property="end" label="结束时间"></odin:dateEdit>
					<odin:textEdit property="ead041first" label="总金额"></odin:textEdit>
				</tr>
				<tr>
					<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
					<odin:textEdit property="aae135" label="证件号码"></odin:textEdit>
					<odin:textEdit property="ead041new" label="金额"></odin:textEdit>
				</tr>
				<tr>
					<odin:textEdit property="ead138old" label="转出机构" />
				</tr>
			</table>
		</odin:groupBox>
		<div id="test1" width="100%"><odin:gridSelectColJs name="aaa121"
			codeType="AAA121"></odin:gridSelectColJs> <odin:gridSelectColJs
			name="ead134" codeType="EAD134"></odin:gridSelectColJs> <odin:gridSelectColJs
			name="ead014" codeType="EAD014"></odin:gridSelectColJs> <odin:editgrid
			property="ad54List" autoFill="true" width="780" height="200"
			rowDbClick="getAd55Infos">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="ead134" />
				<odin:gridDataCol name="ead041" type="float" />
				<odin:gridDataCol name="ead138" />
				<odin:gridDataCol name="ead014" />
				<odin:gridDataCol name="ead131" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="事件ID" dataIndex="aaz308"
					width="40" align="center" hidden="true" />
				<odin:gridColumn header="业务类型" dataIndex="aaa121" width="40"
					align="center" codeType="AAA121" editor="select" edited="false" />
				<odin:gridColumn header="转入类型" dataIndex="ead134" width="40"
					align="center" codeType="EAD134" editor="select" edited="false" />
				<odin:gridColumn header="总金额" dataIndex="ead041" width="40"
					align="center" edited="false" />
				<odin:gridColumn header="转入机构" dataIndex="ead138" width="40"
					align="center" edited="false" />
				<odin:gridColumn header="社保帐户" dataIndex="ead014" width="40"
					align="center" codeType="EAD014" editor="select" edited="false" />
				<odin:gridColumn header="收支日期" dataIndex="ead131" width="50"
					edited="false" align="center" editor="data" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	 {
	        data:[]   
	 } 
	</odin:gridJsonData>
		</odin:editgrid></div>
		<odin:groupBoxNew contentEl="test1" property="mygroupBox1"
			collapsible="true" title="转入信息"></odin:groupBoxNew>
		<div id="test2">
		<table width="100%">
			<tr>
				<td>
				<table border="0" id="myform1" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<odin:hidden property="aaz308Ad54" />
						<odin:select property="ead014" label="社保帐户" codeType="EAD014"
							size="88" colspan="4" disabled="true" />
					</tr>
					<odin:select property="ead134" label="转入类型" codeType="EAD134"
						colspan="2" disabled="true" />
					<odin:textEdit property="ead138" label="转入地址" size="27" colspan="3"
						disabled="true" />
					<tr>
					</tr>
					<tr>
						<odin:dateEdit property="ead131" label="收支日期" format="Y-m-d"
							disabled="true" />
						<odin:textEdit property="ead041Ad54" label="转移基金金额" />
					</tr>
				</table>
				</td>
			</tr>
			<odin:hidden property="aaz308_s" value="0" />
			<odin:hidden property="aaa121" />
		</table>
		</div>
		<odin:groupBoxNew contentEl="test2" property="mygroupBox2"
			title="异地转入信息" collapsible="true"></odin:groupBoxNew>
		<div id="test3">

		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			<tr>
				<tags:BasicCorpInfoSimple selectSuccess="" dispWidth="300" />
			</tr>
			<odin:textEdit property="ead138_s" label="转出机构" />
			<odin:textEdit property="aac003_s" label="姓名" />
			<odin:textEdit property="aae135_s" label="身份证" />
			<tr>
				<odin:dateEdit property="ead131_s" label="转入时间" />
				<odin:dateEdit property="aae002" label="业务期" format="Ym" />
				<td align="right" width="222" colspan="10"><odin:button
					text="查询" handler="queryAd91info" /></td>
			</tr>

		</table>

		</div>
		<odin:groupBoxNew contentEl="test3" property="mygroupBox3"
			title="查询信息" collapsible="true"></odin:groupBoxNew>
		<odin:toolBar property="myToolBar">
			<odin:separator />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加明细" iconCls="add" handler="add"
				cls="x-btn-text-icon" tooltip="增加行数据"></odin:buttonForToolBar>
			<odin:separator />
			<odin:buttonForToolBar text="删除明细" iconCls="delete"
				handler="deleteRow" cls="x-btn-text-icon" isLast="true"
				tooltip="删除行数据"></odin:buttonForToolBar>
		</odin:toolBar>
		<odin:gridSelectColJs name="aaa157" codeType="AAA157"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead164" codeType="EAD164"></odin:gridSelectColJs>
		<odin:editgrid topBarId="myToolBar" clicksToEdit="2" pageSize="15"
			property="ad55List" autoFill="true" beforeedit="beforeedit"
			title="人员信息明细" width="780" height="200">
			<odin:gridJsonDataModel id="ead137" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead137" />
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aaa157" />
				<odin:gridDataCol name="ead041" type="float" />
				<odin:gridDataCol name="ead164" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="30" dataIndex="check"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="基金转入明细ID" dataIndex="ead137"
					width="40" align="center" hidden="true" />
				<odin:gridColumn header="事件ID" dataIndex="aaz308" width="40"
					hidden="true" align="center" />
				<odin:gridEditColumn header="姓名" dataIndex="aac003" width="100"
					editor="text" required="true" align="center" />
				<odin:gridEditColumn header="证件号码" maxLength="18" dataIndex="aae135"
					width="100" editor="number" align="center" required="true" />
				<odin:gridEditColumn header="基金款项" editorId="aaa157_filter"
					codeType="AAA157" dataIndex="aaa157" width="240" editor="select"
					edited="true" required="true" />
				<odin:gridEditColumn header="金额" dataIndex="ead041" width="80"
					editor="number" align="center" required="true" required="true" />
				<odin:gridColumn header="处理标志" dataIndex="ead164" width="50"
					editor="select" edited="false" codeType="EAD164" align="center"
					hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 {
        data:[]   
 } 
</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>
	<script>

/** 首次载入列表数据开始 */
Ext.onReady(function(){
	initPage();
});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl />

