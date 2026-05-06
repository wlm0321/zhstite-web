<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ArchiveAlter.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="getBirthdayStub.js"></script>
<script type="text/javascript" src="getSexStub.js"></script>
<script type="text/javascript" src="checkChangeOrNotStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/archivealter/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="人员基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>  
			     <odin:hidden property="aac001"/>
			     <odin:hidden property="eac001"/>
				 <odin:textEdit property="aac003" label="姓名"  required="true" readonly="true"/>
			     <odin:select property="aaa029" label="证件类型" required="true" value="1" codeType="AAA029" readonly="true"/>
			     <odin:textEdit  property="aae135" label="证件号码"  required="true" onchange="CheckIdCard()" readonly="true"/> 
				</tr>
				<tr>
				 <odin:select property="aac004" label="性别" required="true" codeType="AAC004" onchange="checkSex" readonly="true"/> 
				 <odin:dateEdit property="aac006_str" label="出生日期" required="true" onchange="checkBirthday()" readonly="true"/>
				 <odin:select property="aac005" label="民族" required="true" value="1" codeType="AAC005" readonly="true"/>
				</tr>
				<tr>
				 <odin:select property="aac009" label="户口性质" required="true" value="1" codeType="AAC009" />
				 <odin:textEdit property="aac010" label="户口所在地" />
				  <odin:select property="aac011" label="文化程度"  codeType="AAC011" />
				</tr>
				<tr>
				 <odin:dateEdit property="aac007_str" label="参加工作日期" required="true"  onchange="CheckAge(this)" readonly="true"/>
			     <odin:select property="aaa130" label="所属行政区代码"  codeType="AAA130" value="330782"/>
			     <odin:select property="aac012" label="个人身份"  required="true" value="1" codeType="AAC012" readonly="true"/>  
			   </tr>
			   	<tr>
				<odin:select property="eab009" label="所属镇/街道"  codeType="EAB009" />
			     <odin:select property="eab030" label="所属社区/村"  codeType="EAB030" />
			     <odin:select property="aae147" label="本人定居生活地" codeType="AAE147" />  
			   </tr>
			   <tr>
			     <odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"/>
			   	 <odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" readonly="true"/> 
			     <odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" readonly="true"/>  
			   </tr>
			   <tr>
			     <odin:select property="aac017" label="婚姻状况"  codeType="AAC017" />
			     <odin:textEdit property="aab401" label="户籍证明编号" /> 
			     <odin:textEdit property="aae007" label="邮政编码" value="322000" maxlength="6" onchange="CheckAae007()" />
			   </tr> 
			   <tr>
			     <odin:textEdit property="aae005" label="联系电话(固话)" maxlength="13" onchange="checkPhone_gu()"/>
			     <odin:textEdit property="eac101" label="手机"  maxlength="11"  onchange="checkPhone_shou()"/>     			   
			   </tr>
			   <tr> 
			    <odin:textEdit property="aae159" label="联系电子邮箱"   onchange="CheckEmail()"/> 
				 <odin:textEdit property="aae006" label="地址" size="" colspan="8"/> 
			   </tr>
			   <tr>
				 <odin:textarea property="aae013" label="备注" rows="5" colspan="8" />
			   </tr>
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

