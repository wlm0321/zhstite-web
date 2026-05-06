<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>大学生终止</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="UndergraduateinsureTerminate.js"></script>
<script type="text/javascript" src="getInsureInfoStub.js"></script>

</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/undergraduatemgmt/undergraduateinsureterminate/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table width="100%">
		<tr>
			<td>
			<odin:groupBox title="大学生参保终止">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
						<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
					</tr>
					<tr>
						<odin:hidden property="aac001"/>
						<odin:hidden property="aaz159"/>
						<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
						<odin:textEdit property="aae135" label="身份证号" readonly="true"></odin:textEdit>
						<odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"></odin:select>
					</tr>
					<tr>
						<odin:textEdit property="eac117" label="系" readonly="true"></odin:textEdit>
						<odin:textEdit property="eac118" label="年级" readonly="true"></odin:textEdit>
						<odin:textEdit property="eac119" label="班级"  readonly="true"></odin:textEdit>
						
					</tr>
					<tr>
						<odin:select property="aae160" label="终止原因" codeType="AAE160" filter="aaa102 in ('271','272')"></odin:select>
						<odin:dateEdit property="aae035" label="终止时间" format="Ymd"></odin:dateEdit>
					</tr>
				</table>
			</odin:groupBox>
			</td>
		</tr>
	</table>
</odin:form>
</odin:base>
</body>
</html>

