<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>报销业务受理信息</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BusinessHear.js"></script>
</head>
<body>
<odin:base>
	<br>
	<table>
		<tr>
			<td height="8"></td>
		</tr>
	</table>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="保存(<u>S</u>)" isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
 
	<tags:BasicEmpInfo onPersonSelected="query" onPersonCleared=""/>
	<odin:form action="/com/insigma/siis/local/module/insuredmgmt/businesshear/SaveAction.do?method=save"

		method="post">
		<div id="basicinfo">
		<table>
			<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo"  dispWidth="480"/>
			
			<odin:hidden property="aac001"/>
			<odin:hidden property="aac003"/>
			<odin:hidden property="aae135"/>
			<odin:hidden property="eac001"/>
			<tr id="tr1">
				<odin:select property="slywxm" label="受理业务项目" editor="false" data="['0', '人员账户处理'],['1', '缴费基数调整'],['2', '缴费年限认定'],['3', '特殊补缴'],['4', '221文件补缴'],['5', '养老、医疗转入'],['6', '在职转退休']" onchange="change" required="true"/>
			</tr>
			<tr id="tr2">
				<odin:textarea property="tjcl" label="提交材料" colspan="4"  rows="5" required="true"></odin:textarea>
			</tr>
			<tr>
				<odin:textEdit property="aae0053" label="申报人联系电话"></odin:textEdit>
				<odin:numberEdit property="aae005" label="受理人联系电话"></odin:numberEdit>
			</tr>
			<tr>
				<odin:textEdit property="bz" label="备注"></odin:textEdit>
			</tr>
		</table>
		</div>
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox"
			title="业务受理信息" collapsible="true" />
	</odin:form>
	<script>
	Ext.onReady(function(){	
	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />


