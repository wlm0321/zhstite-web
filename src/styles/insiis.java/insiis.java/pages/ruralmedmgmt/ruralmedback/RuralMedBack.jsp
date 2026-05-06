<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民医疗退费</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedBack.js"></script>
<script type="text/javascript" src="getVillageInfoStub.js"></script>
<script type="text/javascript" src="getRuralMedInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedback/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table width="100%">
		<tr>
			<td>
			<odin:groupBox title="城乡居民医疗退费">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
						<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
					</tr>
					<tr>
						<odin:hidden property="aac001"/>
						<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
						<odin:textEdit property="aae135" label="身份证号" readonly="true"></odin:textEdit>
						<odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"></odin:select>
					</tr>
					<tr>
						<odin:select property="eab009" label="镇(街道)" codeType="EAB009" readonly="true"></odin:select>
						<odin:select property="eaz076" label="街村委会" codeType="EAZ076" readonly="true"></odin:select>
						<odin:select property="eaz077" label="街路巷" codeType="EAZ077" readonly="true"></odin:select>
					</tr>
					<tr>
						<odin:select property="eac094" label="参加征地" codeType="eac094" ></odin:select>
						<odin:select property="eac048" label="特困类型" codeType="eac048" ></odin:select>
						<odin:select property="eac095" label="独生子女" codeType="eac095" ></odin:select>
					</tr>
					<tr>		
						<odin:select property="eac096" label="在乡复原军人" codeType="eac096" ></odin:select>
						<odin:select property="eac097" label="民办退休教师" codeType="eac097" ></odin:select>
						<odin:select property="eac098" label="农村劳动模范" codeType="eac098" ></odin:select>
					</tr>	
					<tr>
						<odin:hidden property="eaz078"/>
						<odin:select property="aae140" label="险种" codeType="AAE140" readonly="true"></odin:select>
						<odin:select property="aaz289" label="征缴规则" codeType="AAZ289" size="74" colspan="4" readonly="true"></odin:select>
					</tr>
					<tr>

						<odin:textEdit property="aae022" label="个人缴费" readonly="true"></odin:textEdit>
						<odin:textEdit property="ekc001" label="医保卡余额" readonly="true"></odin:textEdit>
						<odin:textEdit property="aae239" label="利息" readonly="true"></odin:textEdit>
					</tr>
					<tr>
						<odin:textEdit property="medcard" label="医保卡提现金额" readonly="true"></odin:textEdit>
						<odin:textEdit property="aae241" label="退回统筹" readonly="true"></odin:textEdit>
						<odin:textEdit property="total" label="提现金额" readonly="true"></odin:textEdit>
					</tr>
					<tr>
						<odin:textEdit property="eaz040" label="退费原因" value="死亡"></odin:textEdit>
						<odin:dateEdit property="alc040" label="死亡时间"></odin:dateEdit>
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

