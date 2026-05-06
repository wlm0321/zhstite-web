<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保手册合并</title>
<odin:head/>

<script type="text/javascript" src="ManualMerge.js"></script>


<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>


<odin:groupBox title="人员基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>  
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="eac001"/>
				 <odin:textEdit property="aac003" label="姓名"  required="true"/>
			     <odin:select property="aaa029" label="证件类型" required="true" value="1" codeType="AAA029" />
			     <odin:textEdit  property="aae135" label="证件号码"  required="true" onchange="CheckIdCard()" /> 
				</tr>
				<tr>
				 <odin:select property="aac004" label="性别" required="true" codeType="AAC004" onchange="checkSex" /> 
				 <odin:dateEdit property="aac006_str" label="出生日期" required="true" onchange="checkBirthday()"/>
				 <odin:select property="aac005" label="民族" required="true" value="1" codeType="AAC005" />
				</tr>
				<tr>
				 <odin:select property="aac009" label="户口性质" required="true" value="1" codeType="AAC009" readonly="true"/>
				 <odin:textEdit property="aac010" label="户口所在地" readonly="true" />
				  <odin:select property="aac011" label="文化程度"  codeType="AAC011" readonly="true"/>
				</tr>
				<tr>
				 
				 <odin:dateEdit property="aac007_str" label="参加工作日期" required="true"  onchange="CheckAge(this)" />
			     <odin:select property="aaa130" label="常住地所属行政区"  codeType="AAA130" value="330782" readonly="true"/>
			     <odin:select property="aac012" label="个人身份"  required="true" value="1" codeType="AAC012"/>  
			   </tr>
			
			   <tr> 
			    <odin:textEdit property="aae159" label="Email"   onchange="CheckEmail()" readonly="true"/> 
				 <odin:textEdit property="aae006" label="地址" size="" colspan="8" readonly="true"/> 
			   </tr>
			   <tr>
				 <odin:textarea property="aae013" label="备注" rows="5" colspan="8" readonly="true"/>
			   </tr>
			</table>
		</odin:groupBox>	








































</odin:base>
</body>
</html>

<tags:SysCalControl/>

