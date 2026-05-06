<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>匹配目录备注</title>
<odin:head/>
<odin:MDParam></odin:MDParam>


</head>
 
<body>
 <odin:base>
 <script>
 function save(){
 
 var dto={};
 dto.aae013=document.all.aae013.value;
  window.returnValue=dto;
  window.close();
 }
 </script>
 <odin:groupBox title="备注">
 		        <table>
		               <tr>			 
		              <td colspan="6">   
		              <table>
		           		<tr>	
		              <odin:textEdit property="aae013" label="备注" size="50"  />
		              </tr>			
		        	</table>	
		    		  </td>   			
		               </tr>	
		                 <td align="right" colspan="5"><odin:button text="确定" handler ="save" /></td>	 	
		        </table>	
 </odin:groupBox>

	<script>
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

