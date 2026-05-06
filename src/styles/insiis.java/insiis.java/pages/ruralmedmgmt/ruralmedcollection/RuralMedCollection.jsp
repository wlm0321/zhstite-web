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
<title>年度缴费数据生成</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedCollection.js"></script>
</head>
<body>
<odin:base>
	<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedcollection/SaveAction.do?method=save">
		<br><table><tr><td height="8"></td></tr></table>
		<tags:ShortcutKey/>
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar isLast="true" text="生成(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<odin:groupBox title="">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year%>" readonly="true"></odin:dateEdit>
				<odin:select property="eab009" label="镇街" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'"></odin:select>
			</tr>
		</table>
		</odin:groupBox>
		<odin:groupBox title="大额">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aae022_dae" label="个人缴纳" width="100"></odin:textEdit>		
				<odin:textEdit property="aae026_dae" label="镇街补助" width="100"></odin:textEdit>
				<odin:textEdit property="aae024_dae" label="市补助"  width="100"></odin:textEdit>
				<odin:textEdit property="aae028_dae" label="市补助个人" width="100"></odin:textEdit>
			</tr>
		</table>
		</odin:groupBox>
		<odin:groupBox title="小额">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aae022_xiaoe" label="个人缴纳" width="100"></odin:textEdit>			
				<odin:textEdit property="aae026_xiaoe" label="镇街补助" width="100"></odin:textEdit>
				<odin:textEdit property="aae024_xiaoe" label="市补助" width="100"></odin:textEdit>
				<odin:textEdit property="aae028_xiaoe" label="市补助个人" width="100"></odin:textEdit>
			</tr>
		</table>
		</odin:groupBox>
	</odin:form>
</odin:base>
</body>
</html>

