<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>追款模块</title>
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
<script type="text/javascript" src="CollectOrChase2.js"></script>
</head>
<body>
<odin:base>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:fill />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query"
			iconCls="iconToolBarBtnQuery" />
		<odin:separator />
		<odin:buttonForToolBar text="新增(<U>N</U>)" handler="save"
			iconCls="iconToolBarBtnSave" />
		<odin:separator />
		<odin:buttonForToolBar text="修改(<U>S</U>)" handler="update"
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
		<odin:keyMapItem key="N" alt="true" fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
	<odin:form
		action="/com/insigma/siis/local/module/medicalmgmt/collectorchase2/SaveAction.do?method=save"
		method="post">
		<odin:groupBox title="就诊信息">
			<table>
				<tr>
					<td colspan="1">
					<table id="div_table3" style="display: block">
						<odin:select property="akc264" label="险种类型" codeType="AAE140" filter=" aaa102 in('20','25') "
							editor="false" required="true" size="12" onchange="getAaa121" />
						<odin:select property="akc265" label="报销类型" codeType="AKA078" filter=" aaa102 in('1','2','3') "
							editor="false" required="true" size="12" />
						<odin:textEdit property="akc266" label="收款原因" colspan="2" size="60" required="true"/>
					</table>
					</td>
				</tr>
				<tr>
					<td colspan="1">
					<table id="div_table4" style="display: block">
						<odin:numberEdit property="ake008" label="统筹金额" size="16" required="true" />
						<odin:numberEdit property="ake009" label="当年账户金额" size="16" required="true" />
						<odin:numberEdit property="ake010" label="历年账户金额" size="16" required="true" />
						<odin:numberEdit property="ake011" label="大病保险金额" size="16" required="true" />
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
		<odin:hidden property="aaa121" />

		
		<odin:gridSelectColJs name="akc264" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akc265" codeType="AKA078"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz002" codeType="EAZ002"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
		<odin:editgrid property="kc59grid" autoFill="false"
			topBarId="myToolBar" width="784" height="280" title="收款付款信息"
			rowDbClick="doDbClick" pageSize="100"
			url="/common/pageQueryAction.do?method=query" bbarId="pagetoolbar">
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="eaz002" />
				<odin:gridDataCol name="aae016" />
				<odin:gridDataCol name="costlist" />
				<odin:gridDataCol name="aaz328" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="ake008" />
				<odin:gridDataCol name="ake009" />
				<odin:gridDataCol name="ake010" />
				<odin:gridDataCol name="ake011" />
				<odin:gridDataCol name="akc264" />
				<odin:gridDataCol name="akc265" />
				<odin:gridDataCol name="akc266" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="aae013" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="审核状态" dataIndex="eaz002" editor="select"
					edited="false" width="60" />
				<odin:gridColumn header="复核状态" dataIndex="aae016" editor="select"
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
				<odin:gridColumn header="统筹金额" dataIndex="ake008" width="80" />
				<odin:gridColumn header="当年账户金额" dataIndex="ake009" width="80" />
				<odin:gridColumn header="历年账户金额" dataIndex="ake010" width="80" />
				<odin:gridColumn header="大病保险金额" dataIndex="ake011" width="80" />
				<odin:gridColumn header="险种类型" dataIndex="akc264" editor="select" 
					edited="false" width="60" />
				<odin:gridColumn header="报销类型" dataIndex="akc265" editor="select" 
					edited="false" width="60" />
				<odin:gridColumn header="原因" dataIndex="akc266" editor="text"
					edited="false" width="60" />
				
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
	
	document.all.aaa121.value=MDParam.param1;
	document.all.eka014.value='01';
});
</script>
</body>
</html>
<tags:SysParam />

