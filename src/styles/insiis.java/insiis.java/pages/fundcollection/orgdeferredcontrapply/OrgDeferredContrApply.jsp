<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位补缴申请</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OrgDeferredContrApply.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
<script type="text/javascript" src="getAab454Stub.js"></script>
<script type="text/javascript" src="getPersonStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/orgdeferredcontrapply/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="过滤" handler="filter"/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="计算(<U>J</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="单位信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
				<odin:select property="aae140" label="险种" codeType="AAE140"></odin:select>
			</tr>
			<tr>
				<odin:hidden property="aab454"/>
				<odin:select property="aab033" label="征收方式" codeType="AAB033" onchange="setEaa035byAab033" required="true" ></odin:select>	
				<odin:select property="eaa035" label="缴费方式" codeType="EAA035" readonly="true" required="true" />
				<odin:select property="aaa121" label="补缴类型" required="true" data="['A20059','缴费补登(企业)'],['A20060','缴费补登(个体)'],['A20061','缴费补登(当前比例)'],['A20064','缴费补登(16%+8%)']"/>
			</tr>
			<tr>
					<td colspan="2">						
					<table>
						<tr>
							<odin:dateEdit property="aae041"
									label="&nbsp&nbsp&nbsp&nbsp起止年月" format="Ym" size="10" onchange="setDate()"/>
							<td nowrap>--</td>
							<odin:dateEdit property="aae042" format="Ym" size="10" onchange="setDate()"/>
						</tr>
					</table>
				</td>
				<odin:textEdit property="aae180" label="缴费基数" onchange="setAae180()"></odin:textEdit>
				<odin:hidden property="grid_aaz157"/>
				<odin:hidden property="grid_aac001"/>
				<odin:hidden property="grid_eac001"/>
				<odin:hidden property="grid_aac003"/>
				<odin:hidden property="grid_aae140"/>
				<odin:hidden property="grid_aab033"/>
				<odin:hidden property="grid_aae180"/>
			</tr>
		</table>
	</odin:groupBox>
<div id="div_grid1"></div>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="remove"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar> 
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	<odin:editgrid property="grid" title="选择人员－－－－－－－－－跨年度或多段时间可双击增加" width="784" height="335"  autoFill="true" forceNoScroll="false" topBarId="myToolBar" applyTo="div_grid1" rowDbClick="addrow">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aae140"></odin:gridDataCol>
			<odin:gridDataCol name="aab033"></odin:gridDataCol>
			<odin:gridDataCol name="aae180" ></odin:gridDataCol>
			<odin:gridDataCol name="aae041"></odin:gridDataCol>
			<odin:gridDataCol name="aae042"></odin:gridDataCol>
			<odin:gridDataCol name="aae020" ></odin:gridDataCol>
			<odin:gridDataCol name="aae021" ></odin:gridDataCol>
			<odin:gridDataCol name="aae022" ></odin:gridDataCol>
			<odin:gridDataCol name="aae023" ></odin:gridDataCol>
			<odin:gridDataCol name="total" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="check" width="40" header="选择" editor="checkbox" edited="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz157" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" width="100" header="社保编码"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" width="80" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" width="80" header="险种" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab033" width="80" header="征收方式" editor="select" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae180" width="80" header="缴费基数" edited="true" editor="text" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae041" width="80" header="开始年月" edited="true" editor="text"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae042" width="80" header="结束年月" edited="true" editor="text"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae020" width="80" header="单位应缴" edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae021" width="80" header="单位划入" edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae022" width="80" header="个人应缴" edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae023" width="80" header="个人划入" edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="total" width="80" header="总金额" edited="false" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
<table>
	<tr>
		<odin:numberEdit property="times" colspan="2" decimalPrecision="0" label="选中:" value="0" readonly="true" size="25" />
		<td width="100"></td>
		<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="汇总金额:" value="0.00" readonly="true" size="25" />
	</tr>
</table>
</odin:form>
<script>
Ext.onReady(function(){	
	if(MDParam.param1 == "bd"){	//补登
		odin.reSetSelectData('aaa121',[{key:'A20059',value:'缴费补登(企业)'},{key:'A20060',value:'缴费补登(个体)'},
									   {key:'A20061',value:'缴费补登(当前比例)'},{key:'A20064',value:'缴费补登(16%+8%)'},{key:'A20079',value:'补登(不征收单位部分)'}]);
		odin.setSelectValue('aab033','0');
		odin.setSelectValue('eaa035','2');
		odin.setComboReadOnly('aab033',true);
		odin.setComboReadOnly('eaa035',true);
	}
	if(MDParam.param1 == "bj"){	//补缴
		odin.reSetSelectData('aaa121',[{key:'A20030',value:'新参保补缴'},{key:'A20031',value:'续保补缴'},
									   {key:'A20032',value:'中断补缴'}]);
		//odin.setComboReadOnly('aab033',false);
		//odin.setComboReadOnly('eaa035',false);
		odin.reSetSelectData('aab033',[{key:'2',value:'税务征收(全部社保发送)'},{key:'3',value:'经办机构自收'},{key:'1',value:'银行托收'}]);
	}
});
</script>
</odin:base>
</body>
</html>

