<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位性质参保险种对应关系维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OrgInsRelationMaintain.js"></script>
<script type="text/javascript" src="getOrgInsRelationStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/orginsrelationmaintain/SaveAction?method=save" method="post">
	 <table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
       </table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询(<u>Q</u>)" handler="getInsInfo" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar  text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="单位性质参保险种对应维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aab019" label="单位性质" codeType="AAB019"></odin:select>
				<odin:select property="aae140" label="险种" codeType="AAE140"></odin:select>		
			</tr>
			<tr>
				<odin:select property="aaz289" label="征缴规则参数" codeType="AAZ289"  onfocus="filter()"></odin:select>
				<odin:select property="aab033" label="征收方式" codeType="AAB033"></odin:select>
				<td>
					<odin:checkbox property="eaa018_check" label="默认选中"></odin:checkbox>
				</td>
			</tr>
			<tr>
				<odin:hidden property="eaa018"/>
				<odin:hidden property="eaa017" value="0" />
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	<odin:grid property="ea01"  width="782" height="360"  rowDbClick="doubleclick" title="单位性质参保险种对应维护------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="eaa017"></odin:gridDataCol>
			<odin:gridDataCol name="aae140"></odin:gridDataCol>
			<odin:gridDataCol name="eaa018" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="eaa017" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" header="险种" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" header="征缴规则参数" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab033" header="征收方式" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaa018" header="默认选中" editor="checkbox" edited="false" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

