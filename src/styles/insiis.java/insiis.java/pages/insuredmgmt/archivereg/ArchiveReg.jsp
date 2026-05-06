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
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/auditing/seleStub.js"></script>
<script type="text/javascript" src="getProvisionalPersonnelStub.js"></script>
<script type="text/javascript" src="createEac001Stub.js"></script>
<script type="text/javascript" src="ArchiveReg.js"></script>
<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="getBirthdayStub.js"></script>
<script type="text/javascript" src="getSexStub.js"></script>
<script type="text/javascript" src="getPersonInfoByAae135Stub.js"></script>
<script type="text/javascript" src="getEac001Stub.js"></script>
<script type="text/javascript" src="createAac001Stub.js"></script>
<script type="text/javascript" src="getPerInfo_QmcbStub.js"></script>
</head>

<body>
<odin:base>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
			iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
			handler="save" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:form 
		action="/com/insigma/siis/local/module/insuredmgmt/archivereg/SaveAction.do?method=save"
		method="post">

		<table width="100%">
			<tr>
				<td><odin:groupBox title="人员基本信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
						<odin:select property="aaa029" label="证件类型" required="true" editor="false" 
								value="1" codeType="AAA029"  onchange="CheckIdCard()"/>
							<odin:textEdit property="aae135" label="证件号码" maxlength="18" 
								required="true" onchange="CheckIdCard()" />
							<odin:textEdit property="aac003" label="姓名" maxlength="50" required="true" />
						</tr>
						<tr>
						<odin:textEdit property="eac001" label="社保编码"  required="true" readonly="true" />

							<odin:select property="aac004" label="性别" required="true" editor="false" 
								codeType="AAC004" />
							<odin:dateEdit property="aac006_str" label="出生日期" required="true"  onchange="setAac006()"/>
							
						</tr>
						<tr>
						<odin:select property="aac005" label="民族" required="true" editor="false" 
								value="01" codeType="AAC005" />
							<odin:dateEdit property="aac007_str" label="参加工作日期"
								onchange="CheckAge(this)" required="true" />
							<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" editor="false"  value="1"
								required="true" />
						</tr>
						<tr>
						<odin:select property="aaa084" label="登记类型" required="true" editor="false" 
								value="1" codeType="AAA084" />
							<odin:select property="aac009" label="户口性质" required="true" editor="false" 
							    codeType="AAC009" onchange="GetProvisional()" />
							<odin:select property="aac011" label="学历" codeType="AAC011" required="true" editor="false" />
						</tr>
						<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" 
							 onchange="getEab009()"/>
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  onchange="getEab030()"/>
							<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false" />
							
						</tr>
						<tr>
							<odin:select property="aac014" label="专业技术职务" codeType="AAC014" editor="false" />
							<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" editor="false" />
							<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" editor="false" />
						</tr>
						<tr>
							<odin:select property="aac017" label="婚姻状况" codeType="AAC017" editor="false" />
							<odin:textEdit property="aae159" label="联系电子邮箱"
								onchange="CheckEmail()" />
								<odin:textEdit property="aac010" label="户口所在地" maxlength="100" />
							

						</tr>
						<tr>
						<!-- <odin:numberEdit property="aae005" label="联系电话(固话)"
								maxlength="13" onchange="checkPhone_gu()" /> -->
							
							
			<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae005_1" label="联系电话(固话)"
						               size="6" maxlength="4" value="0573" onchange="checkPhone_gu1()"/>
						<td>-</td>
						<odin:numberEdit property="aae005_2" maxlength="8" size="14"  onchange="checkPhone_gu2()"/>
					</tr>
				</table>
			</td>
							
							
							
							
							
							<odin:numberEdit property="eac101" label="手机" maxlength="11"
								onchange="checkPhone_shou()" />
							<odin:textEdit property="aae007" label="邮政编码" 
								maxlength="6" onchange="CheckAae007()" />
						</tr>
						<tr>
							<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" />
							<odin:textEdit property="aae006" label="地址" maxlength="100"
								size="" colspan="4" />
						</tr>
						<tr>
							<odin:select property="eac165" label="临帐人员" required="true" editor="false" codeType="EAC165" value="0"/>
							<odin:select property="eac068" label="居保人员类别" codeType="EAC068"  value="0"/>
							<odin:textEdit property="enc110" label="老农保手册编号"  />
						</tr>
						<tr>
							<odin:select property="eac172" label="国籍/地区" codeType="EAC172" required="true" value="000"/>
							<odin:select property="eac173" label="就业证件类型" codeType="EAC173"  />
							<odin:dateEdit property="eac174" label="就业证件登记时间" format="Ymd"/>
						</tr>
						<tr>
							<odin:textarea property="aae013" label="备注" rows="4" colspan="8" maxlength="100"/>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>

		</table>
				<odin:hidden property="aae005" />
		<odin:hidden property="aac006" />
		<odin:hidden property="aac001" />
		<odin:hidden property="aac007" />
	</odin:form>
	<script>
	Ext.onReady(function(){
		odin.reSetSelectData('eab009','');
		odin.reSetSelectData('eab030','');
		  time();
		document.all.aae135.focus();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

