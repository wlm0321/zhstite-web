<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>修改医保待遇结束时间</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="modifyEndTime.js"></script>
<body>
<odin:base>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/modifyEndTime/SaveAction.do?method=save" method="post">
<odin:groupBox title="医保待遇信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
  <tr>  
	<odin:select property="aae140" label="险种" codeType="AAE140" disabled="true" readonly="true" size="20" />
	<odin:select property="eae020" label="小险种" codeType="EAE020" disabled="true" readonly="true" size="20" />
	<odin:select property="akc021" label="人员类别" codeType="AKC021" disabled="true" readonly="true" size="20" />
  </tr>
  <tr>
 	<odin:dateEdit property="aae030" label="开始时间" disabled="true" readonly="true" size="20" />
 	<odin:dateEdit property="aae031" label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)" required="true" size="21"/>
  </tr>
  <tr>
	<odin:textEdit colspan="6" property="aae013" label="备注"  size="76" />
  </tr>
  <odin:hidden property="ekz004"/>
  <odin:hidden property="aac001"/>
  <odin:hidden property="eac001"/>
  <odin:hidden property="aac003"/>
  <odin:hidden property="aae135"/>
</table>
</odin:groupBox> 
</odin:form>
</odin:base>
</body>
</html>

