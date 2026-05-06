<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老退休待遇核定</title>
<odin:head/>
<script type="text/javascript" src="dzpzdy.js"></script> 
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>   
<tags:BasicEmpInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/> 
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/> 
	<odin:buttonForToolBar  text="打印6(<U>C</U>)"  handler="doPrint" iconCls="iconToolBarBtnCompute"/> 
	<odin:buttonForToolBar  text="打印7(<U>C</U>)"  handler="doPrint_1" iconCls="iconToolBarBtnCompute"/> 
</odin:toolBar>
  
</odin:base>
</body>
</html>

<tags:SysParam/>
<tags:SysCalControl/>

