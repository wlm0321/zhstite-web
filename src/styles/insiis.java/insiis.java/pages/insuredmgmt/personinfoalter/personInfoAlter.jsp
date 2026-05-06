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
	<script type="text/javascript" src="checkIdCardStub.js"></script>
	<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
	<script type="text/javascript" src="getBirthdayStub.js"></script>
	<script type="text/javascript" src="getSexStub.js"></script>
	<script type="text/javascript" src="checkChangeOrNotStub.js"></script>
	<script type="text/javascript" src="personInfoAlter.js"></script>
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
		  action="/com/insigma/siis/local/module/insuredmgmt/personinfoalter/SaveAction.do?method=save"
		  method="post">
		<table width="100%">
			<tr>
				<td><odin:groupBox title="人员信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:textEdit property="aae135" label="证件号码" maxlength="18"
								readonly="false" required="true" onchange="CheckIdCard()" />
							<odin:textEdit property="aac003" label="姓名" maxlength="50"
								readonly="false" required="true" />
							<odin:select property="aaa029" label="证件类型" required="true"
								 value="1" codeType="AAA029" />
						</tr>
						<tr>
							<odin:select property="aac004" label="性别" required="true"
								readonly="false" codeType="AAC004" onchange="checkSex" />
							<odin:dateEdit property="aac006_str" label="出生日期" required="true"
								onchange="checkBirthday()" />
							<odin:select property="aac005" label="民族" required="true"
								editor="false" value="01" codeType="AAC005" />
						</tr>
						<tr>
							<odin:select property="aac009" label="户口性质" required="true"
								editor="false" value="11" codeType="AAC009" />
							<odin:dateEdit property="aac007_str" label="参加工作日期"
								onchange="CheckAge(this)" required="true" />
							<odin:select property="aae147" label="本人定居生活地" codeType="AAE147"
								editor="false" required="true" />

						</tr>
						<tr>
							<odin:textEdit property="aac010" label="户口所在地" maxlength="100" />
							<odin:select property="aac011" label="文化程度" codeType="AAC011"
								editor="false" />

							<odin:select property="aac017" label="婚姻状况" codeType="AAC017"
								editor="false" />
						</tr>
						<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301"
								editor="false" onchange="getEab009()" />
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009"
								editor="false" onchange="getEab030()" />
							<odin:select property="eab030" label="所属社区/村" codeType="EAB030"
								editor="false" />

						</tr>
						<tr>
							<odin:select property="aac014" label="专业技术职务" codeType="AAC014"
								editor="false" />
							<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015"
								editor="false" />
							<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020"
								editor="false" />
						</tr>
						<tr>
							<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" />
							<td colspan="2" align="center">
							<table>
								<tr>
									<odin:textEdit property="aae005_1" label="联系电话(固话)" size="6"
										maxlength="4" value="0573" onchange="checkPhone_gu1()" />
									<td nowrap>-</td>
									<odin:numberEdit property="aae005_2" maxlength="8" size="14"
										onchange="checkPhone_gu2()" />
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
							<odin:select property="eac068" label="居保人员类别" codeType="EAC068"
								value="0" />
						</tr>
						<tr>
							<odin:textEdit property="aae006" label="地址" maxlength="100"
								size="" colspan="4" />
							<odin:select property="eac165" label="临帐人员" editor="false"
								codeType="EAC165" value="0" />
						</tr>
						<!--  ////////////////////////////////// -->
						<tr>
							<odin:select property="eac172" label="国籍/地区" codeType="EAC172" required="true" value="000"/>
							<odin:select property="eac173" label="就业证件类型" codeType="EAC173"  />
							<odin:dateEdit property="eac174" label="就业证件登记时间" format="Ymd"/>
						</tr>
						<tr>
							<odin:select property="aac085" label="原工商业者" codeType="AAC085"
								value="0" />
							<odin:select property="aaa154" label="荣誉级别" codeType="AAA154"
								required="true" value="000" onchange="fiterAac054()" />
							<odin:dateEdit property="aac054_str" label="荣誉年月" format="Y-m"
								onchange="changaac054()" />
						</tr>
						<tr>
							<odin:select property="eac148" label="居保标识" codeType="EAC148"
								value="0" readonly="true" />
							<odin:select property="eac145" label="双缴双保标识" value="0"
								codeType="EAC145" readonly="true" />
							<odin:select property="eac146" label="协议参保标识" codeType="EAC146"
								value="0" readonly="true" />
						</tr>
						<tr>
							<odin:select property="akc021" label="医疗人员类别" codeType="AKC021"
								readonly="true" />
							<odin:select property="eac147" label="征地人员标识" codeType="EAC147"
								value="0" readonly="true" />
							<odin:select property="aac028" label="农民工标识" codeType="AAC028"
								value="1" />

						</tr>
						<tr>
							<odin:select property="eac144" label="减免人员标识" codeType="EAC144"
								readonly="true" value="0" />
							<odin:select property="aac019" label="特殊工种" codeType="AAC019"
								value="0" />
							<odin:numberEdit property="eac065" label="特殊工种月数" maxlength="2"
								value="0" />
						</tr>
						<tr>
							<odin:select property="eac078" label="建国前老工人" codeType="EAC078"
								value="0" />
							<odin:select property="aaa152" label="军转级别" codeType="AAA152"
								value="00" />
							<odin:numberEdit property="aac022" label="军龄" maxlength="3"
								value="0" />
						</tr>
						<tr>
							<odin:hidden property="eac075" />
							<odin:select property="eac089" label="从业状态" value="0"
								codeType="eac089" />
							<odin:select property="eac077" label="二乙标记" value="0"
								codeType="EAC077" />
							<odin:select property="eac076" label="特殊人员类型" codeType="EAC076"
								value="00" />
						</tr>
						<tr>
							<odin:select property="eac125" label="农婚知青标识" codeType="EAC125"
								value="0" />
							<odin:select property="eac200" label="二分二换标识" codeType="EAC200"
								readonly="true" value="0" />

							<odin:select property="eac122" label="延时退休标志" codeType="EAC122"
								value="0" />
						</tr>
						<tr>
							<odin:numberEdit property="eac304" label="知青下乡年限" value="0" />
							<odin:textEdit property="eac151" label="自谋职业临时征收号" />
							<odin:select property="eac310" label="221延迟办理标记"
								codeType="EAC310" value="0" />
						</tr>
						<!--  ////////////////////////////////// -->
						<tr>
							<odin:textarea property="aae013" label="备注" rows="4" colspan="8"
								maxlength="100" />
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
							<odin:textEdit property="aae160" label="修改原因" maxlength="18"
								colspan="5" required="true" />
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
						<odin:hidden property="aac054" />
						<odin:hidden property="aac012" />
						<odin:hidden property="eac149" />
						<odin:hidden property="auflag" />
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

