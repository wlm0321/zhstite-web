<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	String eab009 = com.lbs.leaf.cp.util.SysUtil.getCacheCurrentUser().getUser().getDept();
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
	System.out.print(year);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>公安个人信息增加</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PoliceDataAdd.js"></script>
<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="getBirthdayStub.js"></script>
<script type="text/javascript" src="getSexStub.js"></script>
<script type="text/javascript" src="getEaz077Stub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/policedataadd/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="公安个人基本信息">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="eaz088" label="户号" required="true"></odin:textEdit>
				<odin:textEdit property="aac003" label="姓名" required="true"></odin:textEdit>
				<odin:textEdit property="aae135" label="身份证" onchange="checkAae135()" required="true"></odin:textEdit>
			</tr>
			<tr>
				<odin:select property="aac004" label="性别" codeType="AAC004" required="true"></odin:select>
				<odin:dateEdit property="aac006" label="出生日期" format="Ymd" required="true"></odin:dateEdit>
				<odin:select property="aac005" label="民族" codeType="AAC005" value="1" required="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="aac017" label="婚姻状况" codeType="AAC017" required="true"></odin:select>
				<odin:select property="eaz079" label="户别" codeType="EAZ079" required="true"></odin:select>
				<odin:select property="aaa156" label="与户主关系" codeType="AAA156" required="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eab009" label="镇(街道)" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'" onchange="filterEaz076"></odin:select>
				<odin:select property="eaz076" label="街村委会" codeType="EAZ076" required="true" onchange="filterEaz077"></odin:select>
				<odin:select property="eaz077" label="街路巷" required="true"></odin:select>
			</tr>
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" required="true" value="<%=year %>"></odin:dateEdit>
				<odin:select property="eac093" label="参加城医" codeType="eac093" value="0" required="true"></odin:select>
				<odin:select property="eac094" label="参加征地" codeType="eac094" value="0" required="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eac048" label="特困类型" codeType="eac048" value="0" required="true"></odin:select>	
				<odin:select property="eac095" label="独生子女" codeType="eac095" value="0" required="true"></odin:select>
				<odin:select property="eac096" label="在乡复原军人" codeType="eac096" value="0" required="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="eac097" label="民办退休教师" codeType="eac097" value="0" required="true"></odin:select>
				<odin:select property="eac098" label="农村劳动模范" codeType="eac098" value="0" required="true"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<script>
		Ext.onReady(function(){
			document.all.eab009.value = <%=eab009%>;
			filterEaz076();
		});
	</script>
</odin:form>
</odin:base>
</body>
</html>

