<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>工伤保险待遇拨付单</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="socialization.js"></script>
<script type="text/javascript" src="toxmlStub.js"></script>
<style type="text/css">
.redbackgroundcolor {
	background-color: #C4FFFF;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>
</head>
<body>

<odin:base>
<div>
  	<table>
  		<tr>
  			<odin:dateEdit property="aae002" label="业务年月" format="Ym"></odin:dateEdit>
  			<td width="10"></td>
  			<td><odin:button handler="selectLC" text="查询"></odin:button></td>
  			<td width="10"></td>
  			
  		</tr>
  		
  	</table> 
</div>		
</odin:base>

</body>
</html>
<tags:SysCalControl/>

