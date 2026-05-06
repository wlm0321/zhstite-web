<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员续保申报审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="saveFailStub.js"></script>
<script type="text/javascript" src="getApplyInfoStub.js"></script>
<script type="text/javascript" src="checkMSGStub.js"></script>
<script type="text/javascript" src="netdeclarepersonverify.js"></script>

</head>
<body>
<odin:base>

	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />

		<odin:buttonForToolBar text="清空" handler="clear" />
		<odin:buttonForToolBar text="查询" handler="getInfo" />
		<odin:buttonForToolBar text="审查" handler="check" />
		<odin:buttonForToolBar text="审核不通过(<u>V</S>)" handler="saveFail"
			iconCls="iconToolBarBtnSave" />
		<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)"
			handler="onSave" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<odin:form
		action="/com/insigma/siis/local/module/netdeclare/netdeclarepersonverify/SaveAction.do?method=save"
		method="post">
		<table>
			<tr>
				<td height="1">&nbsp;</td>
			</tr>
			<tr>
				<odin:select property="type" label="参保/停保"  data="['1','参保'],['3','停保']"></odin:select>
			</tr>
		</table>
		

		<odin:gridSelectColJs name="aac009" codeType="AAC009" />
		<odin:gridSelectColJs name="aac005" codeType="AAC005" />
		<odin:gridSelectColJs name="aac013" codeType="AAC013" />

		<odin:editgrid property="grid"
			autoFill="false" title="待审核列表" rowDbClick="doDbClick" width="780"
			height="400" isFirstLoadData="true">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="msg" />
				<odin:gridDataCol name="flag" />
				<odin:gridDataCol name="id" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aae135" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="type" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="30" dataIndex="check"
					gridName="grid1" editor="checkbox" edited="true" />
				<odin:gridColumn header="提示信息" dataIndex="msg" width="100" />
				<odin:gridColumn dataIndex="flag" hidden="true" />
				<odin:gridColumn dataIndex="id" hidden="true" />
				<odin:gridColumn header="人员内码" dataIndex="aac001" hidden="true" />
				<odin:gridColumn header="社保编码" dataIndex="eac001" width="60" />
				<odin:gridColumn header="姓名" dataIndex="aac003" width="60" />
				<odin:gridColumn header="身份证" dataIndex="aae135" width="140" />
				<odin:gridColumn header="选择档次" dataIndex="aaz289" width="80" />
				<odin:gridColumn header="申报日期" dataIndex="aae036" width="80" />
				<odin:gridColumn header="备注" width="140" dataIndex="type"
					edited="true" editor="text" isLast="true" />

			</odin:gridColumnModel>
			<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
		</odin:editgrid>

	</odin:form>
	<script>
	Ext.onReady(function(){
	   var aaz001="";
	});
</script>
</odin:base>
</body>
</html>


