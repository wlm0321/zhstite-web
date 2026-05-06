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
	<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>	
	<script type="text/javascript" src="getSexStub.js"></script>
	<script type="text/javascript" src="getBirthdayStub.js"></script>
	<script type="text/javascript" src="checkIdCardStub.js"></script>
	<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
	<script type="text/javascript" src="shuxingAlter.js"></script>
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
	<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared="" />

	<odin:form
		action="/com/insigma/siis/local/module/insuredmgmt/propertyalter/SaveAction.do?method=save"
		method="post">
		<table width="100%">
			<tr>
				<td><odin:groupBox title="人员特殊属性信息">
					<table border="0" align="center" width="100%" cellpadding="0"
						cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="false"
								required="true" onchange="CheckIdCard()" />
							<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="false"
								required="true" />
							<odin:select property="aaa029" label="证件类型" required="true"
								value="1" codeType="AAA029" readonly="false" onchange="CheckIdCard()"/>
						</tr>
						<tr>
							<odin:select property="aac004" label="性别" required="true"
								readonly="false" codeType="AAC004" />
							<odin:dateEdit property="aac006_str" label="出生日期" required="true"
								readonly="true" />
							<odin:dateEdit property="aac007_str" label="参加工作日期"
								onchange="CheckAge()" required="true" />
						</tr>
							<tr>
						  <odin:select property="aac085" label="原工商业者" codeType="AAC085"
								value="0" />
						   <odin:select property="aaa154"  label="荣誉级别" codeType="AAA154" required="true" value="000" onchange="fiterAac054()"/>
						   <odin:dateEdit property="aac054_str"  label="荣誉年月"   format="Y-m"  onchange="changaac054()" />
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
							 <odin:select property="akc021"  label="医疗人员类别" codeType="AKC021" readonly="true"/>
					<odin:select property="eac147" label="征地人员标识" codeType="EAC147"
								value="0" readonly="true" />
							 <odin:select property="aac028" label="农民工标识" codeType="AAC028"
								value="1" />
							
						</tr>
						<tr>
							<odin:select property="aac014" label="专业技术职务" codeType="AAC014" value="0"/>
							<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" value="0"/>
							<odin:select property="aac020" label="行政职务" codeType="AAC020" value="0"/>
						</tr>
						

						<tr>
						<odin:select property="eac144" label="减免人员标识" codeType="EAC144" readonly="true"
								value="0" />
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
							<odin:numberEdit property="aac022" label="军龄" maxlength="2" value="0" />
						</tr>
						<tr>
							<odin:hidden property="eac075" />
							<odin:select property="eac089" label="从业状态" value="0"
								codeType="eac089" />
							<odin:select property="eac077" label="二乙标记" value="0"
								codeType="EAC077" />
							  <odin:select property="eac076"  label="特殊人员类型" codeType="EAC076" value="00"/>
						</tr>
						<tr>
						 <odin:select property="eac125" label="农婚知青标识" codeType="EAC125"
								value="0"  />
						<odin:select property="eac200" label="二分二换标识" codeType="EAC200" readonly="true"
								value="0"  />
						
							<odin:select property="eac122" label="延时退休标志" codeType="EAC122" value="0"  />
							</tr>  
							<tr>
								  	   <odin:textEdit property="eac151" label="自谋职业临时征收号"  />
								  	   <odin:numberEdit property="eac304" label="知青下乡年限"    value="0"  />
							<odin:select property="eac310" label="221延迟办理标记" codeType="EAC310" 
								value="0"  />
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
								required="true" />
							<odin:dateEdit property="aae035_str" label="修改时期" 
								required="true" readonly="true" />
						</tr>
					</table>

				</odin:groupBox></td>
			</tr>
			<tr>
				<odin:hidden property="aac001" />
				<odin:hidden property="eac001" />
				<odin:hidden property="aac006" />
				<odin:hidden property="aac007" />
				<odin:hidden property="aae035" />
				<odin:hidden property="aac054" />
			</tr>
		</table>
	</odin:form>
	<script>
	Ext.onReady(function(){
		time();
	});
</script>
</odin:base>
</body>
</html>

