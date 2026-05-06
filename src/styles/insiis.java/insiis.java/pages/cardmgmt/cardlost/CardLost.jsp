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
<script type="text/javascript" src="CardLost.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="getCardInfoStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清空(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar isLast="true" text="保存(<u>S</S>)" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
        </table>	
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />

<odin:form action="/com/insigma/siis/local/module/cardmgmt/cardlost/SaveAction.do?method=save" method="post">
	    

		<table width="100%">
			<tr>
				<td><odin:groupBox title="人员基本信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:hidden property="aac001" name="cardLostForm" />
							<odin:hidden property="eac001" name="cardLostForm" />
							<odin:textEdit property="aac003" label="姓名" disabled="true" />
							<odin:select property="aaa029" label="证件类型" disabled="true"
								value="1" codeType="AAA029" />
							<odin:textEdit property="aae135" label="证件号码" disabled="true" />
						</tr>
						<tr>
							<odin:select property="aac004" label="性别" 
								codeType="AAC004" disabled="true" />
							<odin:dateEdit property="aac006_str" label="出生日期" disabled="true" />
							<odin:select property="aac005" label="民族" disabled="true"
								value="1" codeType="AAC005" />
						</tr>
						<tr>
							<odin:textEdit property="aae005" label="联系电话" disabled="true" />
							<odin:textEdit property="aae006" label="地址" size="" colspan="6"
								disabled="true" />
						</tr>
					</table>
				</odin:groupBox> <odin:groupBox title="医保帐户信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:select property="eac055" codeType="EAC055" label="卡类型"  filter="aaa102 = '1'" value = '1'/>
							<odin:textEdit property="eac051" label="卡号" />
							<odin:select property="eac054" codeType="EAC054"  label="卡状态" disabled="true"/>
						</tr>
					</table>
				</odin:groupBox> <odin:groupBox title="挂失信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="alc152" label="申请人" required="true" />
							<odin:select property="eac057"  label="变动原因" required="true" 
								data="['01', '遗失'],['02', '坏卡'],['04', '其他']"/>
							<odin:select property="eac056" label="挂失方式" required="true"
								data="['01', '电话挂失'],['02', '窗口挂失'],['05', '网络挂失']" />
						</tr>
						<tr>
							<odin:textEdit property="eac058" label="申请人证件" required="true" />
							<odin:textEdit property="alc049" label="申请人电话" required="true" />
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
		</table>
</odin:form>
</odin:base>
</body>
</html>

