<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>支付信息导入</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/financemgmt/makeVoucher_chx/makeVoucher_chx.js"></script>
<script type="text/javascript" src="queryStub.js"></script>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:form action="/com/insigma/siis/local/module/financemgmt/makeVoucher_chx/SaveAction.do?method=save" method="post">
<br/><br/><br/>
	<odin:groupBox title="查询条件">
		<table>
			<tr>
				<odin:dateEdit property="transdate_beg" label="交易时间" />
				<odin:dateEdit property="transdate_end" label="--" />
				<odin:textEdit property="transno" label="交易流水号"></odin:textEdit>
				<td><odin:button handler="onQuery" text="查询"/></td>
			</tr>
			<tr>
				<odin:textEdit property="count" label="总数"></odin:textEdit>
				<odin:textEdit property="money" label="总金额"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	<odin:editgrid property="grid" topBarId="myToolBar1" title="制作凭证信息列表"
		width="780" height="350" autoFill="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="ead028" />
			<odin:gridDataCol name="ead030" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="ead130" />
			<odin:gridDataCol name="ead040" />
			<odin:gridDataCol name="ead041" />
			<odin:gridDataCol name="ead014" />
			<odin:gridDataCol name="aae008" />
			<odin:gridDataCol name="aae010" />
			<odin:gridDataCol name="aae009" />
			<odin:gridDataCol name="eaz050" />
			<odin:gridDataCol name="ead131" />
			<odin:gridDataCol name="ead005" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aae011" />
			<odin:gridDataCol name="aae036" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aae013" />
			<odin:gridDataCol name="eaz052s" />
			<odin:gridDataCol name="ezd405" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="grid" dataIndex="check"
				width="30" editor="checkbox" edited="true" />
				<odin:gridColumn header="财务ID" dataIndex="ezd001" width="80"
				edited="false" hidden="true" />
			<odin:gridColumn header="财务实收实付ID" dataIndex="ead028" width="80"
				edited="false" hidden="true" />
			<odin:gridColumn header="导出凭证流水ID" dataIndex="ead030" width="80" editor="text"
				edited="false" hidden="true" />
			<odin:gridColumn header="业务类型" dataIndex="aaa121" width="80" editor="select"
				edited="false" />
			<odin:gridColumn header="收支标记(0收入1支出)" dataIndex="ead130" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="收支方式" dataIndex="ead040" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="记账金额" dataIndex="ead041" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="社保帐户ID" dataIndex="ead014" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="对方开户银行" dataIndex="aae008" width="80" editor="select"
				edited="false" />
			<odin:gridColumn header="对方开户帐号" dataIndex="aae010" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="对方开户名称(领款人姓名)" dataIndex="aae009" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="支票ID" dataIndex="eaz050" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="收支日期" dataIndex="ead131" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="账套编码" dataIndex="ead005" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="组织ID" dataIndex="aaz001" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="人员ID" dataIndex="aac001" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="经办人" dataIndex="aae011" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="经办日期" dataIndex="aae036" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="事件ID" dataIndex="aaz308" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="备注" dataIndex="aae013" width="80" editor="text"
				edited="false" />
			<odin:gridColumn header="授权号码" dataIndex="eaz052s" width="80" editor="text" hidden="true" 
				edited="false" />
			<odin:gridColumn header="缴费方式" dataIndex="ezd045" isLast="true" editor="text" hidden="true" 
				width="500" edited="false" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

