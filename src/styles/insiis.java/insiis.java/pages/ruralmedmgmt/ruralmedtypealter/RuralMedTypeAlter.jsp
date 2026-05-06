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
<title>城乡居民医疗参保变动</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedTypeAlter.js"></script>
<script type="text/javascript" src="getInsureInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/ruralmedtypealter/SaveAction.do?method=save" method="post">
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
	<odin:groupBox title="城乡居民医疗参保变动">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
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
				<odin:textEdit property="eaz088" label="户号" readonly="true"></odin:textEdit>
				<odin:select property="eaz079" label="户别" codeType="EAZ079" readonly="true"></odin:select>
				<odin:select property="aaa156" label="与户主关系" codeType="AAA156" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eab009" label="镇(街道)" codeType="EAB009" readonly="true"></odin:select>
				<odin:select property="eaz076" label="街村委会" codeType="EAZ076" readonly="true"></odin:select>
				<odin:select property="eaz077" label="街路巷" codeType="EAZ077" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eac094" label="参加征地" codeType="eac094" readonly="true"></odin:select>
				<odin:select property="eac048" label="特困类型" codeType="eac048" readonly="true"></odin:select>
				<odin:select property="eac095" label="独生子女" codeType="eac095" readonly="true"></odin:select>
			</tr>
			<tr>		
				<odin:select property="eac096" label="在乡复原军人" codeType="eac096" readonly="true"></odin:select>
				<odin:select property="eac097" label="民办退休教师" codeType="eac097" readonly="true"></odin:select>
				<odin:select property="eac098" label="农村劳动模范" codeType="eac098" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eae036" label="原参保类型" codeType="AAE140" readonly="true"></odin:select>
				<odin:select property="eaz099" label="原缴费档次" readonly="true"></odin:select>
				<odin:select property="aac050" label="变更类型" required="true" codeType="AAC050" onchange="filertAaz289"></odin:select>
			</tr>
			<tr>
				<odin:select property="eaz090" label="参保类型" codeType="EAZ090" readonly="true"></odin:select>
				<odin:select property="aaz289" label="缴费档次" size="72" colspan="4" required="true"></odin:select>
			</tr>
			<tr>
					<odin:textEdit property="aae160" label="变更原因" size="" colspan="6"></odin:textEdit>
			</tr>
			<tr>
				<td><odin:checkbox property="eae037_check" label="征收个人缴费"></odin:checkbox></td>
				<td><odin:checkbox property="eae038_check" label="征收镇街补助"></odin:checkbox></td>
				<td><odin:checkbox property="eae039_check" label="征收市补助"></odin:checkbox></td>
				<td><odin:checkbox property="eae040_check" label="征收市补助个人"></odin:checkbox></td>
				<odin:hidden property="eae037" value="0"/>
				<odin:hidden property="eae038" value="0"/>
				<odin:hidden property="eae039" value="0"/>
				<odin:hidden property="eae040" value="0"/>
			</tr>
			<tr>
				<td><odin:checkbox property="eae041_check" label="退还个人缴费"></odin:checkbox></td>
				<td><odin:checkbox property="eae042_check" label="退还镇街补助"></odin:checkbox></td>
				<td><odin:checkbox property="eae043_check" label="退还市补助"></odin:checkbox></td>
				<td><odin:checkbox property="eae044_check" label="退还市补助个人"></odin:checkbox></td>	
				<odin:hidden property="eae041" value="0"/>
				<odin:hidden property="eae042" value="0"/>
				<odin:hidden property="eae043" value="0"/>
				<odin:hidden property="eae044" value="0"/>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

