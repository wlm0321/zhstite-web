<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<odin:head/>
</head>
<script>
   function getAaz001(response){  
       window.parent.eab001_from1.value=response.data.eab001;
       window.parent.aae044_from1.value=response.data.aae044;
       window.parent.aaz001_from1.value=response.data.aaz001;
       
       checkOrganizationIsLackOfCharge(response.data.aaz001,checkOrganizationIsLackOfChargeSuccess,checkOrganizationIsLackOfChargeFail)
       window.parent.getPersonInfo();
   }
   function checkOrganizationIsLackOfChargeSuccess(response){
       if(response.data){
          alert("原单位存在欠费，不允许做人员的批量转移");
          window.parent.qianfeiFlag.value=true;
          return false;
       }
   }
   function checkOrganizationIsLackOfChargeFail(response){
       odin.showErrorMessage(response);
   }
</script>
<script type="text/javascript" src="checkOrganizationIsLackOfChargeStub.js"></script>
<body>
<form name="org">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr>
           <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="getAaz001"/>
	   </tr>
    </table>
</form>   
</body>
</html>


