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
		   	        <odin:hidden property="eac001"/>
		   	        <odin:textEdit property="aac003" label="姓名" readonly="true"/>
		   	        <odin:select property="aac004" codeType="AAC004" label="性别" readonly="true"/>
		   	        <odin:textEdit property="aae135" label="身份证" readonly="true"/>
		   	    </tr>
		   	    <tr>
		   	        
		   	        <odin:select property="hkc023" label="与申请家庭关系" required="true" editor="false" codeType="HKC023"></odin:select>
		   	        <odin:select property="hkc072" label="与户主关系" required="true" editor="false" codeType="AAE144"></odin:select>
		   	        <odin:dateEdit property="aac006" label="出生日期"  onchange="calcAge()" onkeydown="doTab(this)" onblur="doTime(this)"/>
		   	    </tr>
		   	    <tr>
		   	       <odin:numberEdit property="age" label="年龄"></odin:numberEdit>
		   	       <odin:select property="hkc073" label="户口性质" editor="false" codeType="HKC073" required="true"></odin:select>
		   	       <odin:hidden property="hkc026" />
		   	       <odin:select property="hkc029" label="特殊类别" editor="false" codeType="HKC029" required="true"></odin:select>
		   	    </tr>
		   	    <tr>
		   	       <odin:select property="hkc025" label="职业状态" editor="false" codeType="HKC025" required="true"></odin:select>
		   	       <odin:select property="hkc027" label="婚姻状态" editor="false" codeType="AAC017" required="true"></odin:select>
		   	       <odin:select property="hkc028" label="健康状态" editor="false" codeType="HKC028" required="true" onchange="changeHKC028"></odin:select>
		   	       
		   	    </tr>
		   	    <tr>
		   	     	<td colspan="6">
		   	    	<table id="div_table" style="display:none;">			   	 	
			   	 	
					 <tr>
				 		<odin:textEdit property="hkc167" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;残疾证号" required="true"></odin:textEdit>
				 		<odin:select property="hkc168" codeType="HKC168" label="&nbsp;&nbsp;&nbsp;残疾等级" editor="false" size="24" required="true"></odin:select>
				 		<td></td>
				 		<td></td>
					 </tr>
			   	 	 </table>
			   	 	 </td>
		   	    </tr>
		   	    <tr>
		   	       <odin:select property="aac011" label="文化程度" editor="false" codeType="AAC011" required="true"></odin:select>
		   	       <odin:select property="hkc030" label="政治面貌" editor="false" codeType="HKC030" required="true"></odin:select>
		   	    </tr>
		   	    <tr>
		   	       <odin:numberEdit property="hkc031" label="月收入" decimalPrecision="2" required="true"></odin:numberEdit>
		   	       <odin:textEdit property="aae044" label="工作单位" ></odin:textEdit>
		   	       <odin:hidden property="hkc032" />
		   	       
		   	    </tr>
		   	    <tr>
		   	       <odin:select property="hkc034" label="是否享受医保" editor="false" codeType="HKC034" required="true"></odin:select>
		   	       <odin:select property="hkc033" label="医保类型" editor="false" codeType="HKC033" required="true" onchange="changgeHkc033"></odin:select>
		   	       <odin:textEdit property="eac149" label="医保卡号" maxlength="50" required="true"></odin:textEdit>
		   	    </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
</odin:base>
</body>
</html>

