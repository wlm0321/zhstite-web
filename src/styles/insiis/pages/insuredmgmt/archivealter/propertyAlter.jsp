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
<tags:SysParam />
</head>
<body>
<odin:base>
	<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
	<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
	<script type="text/javascript" src="checkIdCardStub.js"></script>
	<script type="text/javascript" src="getBirthdayStub.js"></script>
	<script type="text/javascript" src="getSexStub.js"></script>
	<script type="text/javascript" src="checkChangeOrNotStub.js"></script>
	<script type="text/javascript" src="propertyAlter.js"></script>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<odin:form
		action="/com/insigma/siis/local/module/insuredmgmt/archivealter/SaveAction.do?method=save"
		method="post">
		<table width="100%">
			<tr>
				<td><odin:groupBox title="人员基本信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="false"
								required="true" onchange="CheckIdCard()" />
							<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="false"
								required="true" />
							<odin:select property="aaa029" label="证件类型" required="true" readonly="true"
								value="1" codeType="AAA029" />
						</tr>
						<tr>
							<odin:select property="aac004" label="性别" required="true" readonly="false"
								codeType="AAC004" onchange="checkSex" />
							<odin:dateEdit property="aac006_str" label="出生日期" required="true" readonly="true"
								onchange="checkBirthday()" />
							<odin:select property="aac005" label="民族" required="true" editor="false" 
								value="01" codeType="AAC005" />
						</tr>
						<tr>
							<odin:select property="aac009" label="户口性质" required="true" editor="false" 
								value="11" codeType="AAC009" />
								<odin:dateEdit property="aac007_str" label="参加工作日期"
								onchange="CheckAge(this)" required="true" />
							<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" editor="false" 
								required="true" />
							
						</tr>
						<tr>
							<odin:textEdit property="aac010" label="户口所在地" maxlength="100" />
							<odin:select property="aac011" label="文化程度" codeType="AAC011" editor="false" />
						
									<odin:select property="aac017" label="婚姻状况" codeType="AAC017" editor="false" />
						</tr>
						<tr>
						<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" 
								 onchange="getEab009()"/>
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false" onchange="getEab030()"/>
							<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false" />
							
						</tr>
						<tr>
							<odin:select property="aac014" label="专业技术职务" codeType="AAC014" editor="false" />
							<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" editor="false" />
							<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" editor="false" />
						</tr>
						<tr>
							<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" />
								<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae005_1" label="联系电话(固话)"
						               size="6" maxlength="4" value="0573" onchange="checkPhone_gu1()"/>
						<td nowrap>-</td>
						<odin:numberEdit property="aae005_2" maxlength="8" size="14"  onchange="checkPhone_gu2()"/>
					</tr>
				</table>
			</td>
								<odin:numberEdit property="eac101" label="手机" maxlength="11"
								onchange="checkPhone_shou()" />
						</tr>
						<tr>
							<odin:textEdit property="aae159" label="联系电子邮箱"
								onchange="CheckEmail()" />
							<odin:textEdit property="aae007" label="邮政编码" maxlength="6"
								onchange="CheckAae007()" />
								<odin:select property="eac068" label="居保人员类别" codeType="EAC068"  value="0"/>
						</tr>
						<tr>
							<odin:textEdit property="aae006" label="地址" maxlength="100"
								size="" colspan="4" />
								<odin:select property="eac165" label="临帐人员"  editor="false" codeType="EAC165" value="0"/>
						</tr>
						<tr>
							<odin:textarea property="aae013" label="备注" rows="4" colspan="8" maxlength="100"/>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
			<tr>
				<td><odin:groupBox title="修改信息记录">
					<table border="0" align="center" width="100%" cellpadding="0"
						cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:textEdit property="aae160" label="修改原因" maxlength="18" colspan="5"
								required="true" />
							<odin:dateEdit property="aae035_str" label="修改时期" 
								required="false" readonly="true" />
						</tr>
					</table>
				<tr>
					<odin:hidden property="aac001" />
					<odin:hidden property="eac001" />
					<odin:hidden property="aac006" />
					<odin:hidden property="aac007" />
					<odin:hidden property="aae035" />
							<odin:hidden property="aae005" />
				</tr>
				</odin:groupBox></td>
			</tr>
		</table>
	</odin:form>
	<script>
	Ext.onReady(function(){
		time();
		odin.reSetSelectData('eab009','');
		odin.reSetSelectData('eab030','');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl />

