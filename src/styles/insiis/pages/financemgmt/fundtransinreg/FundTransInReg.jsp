<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<title>异地基金转入</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FundTransInReg.js"></script>
<script type="text/javascript" src="getCommunityBulwarkAccountStub.js"></script>
<script type="text/javascript" src="getDataDictionaryStub.js"></script>
<script type="text/javascript" src="repeatcheckStub.js"></script>
<script type="text/javascript" src="getPersonNameStub.js"></script>
</head>
<body>
<odin:base>

	<odin:form
		action="/com/insigma/siis/local/module/financemgmt/fundtransinreg/SaveAction.do?method=save"
		method="post">	
		<div id="btnToolBarDiv"></div>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:buttonForToolBar text="打印单据" handler="print" />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏" handler="clear" />
			<odin:buttonForToolBar text="保存" handler="doSave" />
			<odin:buttonForToolBar isLast="true" text="关闭" />
		</odin:toolBar>
		<table width="100%">
			<tr>
				<td><odin:groupBox title="输入异地转入信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="ead014" label="财政专户" size="100"
								required="true" invalidText="社保银行帐号编码不能为空" colspan="4"
								editor="false" />
						</tr>
						<odin:select property="ead134" label="转入类型" codeType="EAD134"
							required="true" invalidText="转入类型不能为空" colspan="2" editor="false"
							onchange="changed" />
						<odin:textEdit property="ead138" label="转出机构" required="true" invalidText="转入类型不能为空"
							size="50"  colspan="4" />
						<tr>
						</tr>
						<tr>
							<odin:dateEdit property="ead131" label="收支日期" required="true"
								invalidText="收支日期不能为空" format="Y-m-d" />
							<odin:numberEdit decimalPrecision="2" property="ead041"
								label="转移基金金额" value="0.0" required="true"
								invalidText="转移基金金额不能为空" />
						</tr>
					</table>
				</odin:groupBox> <odin:groupBox title="查询异地转入信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<tags:BasicCorpInfoSimple selectSuccess="" dispWidth="300" />
						</tr>
						   <odin:textEdit property="ead138_s" label="转出机构"/>
						   <odin:textEdit property="aac003" label="姓名"/>
						   <odin:textEdit property="aae135" label="身份证"/>
						<tr>
							<odin:dateEdit property="ead131_s" label="转入时间"/>
							<odin:dateEdit property="aae002" label="业务期" format="Ym"/>
							<td></td>
							<td align="right" ><odin:button text="查询" handler="query" /></td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<odin:hidden property="aaz308" value="0" />
			<odin:hidden property="aaa121" />
		</table>
		<odin:gridSelectColJs name="aaa157" codeType="AAA157"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead164" codeType="EAD164"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:buttonForToolBar text="增加明细" iconCls="add"  handler="add" cls="x-btn-text-icon"  tooltip="增加行数据"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="删除明细" iconCls="delete"  handler="deleteRow" cls="x-btn-text-icon" isLast="true" tooltip="删除行数据"></odin:buttonForToolBar>
</odin:toolBar>
		<odin:editgrid topBarId="myToolBar" clicksToEdit="2" pageSize="15"
			property="ad55List" autoFill="true" title="输入人员信息明细"
			beforeedit="filter" width="782" height="300" afteredit="checkrepeat">
			<odin:gridJsonDataModel id="ead137" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="check" />
				<odin:gridDataCol name="ead137" />
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="ead138" />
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
			    <odin:gridEditColumn header="转出机构" dataIndex="ead138" width="80"
					editor="text" align="center" />
				<odin:gridEditColumn header="基金款项" editorId="aaa157_filter"
					codeType="AAA157" dataIndex="aaa157" width="140" editor="select"
					edited="true" required="true" />
				<odin:gridEditColumn header="金额" dataIndex="ead041" width="80"
					editor="number"  align="center" required="true" required="true" />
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
</odin:base>
<script type="text/javascript">
var date = new Date();
document.all.ead131.value = date.format('Y-m-d');
getCommunityBulwarkAccount(MDParam.param1,getCommunityBulwarkAccountSuccess,null);
getDataDictionary(MDParam.param2,getDataDictionarySuccess,null);
</script>
</body>
</html>
<tags:SysCalControl />

