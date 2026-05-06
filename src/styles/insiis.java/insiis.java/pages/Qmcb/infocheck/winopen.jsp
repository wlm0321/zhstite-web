<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员信息勘误</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:groupBox title="勘误提示">
	<table title="勘误提示">
		<tr> 
		<odin:select property="aae148" label="勘误类型" codeType="KWLX" readonly="true" width="300"></odin:select>
		<odin:dateEdit property="aae150" label="经办时间" readonly="true"width="300"></odin:dateEdit>
		</tr>
		<tr>
		<odin:textEdit property="aae149" label='勘误备注' readonly="true" width="700" colspan="4"></odin:textEdit>
		</tr>
	</table>
	</odin:groupBox>
<odin:groupBox title="勘误信息">
	<table title="勘误信息">
		<tr>
		<odin:textEdit property="aac003" label="姓名" readonly="true" width="300"></odin:textEdit>
		<odin:textEdit property="aae135" label="社会保障号" readonly="true" width="300"></odin:textEdit>
		</tr>
		<odin:select property="aac004" label="性别" codeType="aac004" readonly="true" width="300"></odin:select>
		<odin:select property="ywjbd" label="业务经办地" readonly="true" width="300"></odin:select>
		<tr>
		<odin:select property="xtjd" label="系统节点" readonly="true" width="300"></odin:select>
		<odin:select property="kwbj" label="勘误标记" readonly="true" width="300"></odin:select>
		</tr>
		<tr>
		<odin:textEdit property="lxr" label="联系人" readonly="true" width="300"></odin:textEdit>
		<odin:textEdit property="eac001" label="联系方式" readonly="true" width="300"></odin:textEdit>
		</tr>

	</table>
</odin:groupBox>
<script>
Ext.onReady(function(){
	var oweData = window.dialogArguments;	
	odin.setSelectValue("aae148",oweData.get("aae148"));
	odin.setSelectValue("aac004",oweData.get("aac004"));
	odin.setSelectValue("ywjbd","嘉兴市市本级");
	odin.setSelectValue("xtjd","嘉兴市本级多险合一系统");
	odin.setSelectValue("kwbj","无");
	document.all.lxr.value="无";
	document.all.aae149.value=oweData.get("aae149");
	document.all.aae150.value=oweData.get("aae150");
	document.all.aac003.value=oweData.get("aac003");
	document.all.aae135.value=oweData.get("aae135");
	document.all.eac001.value=oweData.get("eac001");	
	
	});
</script> 
</odin:base>
</body>
</html>

