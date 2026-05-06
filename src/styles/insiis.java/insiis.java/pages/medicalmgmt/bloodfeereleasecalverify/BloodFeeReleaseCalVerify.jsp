<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
 <title>血透包干费发放模块</title>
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
<script type="text/javascript" src="BloodFeeReleaseCalVerify.js"></script>
</head>
<body>
<odin:base>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query"
			iconCls="iconToolBarBtnQuery" />
		<odin:separator />
		<odin:buttonForToolBar text="审核通过(<U>N</U>)" handler="auditpass"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:buttonForToolBar text="审核不通过(<U>M</U>)" handler="auditnopass"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="" />
	</odin:toolBar>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<br>
	<br>
	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="N" alt="true" fn="auditpass"></odin:keyMapItem>
		<odin:keyMapItem key="M" alt="true" fn="auditnopass" isLast="true"></odin:keyMapItem>
	</odin:keyMap>

	<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit"
		onPersonCleared="clear" />
	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/bloodfeereleasecalverify/AuditAction.do?method=audit"
		method="post">
		<odin:groupBox title="查询条件">
			<table>
				<tr>
					<td colspan="2">
					<table>
						<odin:textEdit property="eke054" label="年度" size="16" colspan="2" />
						<odin:select property="aaa121" codeType="aaa121"
							label="&nbsp;&nbsp;发放类型" filter="aaa102 in ('K10016','K10017')"
							editor="false" size="16" />
					</table>
					</td>
				</tr>
				<tr>
					<td colspan="3">
					<table>
						<tr>
							<odin:dateEdit property="aae036bg" label="经办时间段" size="12"
								onchange="startDate(this)" />
							<td nowrap>—</td>
							<odin:dateEdit property="aae036ed" size="12"
								onchange="endDate(this)" />
						</tr>
					</table>
					</td>
					<td colspan="2">
					<table>
						<tr>
							<odin:select property="aae016" label="审核状态" codeType="AAE016"
								value="0" editor="false" size="12" />
						</tr>
					</table>
					</td>
				</tr>
			</table>
		</odin:groupBox>

		<odin:hidden property="flag" />
		<odin:hidden property="aac001" />
		<odin:hidden property="eac001" />
		<odin:hidden property="aac003" />
		<odin:hidden property="aae135" />
		<odin:hidden property="audittype" />

		<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eke084" codeType="EKE084"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
		<odin:editgrid property="kcic" autoFill="false" topBarId="myToolBar"
			width="800" height="280" title="审核信息" pageSize="100"
			url="/common/pageQueryAction.do?method=query" bbarId="pagetoolbar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aae016" />
				<odin:gridDataCol name="eke054" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="eke083" />
				<odin:gridDataCol name="eke084" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="aae014" />
				<odin:gridDataCol name="aae015" />
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aae013" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" dataIndex="check"
					gridName="kcic" width="40" editor="checkbox" edited="true" />
				<odin:gridColumn header="审核状态" dataIndex="aae016" editor="select"
					edited="false" width="70" />
				<odin:gridColumn header="年度" dataIndex="eke054" edited="false"
					width="50" />
				<odin:gridColumn header="人员ID" dataIndex="aac001" width="40"
					hidden="true" />
				<odin:gridColumn header="单位ID" dataIndex="aaz001" width="40"
					hidden="true" />
				<odin:gridColumn header="社保编码" dataIndex="eac001" width="80"
					editor="text" edited="false" />
				<odin:gridColumn header="姓名" dataIndex="aac003" width="60"
					edited="false" />
				<odin:gridColumn header="金额" dataIndex="eke083" width="60"
					edited="false" />
				<odin:gridColumn header="发放方式" dataIndex="eke084" width="80"
					editor="select" edited="false" />
				<odin:gridColumn header="业务类型" dataIndex="aaa121" width="120"
					editor="select" edited="false" />
				<odin:gridColumn header="经办人" dataIndex="aae011" edited="false"
					width="80" />
				<odin:gridColumn header="经办时间" dataIndex="aae036" edited="false"
					width="80" />
				<odin:gridColumn header="审核人" dataIndex="aae014" edited="false"
					width="80" />
				<odin:gridColumn header="审核时间" dataIndex="aae015" edited="false"
					width="80" />
				<odin:gridColumn header="事件ID" dataIndex="aaz308" width="40"
					hidden="true" />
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
		var date=SysParam.sysdate;
		document.all.eke054.value=date.getFullYear()-1;
		document.all.aae036bg.value=SysParam.sysdate.format('Y-m-d');
		document.all.aae036ed.value=SysParam.sysdate.format('Y-m-d');
	});
</script>
</body>
</html>
<tags:SysParam />

