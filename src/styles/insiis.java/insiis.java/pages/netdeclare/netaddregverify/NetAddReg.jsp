<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员险种增加申报审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="NetAddReg.js"></script>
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
		<odin:gridSelectColJs name="aaa042" codeType="AAZ289"/>
		 <odin:editgrid property="grid2" autoFill="false" title="险种信息" 
		      width="780" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		 	 <odin:gridDataCol name="cae001" />
		  	<odin:gridDataCol name="aae140"/>
		  	<odin:gridDataCol name="aaa042"/>
		  	<odin:gridDataCol name="aaa030"/>
		  	<odin:gridDataCol name="eaz037"/>
		  	<odin:gridDataCol name="azz001" isLast="true"/>
		  	</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="序列号"  dataIndex="cae001" width="70"/>
			<odin:gridColumn  header="险种编码" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" width="90"/>
		  	<odin:gridColumn  header="险种费率" dataIndex="aaa042" codeType="AAZ289" editor="select" edited="false" width="140" />
		  	<odin:gridColumn  header="参保日期" dataIndex="aac030"  width="120"/>
		  	<odin:gridColumn   header="补缴日期" dataIndex="eaz037" width="120"/>
		  	<odin:gridColumn  header="申报类别" dataIndex="azz001"  width="100" isLast="true"/>
		  	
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


