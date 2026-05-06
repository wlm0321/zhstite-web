<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭成员信息登记</title>
<odin:head/>
<script type="text/javascript" src="FamilyMemberInfoReg.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="checkModifyPersonStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save"  iconCls="iconToolBarBtnSave"/>
</odin:toolBar>




<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="家庭成员信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	    <tr>
		   	        <odin:hidden property="aac001"/>
		   	        <odin:hidden property="aac0012"/>
		   	        <odin:textEdit property="aac003" label="姓名" readonly="true"/>
		   	        <odin:select property="aac004" codeType="AAC004" label="性别" readonly="true"/>
		   	        <odin:textEdit property="aae135" label="身份证" readonly="true"/>
		   	    </tr>
		   	    <tr>
		   	        <odin:dateEdit property="aac006" label="出生日期"  format="Ymd"/>
		   	        <odin:textEdit property="ifa011" label="工作单位" ></odin:textEdit>
		   	    </tr>
		   	    <tr>
		   	        <odin:select property="aaa156" label="关系" codeType="AAA156" required="true"></odin:select>
		   	        <odin:select property="ifa012" label="目前状况" codeType="IFA012" ></odin:select>
		   	        <odin:select property="ifa003" label="健康状况" codeType="IFA003" ></odin:select>
		   	    </tr>
		   	    <tr>
		   	       <odin:textEdit property="aae005" label="联系电话" required="true"></odin:textEdit>
		   	       <odin:textEdit property="ifa013" label="家庭详细地址" required="true"></odin:textEdit>
		   	    </tr>
		   	    <tr>
		   	      <odin:numberEdit property="aae007" label="邮编" />
		   	       
		   	    </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
</odin:base>

<script>
	Ext.onReady(function(){
		initialize();
	});
</script>
</body>
</html>

