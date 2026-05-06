<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老报销</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="residentsendowment.js"></script>

</head>

<body>
<odin:base>
	<odin:hidden property="aac001"/>
	<div><tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
		<table width="100%" >
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
		</table>
		<table>
			<tr>
				<td width="330"></td><td width="330"></td><td><odin:button handler="getPersonQueryInfo" text="打印"></odin:button></td>
			</tr>
		</table>
		
	</div>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

