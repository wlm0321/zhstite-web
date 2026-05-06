<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
 String aac001 = request.getParameter("aac001");
%>   
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇情况</title>
<odin:head/> 
</head>
 
<script type="text/javascript" src="BenefitConfirmTreatment.js"></script>
<script type="text/javascript" src="getEae003Stub.js"></script>


<body>
<odin:base>



<table align="center" >
<odin:gridSelectColJs name="eae003" codeType="EAE003"></odin:gridSelectColJs>
<odin:editgrid  autoFill="false" property="grid1" title="待遇情况"  height="500" width="460">
<odin:gridDataModel >
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="eae003" />
  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="姓名" dataIndex="aac003"  edited="false" width="120"/>
  <odin:gridColumn  header="身份证" dataIndex="aae135" edited="false" width="120"/>
  <odin:gridColumn  header="待遇情况" dataIndex="eae003"  edited="false" codeType="EAE003" width="120"/>
  <odin:gridColumn  header="金额" dataIndex="aae019"  width="100" isLast="true"/>
</odin:gridColumnModel>	
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>
</odin:editgrid>
</table>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="200"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>   
    <td width="40"><odin:button text="继续" handler ="cancel" /></td>
    <td width="40"><odin:button text="取消" handler ="doPrint" /></td>
   </tr>
</table> 

<odin:hidden property="aac001"/>
</odin:base>
<script>
	Ext.onReady(function(){
	    var obj = window.dialogArguments;
	    document.all.aac001.value = '<%=aac001%>';
	    eae003();
				
	});
	
</script>
</body>
</html>

