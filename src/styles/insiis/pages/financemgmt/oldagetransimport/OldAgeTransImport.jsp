<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<title>养老异地转入数据导入</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OldAgeTransImport.js"></script>
<script type="text/javascript" src="getCommunityBulwarkAccountStub.js"></script>
<script type="text/javascript" src="getDataDictionaryStub.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
	
<tags:BasicExcelReadAndExp/>
</head>
<body>
<odin:base>

	<odin:form
		action="/com/insigma/siis/local/module/financemgmt/oldagetransimport/SaveAction.do?method=save"
		method="post">
		<div id="btnToolBarDiv"></div>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="下载模板"  handler="otpExcel" />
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
								codeType="EAD014" required="true" invalidText="社保银行帐号编码不能为空"
								colspan="4" editor="false" />
						</tr>
						<tr>
							<odin:select property="ead134" label="转入类型" codeType="EAD134"
								required="true" invalidText="转入类型不能为空" colspan="2"
								editor="false" onchange="changed" />
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<odin:hidden property="aaz308" />
			<odin:hidden property="aaa121" />
		</table>

		<table width="100%" align="center">
			<tr valign="top">
				<td><odin:groupBox title="帐号导入(盘片格式<收支日期> <转出机构><摘要><转移基金金额> )">
					<table border="0" align="center" width="100%" cellpadding="0"
						cellspacing="0" id="aaaaa">
						<tr>
							<td><input type="file" id="upfile" name="upfile" size="70"
								onchange="excuteExcel()" /></td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<odin:hidden property="saveData" />
		</table>

		<odin:tab id="tab" width="100%" height='500' width="780"
			tabchange="beforeTabChange">

			<odin:tabModel>
				<odin:tabItem title="异地转入信息列表" id="tab1"></odin:tabItem>
				<odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
			</odin:tabModel>
			<odin:tabCont itemIndex="tab1" className="">
				<odin:editgrid property="list" title="异地转入信息列表" width="770"
					height="400" autoFill="false" beforeedit="doReady" sm="row">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="check" />
						<odin:gridDataCol name="ead131" />
						<odin:gridDataCol name="ead138" />
						<odin:gridDataCol name="aae013" />
						<odin:gridDataCol name="ead041" isLast="true" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="selectall" gridName="list"
							dataIndex="check" editor="checkbox" edited="true" width="25" />
						<odin:gridColumn header="收支日期" dataIndex="ead131" width="80" />
						<odin:gridColumn header="转出机构" dataIndex="ead138" width="400" />
						<odin:gridColumn header="摘要" dataIndex="aae013" width="160" />
						<odin:gridColumn header="转移基金金额" dataIndex="ead041"
							decimalPrecision="2" width="100" isLast="true" />
					</odin:gridColumnModel>
					<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>
				</odin:editgrid>
			</odin:tabCont>
			<odin:tabCont itemIndex="tab2" className="">
				<odin:toolBar property="myToolBar1">
					<odin:separator />
					<odin:fill></odin:fill>
					<odin:separator />
					<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1"
						isLast="true"></odin:buttonForToolBar>
				</odin:toolBar>
				<odin:editgrid property="list1" topBarId="myToolBar1" title="错误列表"
					width="770" height="420" autoFill="false" sm="row">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="ead131" />
						<odin:gridDataCol name="ead138" />
						<odin:gridDataCol name="aae013" />
						<odin:gridDataCol name="ead041" />
						<odin:gridDataCol name="errorMessage" isLast="true" />
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn />
						<odin:gridColumn header="收支日期" dataIndex="ead131" width="80" />
						<odin:gridColumn header="转出机构" dataIndex="ead138" width="300" />
						<odin:gridColumn header="摘要" dataIndex="aae013" width="120" />
						<odin:gridColumn header="转移基金金额" dataIndex="ead041" width="80" />
						<odin:gridColumn header="错误信息" dataIndex="errorMessage"
							width="200" isLast="true" />
					</odin:gridColumnModel>
					<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>
				</odin:editgrid>
			</odin:tabCont>
		</odin:tab>

		<iframe id="downloadURL" height="0" width="0" src=""></iframe>

	</odin:form>
</odin:base>

<script type="text/javascript">
Ext.onReady(function(){
getCommunityBulwarkAccount(MDParam.param1,getCommunityBulwarkAccountSuccess,null);
getDataDictionary(MDParam.param2,getDataDictionarySuccess,null);
});
</script>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

