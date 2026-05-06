<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>无法发放到本人费用发放</title>
<odin:head />
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="FeeProvide.js"></script>
<script type="text/javascript" src="getPayInfoStub.js"></script>
<script type="text/javascript" src="getEke032Stub.js"></script>
<script type="text/javascript" src="getCardInfoStub.js"></script>
</head>

<body>
<odin:base>
	<br>
	<table>
		<tr>
			<td height="8"></td>
		</tr>
	</table>
	<!--<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" alt="true"  fn="deleteInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>-->
	<odin:floatDiv property="floatDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>

	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/feeprovide/SaveAction.do?method=save"
		method="post">
		<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit"
			onPersonCleared="clear" />
		<odin:groupBox title="人员发放信息">
			<table>
				<tr>
					<odin:textEdit property="aae001" label="年度" required="true"
						size="16" onchange="getMoney()" colspan="2" />
					<td></td>
					<odin:select property="lx" label="&nbsp;&nbsp;类别" required="true"
						onchange="getMoney" size="16" colspan="2"
						data="['1','政调企'],['2','企业军转干部']" />
					<!--,['3','离休配偶'],['4','基本医疗体检'],['5','直管人员包干费'],['6','当年离休包干费'],['7','往年离休包干费节余提现']-->
					<td></td>
					<odin:textEdit property="eke032" label="&nbsp;&nbsp;发放金额"
						disabled="true" size="16" />
				</tr>
				<tr>
					<odin:select property="eke084" codeType="EKE084"
						label="&nbsp;&nbsp;发放方式" filter="aaa102 in('1')" value="1"
						size="16" />
					<td></td>
					<odin:select property="eaz050" codeType="EAZ050"
						label="&nbsp;&nbsp;属性" required="true" editor="false" value="2"
						onchange="getBankInfo" size="16" />
				</tr>
			</table>
		</odin:groupBox>
		<odin:groupBox title="银行账号信息">
			<table>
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
				<odin:hidden property="aac001" />
				<odin:hidden property="eac001" />
				<odin:hidden property="aac003" />
				<odin:hidden property="aae135" />
				<odin:hidden property="aaz001" />
			</table>
		</odin:groupBox>

		<odin:editgrid property="grid" autoFill="false" width="784"
			height="200" sm="row" title="已发放信息">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="aae001" />
				<odin:gridDataCol name="ead031" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="lx" />
				<odin:gridDataCol name="aae011" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="经办时间" dataIndex="aae036" width="80" />
				<odin:gridColumn header="发放年度" dataIndex="aae001" width="80" />
				<odin:gridColumn header="发放金额" dataIndex="ead031" width="80" />
				<odin:gridColumn header="开户银行名称" dataIndex="aae008" width="100" />
				<odin:gridColumn header="账户户名" dataIndex="aae009" width="80" />
				<odin:gridColumn header="银行账号" dataIndex="aae010" width="160" />
				<odin:gridColumn header="类别" dataIndex="lx" width="80" />
				<odin:gridColumn header="经办人" dataIndex="aae011" width="80"
					isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 		{
        	data:[]
    	}
	</odin:gridJsonData>
		</odin:editgrid>
	</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
		document.all.aae001.value=date.getFullYear()-1;
	});
</script>
</body>
</html>
<tags:SysParam />

