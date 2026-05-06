<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位浮动费率参数维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OrgFloatFeeMaintain.js"></script>
<script type="text/javascript" src="getOrgFloatFeeInfoStub.js"></script>
<script type="text/javascript" src="loadStub.js"></script>
<script type="text/javascript" src="getFloatFeeByAaz001Stub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/orgfloatfeemaintain/SaveAction?method=save" method="post">
	 <table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
		<odin:buttonForToolBar text="保存(<u>S</u>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="单位浮动费率参数维护">
		<table border="0" id="myform1" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="eab020" label="浮动费率ID" 
					readonly="true" value="0"></odin:textEdit>
				<tags:BasicCorpInfoSimple/>
			    <odin:hidden property="flag" value="0" name="orgFloatFeeMaintainForm" />
			</tr>
			<tr>
			    <odin:textEdit property="eab015" label="浮动费率" required="true"></odin:textEdit>
				<odin:dateEdit property="aae030" label="开始时间"></odin:dateEdit>
				<odin:dateEdit property="aae031" label="结束时间"></odin:dateEdit>
			</tr>
		</table>
	</odin:groupBox>

	<odin:editgrid property="ab04" title="单位浮动费率参数" width="780"
		height="385" autoFill="false" rowDbClick="doubleclick">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="eab020" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="eab015" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae031" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="浮动费率ID" width="100"
				dataIndex="eab020" edited="false" />
			<odin:gridColumn header="组织ID" width="100" dataIndex="aaz001"
				edited="false" />
			<odin:gridColumn header="浮动费率" width="100" dataIndex="eab015"
				edited="false" />
			<odin:gridColumn header="开始时间" width="100" dataIndex="aae030"
				edited="false" />
			<odin:gridColumn header="结束时间" width="100" dataIndex="aae031"
				edited="false" isLast="true" />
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



