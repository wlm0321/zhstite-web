<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>病种选择</title>
<odin:head/>

</head>
<script type="text/javascript" src="ChooseDiseases.js"></script>
<script type="text/javascript" src="getPaidDiseasesStub.js"></script>
<script type="text/javascript" src="getKa27Stub.js"></script>

<body>
 <odin:base>
 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/paybydisease/SaveAction.java?method=save">
 <odin:groupBox title="病种选择">
 		        <table>
 		        <odin:hidden property="aaz308"/>
			  	<odin:hidden property="aaz217"/>
			  	<odin:hidden property="aaz216"/>
			  	<odin:hidden property="aae283"/>
			  	<odin:hidden property="aaz321"/>
			    <odin:hidden property="aaz322"/>
			    <odin:hidden property="flag"/>
		           <tr>
		                 
		              <odin:select property="aka120" codeType="AKA120_BZ" label="病种选择" onchange="chooseSurgerys" required="true" size="16"/>
		              <odin:select property="ake001" codeType="AKE001_BZ" label="手术选择" onchange="chooseDiseases" required="true" size="16"/>
		          	  <odin:textEdit property="eke008" label="支付标准" readonly="true" size="16"/>
		    	   			
		           </tr>
		           <tr>
   	 				 <odin:textEdit property="aae013" label="备注" colspan="6" maxlength="100" size="50"  /> 
   				   </tr>	
		        </table>	
 </odin:groupBox>
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="新增" handler ="doSave" property="cxobj" /></td>
    <td width="40"></td>
    <td width="40"><odin:button text="修改" handler ="update" /></td>
    <td width="40"></td>
    <td width="40"><odin:button text="取消" handler ="cancel" /></td>
   </tr>
</table>
 </odin:form>

	<script>
	Ext.onReady(function(){	
		document.all.aaz308.value='<%=request.getParameter("aaz308")%>';
		document.all.aaz217.value='<%=request.getParameter("aaz217")%>';
		document.all.aaz216.value='<%=request.getParameter("aaz216")%>';
		document.all.aae283.value='<%=request.getParameter("aae283")%>';
		getPaidDiseases1();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

