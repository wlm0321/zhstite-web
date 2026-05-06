<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政退保</title>
<odin:head/>
<script type="text/javascript" src="Terminate.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/civilmgmt/terminate/SaveAction.do?method=save" method="post">
<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table width="98%" align="center" >
<tr><td>
	<odin:groupBox title="退保人基本信息">
	     <table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:hidden property="aac003"/>
				    <odin:hidden property="aac004"/>
				    <odin:hidden property="aae135"/>
				    <odin:hidden property="aac006"/>
				    <odin:hidden property="hkc001"/>
				    <odin:hidden property="flag"/>
				    <odin:select property="aab301" label="所属区" readonly="true" codeType="AAB301" required="true" filter=" aaa102 in('330402','330403','330411') " editor="false" onchange="getEab009"></odin:select>
					<odin:select property="eab009" label="镇/街道"  readonly="true" codeType="EAB009" required="true" editor="false" filter=" aaa102 not in('102','104','106','107','203') " onchange="getEab030"></odin:select>
					<odin:select property="eab030" label="村/社区"  readonly="true" codeType="EAB030" editor="false" required="true"></odin:select>
					
		   		</tr>
		   		<tr>
		   		 	<odin:select property="hkc009" label="申请类别"  readonly="true" required="true" editor="false" codeType="HKC009" filter="aaa102 in('1','2')" onchange="changeHkc009Value"></odin:select>
		   			<odin:select property="hkc010" label="家庭类别" readonly="true"  editor="false" required="true" codeType="HKC010"></odin:select>
		   			<odin:select property="hkc012" label="低保类型"  readonly="true" editor="false" required="true" codeType="HKC012"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc070" label="户主姓名"  readonly="true" required="true" readonly="true"></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证" readonly="true"  required="true" readonly="true"></odin:textEdit>
		   			<odin:select property="hkc013" label="家庭户口"  readonly="true" editor="false" required="true" codeType="HKC013" onchange="changeHkc013"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc188" label="低保证号"  readonly="true" maxlength="50" ></odin:textEdit>
		   			<odin:select property="hkc015" label="困难类型"  readonly="true" editor="false" required="true" codeType="HKC015"></odin:select>
		   			<odin:select property="hkc016" label="住房性质"  readonly="true" editor="false" required="true" codeType="HKC016"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="aae006" label="家庭住址"  readonly="true" required="true" colspan="4" width="415"/>
		   		    <odin:textEdit property="hkc165" label="联系电话" readonly="true"  />
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc018" label="住房总面积" readonly="true"  decimalPrecision="2" maxlength="8" required="true"  onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:numberEdit property="hkc019" label="人均使用面积" readonly="true"  decimalPrecision="2" maxlength="8" value="0.00" required="true" ></odin:numberEdit>
		   			<odin:textEdit property="hkc166" label="邮政编码" readonly="true"  />
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc017" label="住房结构" editor="false"   readonly="true" codeType="HKC017"></odin:select>
		   			<odin:select property="hkc187" label="是否集中供养" editor="false" readonly="true"  codeType="HKC187" value="0"></odin:select>
		   			<odin:numberEdit property="hkc014" label="家庭总人口"  readonly="true" decimalPrecision="0" maxlength="2" readonly="true" onchange="changeHkc018()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc321" label="用电户号" readonly="true" maxlength="20"/>
		   			<odin:textEdit property="hkc322" label="用电户名" readonly="true" maxlength="200"/>
		   		</tr>
	     </table>
	</odin:groupBox></td>
</tr>

<tr><td>
	<odin:groupBox title="注销信息">
	     <table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	    <tr>
		   	    <odin:dateEdit property="eac061" label="注销时间" required="true" colspan="2"></odin:dateEdit>
		   	    <odin:select property="hkc303" label="注销原因" codeType="HKC303" filter=" aaa105='2' " required="true"></odin:select>
		   	    <td></td><td></td>
		   	    </tr>
				<tr> 
					<odin:textarea property="eac060" label="注销备注" rows="3" colspan="6"  ></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:hidden property="aae013" />
		   		</tr>
		   		
	     </table>
	</odin:groupBox></td>
</tr>
</table>
</odin:form>
</odin:base>

</body>
</html>

