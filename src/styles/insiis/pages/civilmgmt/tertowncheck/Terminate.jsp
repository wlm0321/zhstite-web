<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001"); 

%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政退保</title>
<odin:head/>
<script type="text/javascript" src="Terminate.js"></script>
<script type="text/javascript" src="takeInfoStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/tertowncheck/SaveAction.do?method=save" method="post">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="审核" handler="audit" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table width="98%" align="center" >
<tr><td>
	<odin:groupBox title="退保人基本信息">
	     <table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	    <tr>
		   	    	<odin:textEdit property="aac003" label="姓名" disabled="true"></odin:textEdit>
		   	    	<odin:textEdit property="aae135" label="身份证" disabled="true"></odin:textEdit>
		   	    	<odin:select property="aac004" codeType="aac004" label="性别" disabled="true"></odin:select>
		   	    </tr>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:hidden property="aac006"/>
				    <odin:hidden property="hkc001"/>
				    
					<odin:select property="eab009" label="镇/街道" codeType="EAB009" disabled="true"  onchange="getEab030"></odin:select>
					<odin:select property="eab030" label="村/社区" codeType="EAB030" disabled="true"></odin:select>
					<odin:select property="hkc009" label="申请类别" disabled="true" codeType="HKC009"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc010" label="家庭类别" disabled="true" codeType="HKC010"></odin:select>
		   			<odin:textEdit property="hkc070" label="户主姓名" disabled="true"></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证" disabled="true"></odin:textEdit>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc012" label="低保类型" disabled="true" codeType="HKC012"></odin:select>
		   			<odin:select property="hkc013" label="家庭户口" disabled="true" codeType="HKC013"></odin:select>
		   			<odin:numberEdit property="hkc014" label="家庭总人口" decimalPrecision="0" maxlength="2" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc015" label="困难类型" disabled="true" codeType="HKC015"></odin:select>
		   			<odin:select property="hkc016" label="住房性质" disabled="true" codeType="HKC016"></odin:select>
		   			<odin:select property="hkc017" label="住房结构" disabled="true" codeType="HKC017"></odin:select>
		   		</tr>
	     </table>
	</odin:groupBox></td>
</tr>

<tr><td>
	<odin:groupBox title="退保信息">
	     <table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	    <tr>
		   	    <odin:dateEdit property="eac061" label="退保时间" required="true" colspan="2" disabled="true"></odin:dateEdit>
		   	    <td></td><td></td><td></td><td></td>
		   	    </tr>
				<tr> 
					<odin:textarea property="eac060" label="退保原因" rows="3" colspan="6" required="true" disabled="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="aae013" label="备注" rows="3" colspan="6" disabled="true"></odin:textarea>
		   		</tr>
		   		
	     </table>
	</odin:groupBox></td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="镇/街道审批意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   		    <odin:textarea property="hkc052_z" label="镇人民政府&nbsp;&nbsp;<br/>(街道办事处)&nbsp;&nbsp;<br/>审核意见&nbsp;&nbsp;" colspan="6"  rows="4" ></odin:textarea>
		   		</tr>
		   		<tr>
		   		    <odin:select property="hkc053" codeType="HKC053" label="审核结果"></odin:select>
		   			<odin:textEdit property="hkc078_z" label="经办人"></odin:textEdit>
		   			<odin:dateEdit property="hkc079_z" label="经办日期"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		MDParam = window.dialogArguments;
		document.all.aac001.value = '<%=aac001%>';
		query(<%=aac001%>);
	});
</script>
</odin:base>
</body>
</html>

