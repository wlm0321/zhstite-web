<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String eab001 = request.getParameter("eab001");
	String date = com.insigma.siis.local.util.DateUtil.sysDateToNum().toString();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>个人参保登记</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PerInsureReg.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="getCollectionParaStub.js"></script>
<script type="text/javascript" src="checkOldRegStub.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Z" alt="true"  fn="remove" ></odin:keyMapItem>
	<odin:keyMapItem key="X" alt="true"  fn="sure" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:buttonForToolBar text="放弃(<U>Z</U>)" handler="remove" iconCls="iconToolBarBtnRemove"></odin:buttonForToolBar>
	<odin:buttonForToolBar isLast="true" text="确定(<U>X</U>)" handler="sure" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtransinsurereg/SaveAction.do?method=save" method="post">
<odin:groupBox>
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		
		<tr>
			<odin:textEdit property="eac001" label="手册编号" width="140" readonly="true"></odin:textEdit>
			<tags:BasicCorpInfoSimple dispWidth="212" />
			<odin:hidden property="aac001"/>
		</tr>
		<tr>
			<odin:textEdit property="aae135" label="身份证" required="true" width="140" onchange="CheckIdCard()"/>
			<odin:textEdit property="aac003" label="姓名" maxlength="50" required="true" width="140"/>		
			<odin:select property="aac004" label="性别" required="true" codeType="AAC004" width="128"/> 
		</tr>
		<tr>
			<odin:hidden property="aac005" value="1" />			
			<odin:dateEdit property="aac006" label="出生日期" required="true" format="Ymd" width="140"/>
			<odin:dateEdit property="aac033" label="被征地时间" width="140" format="Ymd" value="<%=date%>"></odin:dateEdit>
		</tr>
		<tr>
			<odin:select property="aaz289" label="缴费档次" width="140" required="true" onchange="getCollection"></odin:select>
			<odin:textEdit property="total" label="缴费总额" width="140" readonly="true"></odin:textEdit>
			<odin:textEdit property="person" label="其中个人缴纳" width="128" readonly="true"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae007" label="邮政编码" value="322000" maxlength="6" width="140"/>
			<odin:textEdit property="aae006" label="地址" maxlength="100" colspan="4" width="370"/> 
		</tr>
		<tr>
			<odin:textEdit property="aae005" label="联系电话" maxlength="13" width="140"/>
			<odin:textEdit property="aae013" label="备注" maxlength="100" colspan="6" width="370"/>
		</tr>
	</table>
</odin:groupBox>
</odin:form>
<script>
	Ext.onReady(function(){
		MDParam = window.dialogArguments;
		document.all.eab001.value = '<%=eab001%>';
		eab001Change();
		
		odin.loadDataForSelectStore('aaz289','AAZ289',"15",null);
		odin.setSelectValue('aaz289', "1501");
		getCollection();
	});
</script>
</odin:base>
</body>
</html>

