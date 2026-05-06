<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getQueryInfoStub.js"></script>
<script type="text/javascript" src="personquery.js"></script>
<script type="text/javascript" src="saveErweimaStub.js"></script>
<script type="text/javascript" src="saveLnStub.js"></script>
<script type="text/javascript" src="saveybLnStub.js"></script>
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
		<table>
			<tr>
				<td width="330"></td><td width="330"></td><td><odin:button handler="printPerson" text="个人社保证明打印"></odin:button></td>
			</tr>
		</table>
		<table>
			<tr>
				<td width="330"></td><td width="330"></td><td><odin:button handler="printHistory" text="历年参保证明打印"></odin:button></td>
			</tr>
		</table>
		<table>
			<tr>
				<td width="330"></td><td width="330"></td><td><odin:button handler="printHistoryyb" text="医保历年参保证明打印"></odin:button></td>
			</tr>
		</table>
		<table>
			<tr>
			 	<td>
					<div style="z-index: -1; position: absolute; left: 200px; top: 150px; width: 150px; height: 150px;">
						<img src="" id="erweima" height="150" width="150"  alt="二维码显示区域">
					</div>
				</td>
			</tr>
		</table>
	</div>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

