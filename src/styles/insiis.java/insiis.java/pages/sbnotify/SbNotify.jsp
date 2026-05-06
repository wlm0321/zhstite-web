<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>社保发送报体</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />

<script type="text/javascript" src="SbNotify.js"></script>

</head>
<body>
<odin:base>
	
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>		
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="onSave" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/taxmanager/sbnotify/SaveAction.do?method=save" method="post">
		<odin:groupBox title="通知信息">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple  dispWidth="540" selectFailure="orgSearch" selectSuccess="getOrgInfo"/>
				</tr>
				<tr>
				  <odin:hidden property="sbbm"/>
				   <odin:textEdit property="bt" label="标题" colspan="6" width="685" maxlength="100"/>
		        </tr>
		        <tr>
				   <odin:textarea property="tzgsnr" label="通知告示内容" rows="8" colspan="8" maxlength="100"/>
		        </tr>
			</table>
			
		</odin:groupBox>
	</odin:form>
<script>
	
</script>
</odin:base>
</body>
</html>


