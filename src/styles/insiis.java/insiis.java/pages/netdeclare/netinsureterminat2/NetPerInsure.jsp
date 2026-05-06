<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员中断</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="NetPerInsure.js"></script>
<script type="text/javascript" src="getRegInfoStub.js"></script>
</head>
<body>
<odin:base>
	
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>		
		<odin:gridSelectColJs name="aae140" codeType="AAE140"/>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"/>
		 <odin:editgrid property="grid2" autoFill="false" title="险种信息" 
		      width="780" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		  	<odin:gridDataCol name="aae140"/>
		  	<odin:gridDataCol name="aaz289"/>
		  	<odin:gridDataCol name="aac030" isLast="true"/>
		  	</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
			<odin:gridColumn  header="险种编码" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" width="90"/>
		  	<odin:gridColumn  header="险种费率" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" width="160" />
		  	<odin:gridColumn  header="参保日期" dataIndex="aac030"  width="120" isLast="true"/>		  	
		 </odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
		</odin:editgrid>
		
<script>
	
</script>
</odin:base>
</body>
</html>


