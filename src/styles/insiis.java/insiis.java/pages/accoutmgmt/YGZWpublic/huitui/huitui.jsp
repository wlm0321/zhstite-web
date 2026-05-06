<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>通用申报</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="huitui.js"></script>
<script type="text/javascript" src="huituiStub.js"></script>
<script type="text/javascript" src="huituijfStub.js"></script>
<script type="text/javascript" src="zuifeiStub.js"></script>
</head>
<body>
<odin:base>
 


<br>
<br>

<odin:groupBox title="业务类型信息" property="groupBox">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="opseno" label="业务流水号"></odin:textEdit>
     <td><odin:button handler="tj" text="回退"></odin:button></td>
      <td><odin:button  handler="tjjf" text="回退给付"></odin:button></td>
   </tr>
   <tr>
   	<odin:textEdit property="projid" label="办件ID"></odin:textEdit>
   	<td><odin:button handler="zf" text="作废"/></td>
   </tr>
</table>
</odin:groupBox>

</odin:base>
</body>
</html>

