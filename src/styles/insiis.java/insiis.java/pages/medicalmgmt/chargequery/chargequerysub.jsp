<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>诊疗目录维护</title>
<odin:head/>
</head>
 
<body>
<odin:base>


<script type="text/javascript" src="chargequerysub.js"></script>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/chargequerysub/SaveAction.do?method=save" method="post">

<br>
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	<tr> 
	    
		<odin:textEdit property="akb070" label="诚信金扣款金额 "  />
		<odin:textEdit property="akb071" label="阳光医保审核扣款金额 " />
		
   	</tr> 
   <tr>
		<odin:textEdit property="ekb020" label=" 审核扣款金额  " />  
		<odin:textEdit property="ekb027" label=" 调整金额  " />  
	</tr>
	
     <odin:hidden property="aaa027"/>	
     <odin:hidden property="aaz273"/>
     
   



</table>

<br>
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="修改" handler ="save1"  property="s1" /></td>
   </tr>
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		doInitWin();
	});
</script>
 
</odin:base>
</body>
</html>
<tags:SysParam/>

