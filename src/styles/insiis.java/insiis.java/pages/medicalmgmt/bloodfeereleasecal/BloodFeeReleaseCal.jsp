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
<!-- <style type="text/css">
	    .listname {
		font-family: "黑体", "宋体";
		font-size: 10px;
		font-weight: bold;
	}
	
.upper{
	text-transform: uppercase; 
}
.lower{
	text-transform:lowercase;
}
</style> -->
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BloodFeeReleaseCal.js"></script>
<script type="text/javascript" src="getCardInfoStub.js"></script>
</head>
<body>
<odin:base>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill />
		<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="" />
	</odin:toolBar>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<br>
	<br>
	<!-- 
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>  -->
	<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit"
		onPersonCleared="clear" />
	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/bloodfeereleasecal/SaveAction.do?method=save"
		method="post">
		<odin:groupBox title="发放信息">
			<table>
				<tr>
					<td colspan="1">
					<table>
						<odin:textEdit property="eke054" label="年度" required="true"
							size="16" colspan="2" />
						<odin:textEdit property="eke083" label="&nbsp;&nbsp;血透包干费发放金额"
							required="true" size="16" />
						<odin:textEdit property="aae013" label="&nbsp;&nbsp;备注" size="30" />
					</table>
					</td>
				</tr>
			</table>

		</odin:groupBox>

		<odin:groupBox title="银行账号信息">
			<table>
				<tr>
					<odin:select property="eaz050" codeType="EAZ050" label="属性"
						disabled="true" size="16" />
				</tr>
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

		<odin:hidden property="aac001" />
		<odin:hidden property="eac001" />
		<odin:hidden property="aac003" />
		<odin:hidden property="aae135" />
		<odin:hidden property="aaa121" />

		<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eke084" codeType="EKE084"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
		<odin:editgrid property="kcicgrid" autoFill="false"
			topBarId="myToolBar" width="784" height="280" title="已发放信息"
			pageSize="100" url="/common/pageQueryAction.do?method=query"
			bbarId="pagetoolbar">
			<odin:gridJsonDataModel>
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
				<odin:gridColumn header="审核状态" dataIndex="aae016" editor="select"
					edited="false" width="60" />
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
				<odin:gridColumn header="业务类型" dataIndex="aaa121" width="100"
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
	});
</script>
</body>
</html>
<tags:SysParam />

