<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费基数启用参数维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="PaymentWageParaMaintain.js"></script>
<script type="text/javascript" src="getPaymentWageParaInfoStub.js"></script>
<body>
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
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
		iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
		handler="save" iconCls="iconToolBarBtnSave" />
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/paymentwageparamaintain/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<odin:select property="aab019" label="单位类型" maxlength="3" required="true" codeType="AAB019"  onchange="getAae140"/>
	</tr>
</table>
<odin:tab id="tab" width="100%" height="426">
	<odin:tabModel>
		<odin:tabItem title="申报人员的启用规则" id="tab1"></odin:tabItem>
		<odin:tabItem title="未申报人员的启用规则" id="tab2" isLast="true"></odin:tabItem>
	</odin:tabModel>
	<odin:tabCont itemIndex="tab1" className="tab1">
		<table>
			<tr>
				<td>
				<div id="gridDiv_grid1"></div>
				</td>
			</tr>
		</table>
	</odin:tabCont>
	<odin:tabCont itemIndex="tab2" className="">
		<table>
			<tr>
				<td>
				<div id="gridDiv_grid2"></div>
				</td>
			</tr>
		</table>
	</odin:tabCont>
</odin:tab>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz001" codeType="EAZ001"></odin:gridSelectColJs>
<odin:editgrid property="payment1" width="782" height="390" applyTo="gridDiv_grid1" autoFill="false" beforeedit="changPayment1">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eaz001" />
			<odin:gridDataCol name="aae013" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="ab02" width="40" dataIndex="check" editor="checkbox" edited="true" />
			<odin:gridColumn id="yes" header="险种类型" width="150" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
			<odin:gridColumn header="启用规则" width="150" dataIndex="eaz001" codeType="EAZ001"  editor="select" edited="true" />
			<odin:gridColumn header="缴费比例（％）" minValue="80" maxValue="200" decimalPrecision="0" maxLength="3" width="140" dataIndex="aae013"  editor="text" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:editgrid>
<odin:editgrid property="payment2" width="782" height="390" applyTo="gridDiv_grid2" autoFill="false" beforeedit="changPayment2">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eaz001" />
			<odin:gridDataCol name="aae013" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="ab02" width="40" dataIndex="check" editor="checkbox" edited="true" />
			<odin:gridColumn id="yes" header="险种类型" width="150" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
			<odin:gridColumn header="启用规则" width="150" dataIndex="eaz001" codeType="EAZ001" editor="select" />
			<odin:gridColumn header="缴费比例（％）" width="140" minValue="80" maxValue="200" decimalPrecision="0" maxLength="3" dataIndex="aae013" editor="text" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:editgrid>
</odin:form>
</body>
</html>

