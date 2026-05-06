<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位接管信息维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getTakeInfoStub.js"></script>
<script type="text/javascript" src="OrgTakeMaintain.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/orgtakemaintain/SaveAction.do?method=save" method="post">
		<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
	    <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"
				isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
			cellspacing="1">
			<tr bgcolor="#ffffff">
				<td>
				<table>
					<tr>
						<td>
						<odin:groupBox title="单位">
							<table width="100%" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="550" selectFailure="orgSearch" />
							</tr>
		    				</table>		       
						</odin:groupBox>
						</td>
					</tr>
					<tr>
						<td>
						<odin:groupBox title="单位接管信息">
							<table border="0"  width="100%"  cellpadding="0" cellspacing="0">
			  				<tr>
								<odin:select property="eab028" label="社保接管标志" required="true" codeType="EAB028"></odin:select>
								<odin:dateEdit property="aae041" label="接管时间" required="true" format="Ym"></odin:dateEdit>
								<odin:numberEdit property="eab023" label="接管人数" required="true" decimalPrecision="0"></odin:numberEdit>
							</tr>
							<tr>
								<odin:textarea property="aae013" label="备注" rows="6" colspan="6"></odin:textarea>
							</tr>
							</table>
						</odin:groupBox>
						</td>
					</tr>
				</table>
				</td>
			</tr>
		</table>

	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

