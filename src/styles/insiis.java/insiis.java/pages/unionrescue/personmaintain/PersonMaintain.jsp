<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>工会互助人员维护</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PersonMaintain.js"></script>
<body>
<odin:base>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="doSave"></odin:keyMapItem>
	<odin:keyMapItem key="U" alt="true" fn="doUpdate"></odin:keyMapItem>
	<odin:keyMapItem key="D" alt="true" fn="doDelete" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit"/>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:separator />
	<odin:buttonForToolBar  text="新增(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="修改(<U>U</U>)" handler="doUpdate" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="删除(<U>D</U>)"  handler="doDelete" iconCls="iconToolBarBtnRemove"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/unionrescue/personmaintain/DoSaveAction.do?method=doSave" method="post">
<odin:groupBox title="体检信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
  <tr>
	 <odin:textEdit property="aae001" label="年度" required="true" maxlength="4" size="15" onchange="aae001Change()"/>
	 <odin:select property="aab301" label="所属区" codeType="AAB301" required="true" filter="aaa102 in('330400', '330402', '330411', '330403')" size="15"/>
	 <odin:select property="eac184" label="特殊人员标识" codeType="EAC184" size="15" required="true" />
   </tr>
   <tr>
	 <odin:textEdit colspan="8" property="aab004" label="工作单位" required="true" size="65" />
   </tr>
 <tr>
    <odin:textEdit colspan="8" property="aae013" label="备注"  size="65" />
 </tr>
	 <odin:hidden property="aaz308"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="eac001"/>
	 <odin:hidden property="aae135"/>
	 <odin:hidden property="aac003"/>
	 <odin:hidden property="aae001_old"/>
	 <odin:hidden property="flag"/>
</table>
</odin:groupBox>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
		var date =SysParam.sysdate;
		document.all.aae001.value=date.format('Y')+1;
	});
</script>
<tags:SysParam/>
</body>
</html>

