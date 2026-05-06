<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休二乙补拨申请</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkInfoStub.js"></script>
<script type="text/javascript" src="checkPeopleStub.js"></script>
<script type="text/javascript" src="HrEnterAccount.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script> 

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br>
<br>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" />

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="com/insigma/siis/local/module/medicalmgmt/hrenteraccount/SaveAction.do?method=save" method="post">
<odin:groupBox title="补拨金额输入">
			<table border="0" id="myform" align="center" width="96%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>   
				 <odin:textEdit property="eke083" label="划入金额" onchange="changeAkb0811()"/> 
				 <td></td>
				 <td></td>
				 <td></td>
				 <td></td>
				 <odin:hidden property="aac001"/>
			     <odin:hidden property="aac003"/>
			   </tr> 
			</table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

