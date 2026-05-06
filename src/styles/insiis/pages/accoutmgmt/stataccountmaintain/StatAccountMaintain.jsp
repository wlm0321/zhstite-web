<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>统帐前帐户维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="StatAccountMaintain.js"></script>
<script type="text/javascript" src="getPersonAccInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清空(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="getAccInfo" onPersonCleared=""/>
<odin:form
		action="/com/insigma/siis/local/module/accoutmgmt/stataccountmaintain/SaveAction?method=save"
		method="post">
	<odin:groupBox title="人员帐户信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:textEdit property="aaz117" label="个人账户年度台帐ID" readonly="true" value="0"></odin:textEdit>
			<odin:select property="aaa119" label="账户类型" codeType="AAA119"></odin:select>
			<odin:hidden property="aac001"/>
			 <odin:textEdit property="aae001" label="年度"></odin:textEdit>
		</tr>
		<tr>
		    <odin:textEdit property="aic080" label="本年实缴缴费基数和"></odin:textEdit>
		    <odin:textEdit property="aic079" label="本年缴费月数"></odin:textEdit>
		</tr>
		</table>
	</odin:groupBox>

	<odin:gridSelectColJs name="aaa119" codeType="AAA119"></odin:gridSelectColJs>
	<odin:editgrid property="ic02" title="统帐前帐户维护" width="780"
			height="370" autoFill="false" rowDbClick="doubleclick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz117"/>
				<odin:gridDataCol name="aaa119"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aae001"/>
				<odin:gridDataCol name="aic080"/>
			    <odin:gridDataCol name="aic079" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="个人账户年度台帐ID" width="150"
					dataIndex="aaz117" edited="false"/>
			    <odin:gridColumn  header="账户类型" width="100"
					dataIndex="aaa119" edited="false" editor="select"/>
				    <odin:gridColumn dataIndex="aac001" header="人员ID"  width="100"
				    edited="false" hidden="true"/>
				<odin:gridColumn dataIndex="aae001" header="年度"  width="100"
				    edited="false"/>
				    	<odin:gridColumn dataIndex="aic080" header="本年实缴缴费基数和"  width="100"
				    edited="false"/>
				    	<odin:gridColumn dataIndex="aic079" header="本年缴费月数"  width="100"
				    edited="false" isLast="true"/>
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

