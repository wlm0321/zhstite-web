<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>财务基金到账登记</title>
<odin:head />
<script type="text/javascript" src="financeregister.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	<odin:form
		action="/com/insigma/siis/local/module/injurymgmt/benefitconfirm/SaveAction.do?method=save"
		method="post">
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
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
				handler="save" iconCls="" />
		</odin:toolBar>
		<table width="98%" align="center">
			
			
			<tr>
				<td><odin:groupBox title="基金金额信息">
					<table width="100%" cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="aae0091" label="社保收入户" required="true" />
							<odin:dateEdit property="aae0021" label="费款所属期" format="Ym"
								required="true" />
							<odin:numberEdit property="ss1" label="失业基金收入" required="true" />
						</tr>
						<tr>
							<odin:textEdit property="aae0111" label="经办人" required="true"></odin:textEdit>
							<odin:dateEdit property="aae0361" label="经办时间" required="true"></odin:dateEdit>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			
			
		</table>
	</odin:form>
</odin:base>
</body>
</html>

