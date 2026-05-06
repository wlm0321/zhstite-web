<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>房屋信息登记</title>
<odin:head/>
<script type="text/javascript" src="HouseInfo.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save"  iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="房产信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	   <tr>
		   	   		<odin:numberEdit property="aae019" label="房产价值(万元)" decimalPrecision="2" maxlength="16"></odin:numberEdit>
		   	   </tr>
		   	   <tr>
		   	        <odin:textarea property="hkc307" label="坐落地址" colspan="6" required="true"></odin:textarea>
		   	   </tr>
		   	   <tr>
		   	        <odin:textarea property="hkc308" label="房屋类型" colspan="6"></odin:textarea>
		   	   </tr>
		   	   <tr>
		   	        <odin:textarea property="hkc058" label="房产用途" colspan="4" required="true"></odin:textarea>
		   	   </tr>
		   	   <tr>
		   	        <odin:textarea property="hkc331" label="面积" colspan="4" required="true"></odin:textarea>
		   	   </tr>
		   	   <tr>
		   	        <odin:textarea property="hkc332" label="房产产权人" colspan="4" required="true"></odin:textarea>
		   	   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
</odin:base>
</body>
</html>

