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
<script type="text/javascript" src="civiladminreg.js"></script>

</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/civiladmin/civiladminreg/SaveAction.do?method=save" method="post">
<tags:BasicMedNewInfo  onPersonSelected="checkRetrieAdminAudit" />
        <odin:hidden property="aac001" />
        <odin:groupBox title="人员待遇信息">
			<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="akc021" label="医疗人员类别" 
								 codeType="AKC021" filter="aaa102>50 and aaa102<67" onchange="getEae020Info"/>
							<odin:select property="eae020" label="大险种类型" 
								 codeType="EAE020" filter="aaa102 in ('61','62')" readonly="true"/>					    
						</tr>
						<tr>
						<odin:dateEdit property="aae030" label="开始日期" format="Ymd"/>
						<odin:dateEdit property="aae031" label="终止日期" format="Ymd"/>
						</tr>
					</table>
				</odin:groupBox>
				</odin:form>
</odin:base>
</body>
</html>

