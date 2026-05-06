<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Policynotice.js"></script>


</head>

<body>
<odin:base>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="发 送(<U>S</U>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:form
		action="/com/insigma/siis/local/module/shortmessageplatform/policynotice/SaveAction.do?method=save"
		method="post">
		<table width="100%">
			<tr>
				<td><odin:groupBox title="政策信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />

						<tr>
							<odin:textEdit property="fbdw" label="政策发布单位：" required="true"
								value="义乌人劳社保局" readonly="true"  />
								
								
							<odin:textEdit property="sourceaddr" label="政策发布专用号码："
								required="true" value="106573079933" readonly="true"  />
									
								
						</tr>
					
						<tr>
							<odin:textarea property="aae013" label="政策内容：" rows="8" 
								colspan="6" value="" cols="125" onchange="aae013change()" />
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<odin:hidden property="content"/>
		</table>
	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl />

