<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>军转干或政调企人员维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="Jzgzdq.js"></script>
<script type="text/javascript" src="getJzgzdqInfoStub.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="C" alt="true"  fn="deleteInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="clear"/>
<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/jzgzdq/SaveAction.do?method=save" method="post">
	<div id="basicinfo">
<table>
	<tr>
		<odin:select property="aab302" codeType="AAB302" required="true" label="主管单位"  />
		<odin:select property="eac176" codeType="EAC176" required="true" label="政调企退休人员" size="12"  />
		<odin:select property="eac175" codeType="EAC175" label="企业军转干部" size="12" />
</tr>
<tr>
	<odin:textarea property="aae006" label="家庭地址" maxlength="100" rows="2" colspan="10" />
</tr>
<tr>
	<odin:textarea property="aae013" label="备注"  maxlength="100" rows="4" colspan="10" />
</tr>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aaz401"/>
<odin:hidden property="aae016"/>
</table>
</div>
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="人员维护信息" collapsible="true"></odin:groupBoxNew>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
		document.all.aaz401.value=0;
		document.all.aae016.value="";
	});
</script>
</body>
</html>

