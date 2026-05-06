<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>补支、追款模块</title>
<style type="text/css">
.listname {
	font-family: "黑体", "宋体";
	font-size: 10px;
	font-weight: bold;
}

.upper {
	text-transform: uppercase;
}

.lower {
	text-transform: lowercase;
}
</style>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CollectOrChase.js"></script>
<script type="text/javascript" src="getCardInfoStub.js"></script>
</head>
<body>
<odin:base>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query"
			iconCls="iconToolBarBtnQuery" />
		<odin:separator />
		<odin:buttonForToolBar text="新增(<U>N</U>)" handler="savenew"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:buttonForToolBar text="修改(<U>M</U>)" handler="update"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="" />
	</odin:toolBar>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<br>
	<br>
	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="S" alt="true" fn="update"></odin:keyMapItem>
		<odin:keyMapItem key="C" alt="true" fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit"
		onPersonCleared="clear" />
	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/collectorchase/SaveAction.do?method=save"
		method="post">
		<odin:groupBox title="就诊信息">
			<table>
				<tr>
					<td colspan="1">
					<table>
						<odin:hidden property="aae044" />
						<odin:hidden property="aaz107" />
						<odin:select property="sakb020" codeType="akb020"
							hideTrigger="true" minChars="2"
							url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
							displayField="value" editor="true"
							tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1"
							size="55" label="医院">
						</odin:select>
						<odin:textEdit property="gaoji1"
							label="&nbsp;<a href=javascript:openHospitalInfoCommonQuery();>高级</a>"
							width="0" />
					</table>
					</td>
					<td colspan="1">
					<table id="div_table1" style="display: block">
						<tr>
							<odin:select property="akc2651" label="补支对象" codeType="AKC265"
								onchange="changeakc2651" editor="false"
								size="12" />
						</tr>
					</table>
					</td>
					<td colspan="1">
					<table id="div_table2" style="display: none">
						<tr>
							<odin:select property="akc2652" label="追款对象" codeType="AKC265"
								onchange="changeakc2652" editor="false"
								size="12" />
						</tr>
					</table>
					</td>
				</tr>
			</table>
			<table>
				<tr>
					<td colspan="1">
					<table id="div_table3" style="display: block">
						<odin:numberEdit property="ake008" label="金额" size="16"
							required="true" />
						<odin:select property="akc266" label="原因" codeType="AKC266"
							editor="false" required="true" size="12" />
						<odin:select property="eaz050" codeType="EAZ050"
							label="&nbsp;&nbsp;银行卡属性" editor="false" value="1"
							onchange="getBankInfo" size="16" />
					</table>
					</td>
				</tr>
				<tr>
					<td colspan="1">
					<table>
						<odin:textEdit property="aae013" label="备注" colspan="2" size="60" />
					</table>
					</td>
				</tr>
			</table>

		</odin:groupBox>
		<odin:hidden property="aaz328" />
		<odin:hidden property="aac001" />
		<odin:hidden property="eac001" />
		<odin:hidden property="aac003" />
		<odin:hidden property="eka014" />
		<odin:hidden property="akc265" />
		<odin:hidden property="aae145" />
		<odin:hidden property="aaa121" />

		<odin:groupBox title="银行账号信息">
			<table id="div_table4" style="display: block">
				<tr>
					<odin:textEdit property="eaz049" label="开户银行名称" disabled="true"
						size="40" />
					<odin:select property="aae008" label="&nbsp;开户银行名称"
						codeType="AAE008" disabled="true" size="40" />
				</tr>
				<tr>
					<odin:textEdit property="aae009" label="&nbsp;账户户名" disabled="true"
						size="40" />
					<odin:textEdit property="aae010" label="&nbsp;银行帐号" disabled="true"
						size="40" />
				</tr>
			</table>
		</odin:groupBox>

		<odin:gridSelectColJs name="akc265" codeType="AKC265"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akc266" codeType="AKC266"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
		<odin:editgrid property="kc50grid" autoFill="false"
			topBarId="myToolBar" width="784" height="280" title="收款付款信息"
			rowDbClick="doDbClick" pageSize="100"
			url="/common/pageQueryAction.do?method=query" bbarId="pagetoolbar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae016" />
				<odin:gridDataCol name="costlist" />
				<odin:gridDataCol name="aaz328" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aaz107" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="ake008" />
				<odin:gridDataCol name="akc265" />
				<odin:gridDataCol name="akc266" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="aae145" />
				<odin:gridDataCol name="aae013" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="审核状态" dataIndex="aae016" editor="select"
					edited="false" width="60" />
				<odin:gridColumn header="单据" dataIndex="costlist"
					renderer="costList" width="50" />
				<odin:gridColumn header="事件ID" dataIndex="aaz328" width="40"
					hidden="true" />
				<odin:gridColumn header="人员ID" dataIndex="aac001" width="40"
					hidden="true" />
				<odin:gridColumn header="社保编码" dataIndex="eac001" width="80"
					editor="text" edited="true" />
				<odin:gridColumn header="姓名" dataIndex="aac003" width="80" />
				<odin:gridColumn header="定点机构编码" dataIndex="aaz107" width="40"
					hidden="true" />
				<odin:gridColumn header="定点机构名称" dataIndex="aae044" width="150" />
				<odin:gridColumn header="金额" dataIndex="ake008" width="80" />
				<odin:gridColumn header="补支对象" dataIndex="akc265" editor="select"
					edited="false" width="60" />
				<odin:gridColumn header="原因" dataIndex="akc266" editor="select"
					edited="false" width="60" />
				<odin:gridColumn header="支付方式" dataIndex="aae145" width="80"
					editor="select" codeType="AAE145" />
				<odin:gridColumn header="经办人" dataIndex="aae011" edited="false"
					width="80" />
				<odin:gridColumn header="经办时间" dataIndex="aae036" edited="false"
					width="130" />
				<odin:gridColumn header="备注" dataIndex="aae013" edited="false"
					width="120" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 		{
        	data:[]
    	}
	</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	//var akc265=document.getElementById("akc265").label;
	if(MDParam.param1=='K10070'){//追款
		document.getElementById("div_table1").style.display = "none";
		document.getElementById("div_table2").style.display = "block";
		document.getElementById("div_table3").style.display = "none";
		document.getElementById("div_table4").style.display = "none";
	}
	document.all.aaa121.value=MDParam.param1;
	document.all.eka014.value='01';
	document.all.aae145.value='21';
});
</script>
</body>
</html>
<tags:SysParam />

