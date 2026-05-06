<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务交接单</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DeliveryReceipt.js"></script>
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
 
	<odin:form action="/com/insigma/siis/local/module/insuredmgmt/deliveryreceipt/SaveAction.do?method=save"

		method="post">
		<div id="basicinfo">
		<table>
			<tr>
				<odin:textEdit property="eca001" label="移交人" required="true"></odin:textEdit>
				<odin:select property="eab009" label="移交鎮（街道）" codeType="EAB009" required="true"></odin:select>
			</tr>
			<tr>
				<odin:textEdit property="eca002" label="接收人" ></odin:textEdit>
				<odin:select property="eca003" label="接收处室" codeType="ECA003" required="true"></odin:select>
				<odin:numberEdit property="eca005" label="业务受理件数" required="true"></odin:numberEdit>
			</tr>
			<tr>
				<odin:textEdit property="eca004" label="业务受理单号" required="true" size="" colspan="4"></odin:textEdit>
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


