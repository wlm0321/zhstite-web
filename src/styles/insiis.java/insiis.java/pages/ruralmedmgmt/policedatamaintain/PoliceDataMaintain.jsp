<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>公安数据维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PoliceDataMaintain.js"></script>
<script type="text/javascript" src="getPoliceDataStub.js"></script>
<script type="text/javascript" src="checkIdCardRepeatedStub.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="getBirthdayStub.js"></script>
<script type="text/javascript" src="getSexStub.js"></script>
<script type="text/javascript" src="getEaz077Stub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/policedatamaintain/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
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
	<odin:groupBox title="查询条件">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="aae001_1" label="年度" width="80" format="Y" value="<%=year%>"></odin:dateEdit>
				<odin:textEdit property="eaz088_1" label="户号"></odin:textEdit>
				<odin:textEdit property="aae135_1" label="身份证号"></odin:textEdit>
				<odin:textEdit property="aac003_1" label="姓名"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac005" codeType="AAC005"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac017" codeType="AAC017"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz079" codeType="EAZ079"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz076" codeType="EAZ076"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz077" codeType="EAZ077"></odin:gridSelectColJs>
	<odin:grid property="basicinfo" width="782" height="180" rowDbClick="getBasicInfo"> 
		<odin:gridDataModel>
			<odin:gridDataCol name="eaz089"></odin:gridDataCol>
			<odin:gridDataCol name="aae001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac005"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="aac017"></odin:gridDataCol>
			<odin:gridDataCol name="eaz079"></odin:gridDataCol>
			<odin:gridDataCol name="aaa156"></odin:gridDataCol>
			<odin:gridDataCol name="eab009"></odin:gridDataCol>
			<odin:gridDataCol name="eaz076"></odin:gridDataCol>
			<odin:gridDataCol name="eaz077"></odin:gridDataCol>
			<odin:gridDataCol name="eac093"></odin:gridDataCol>
			<odin:gridDataCol name="eac094"></odin:gridDataCol>
			<odin:gridDataCol name="eac048"></odin:gridDataCol>
			<odin:gridDataCol name="eac095"></odin:gridDataCol>
			<odin:gridDataCol name="eac096"></odin:gridDataCol>
			<odin:gridDataCol name="eac097"></odin:gridDataCol>
			<odin:gridDataCol name="eac098"></odin:gridDataCol>
			<odin:gridDataCol name="eac100" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
			
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="eaz089" hidden="true" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae001" hidden="false" width="50" header="年度" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" hidden="false" width="80"  header="户号"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" hidden="false" width="80" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" hidden="false" width="140" header="身份证"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" hidden="false" width="50"  header="性别" editor="select" codeType="AAC004"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac005" hidden="false" width="50"  header="民族" editor="select" codeType="AAC005"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" hidden="false" width="80"  header="出生日期"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac017" hidden="false" width="80"  header="婚姻状况" editor="select" codeType="AAC017"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz079" hidden="false" width="80"  header="户别" editor="select" codeType="EAZ079"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa156" hidden="false" width="80"  header="与户主关系" editor="select" codeType="AAA156"></odin:gridColumn>
			<odin:gridColumn dataIndex="eab009" hidden="false" width="80" header="镇街" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz076" hidden="false" width="80" header="街村委会" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz077" hidden="false" width="80"  header="街路巷"  editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac093" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac094" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac048" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac095" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac096" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac097" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac098" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac100" hidden="true" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
			
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
	<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
		<tr>
			<odin:hidden property="eaz089"/>
			<odin:hidden property="eac100"/>
			<odin:textEdit property="eaz088" label="户号" required="true" readonly="true"></odin:textEdit>
			<odin:textEdit property="aac003" label="姓名" required="true"></odin:textEdit>
			<odin:textEdit property="aae135" label="身份证" onchange="checkAae135()" required="true"></odin:textEdit>
		</tr>
		<tr>
			<odin:select property="aac004" label="性别" codeType="AAC004" required="true"></odin:select>
			<odin:select property="aac005" label="民族" codeType="AAC005" required="true"></odin:select>
			<odin:dateEdit property="aac006" label="出生日期" format="Ymd" required="true"></odin:dateEdit>
		</tr>
		<tr>
			<odin:select property="aac017" label="婚姻状况" codeType="AAC017" required="true"></odin:select>
			<odin:select property="eaz079" label="户别" codeType="EAZ079" required="true"></odin:select>
			<odin:select property="aaa156" label="与户主关系" codeType="AAA156" required="true"></odin:select>
		</tr>
		<tr>
			<odin:select property="eab009" label="镇(街道)" codeType="EAB009" onchange="filterEaz076"></odin:select>
			<odin:select property="eaz076" label="街村委会" codeType="EAZ076" onchange="filterEaz077" required="true"></odin:select>
			<odin:select property="eaz077" label="街路巷" codeType="EAZ077" required="true"></odin:select>

		</tr> 
		<tr>
			<odin:dateEdit property="aae001" label="年度" format="Y" required="true" readonly="true"></odin:dateEdit>
			<odin:select property="eac093" label="参加城医" codeType="eac093" required="true"></odin:select>
			<odin:select property="eac094" label="参加征地" codeType="eac094" required="true"></odin:select>
		</tr>
		<tr>
			<odin:select property="eac048" label="特困类型" codeType="eac048" required="true"></odin:select>		
			<odin:select property="eac095" label="独生子女" codeType="eac095" required="true"></odin:select>
			<odin:select property="eac096" label="在乡复原军人" codeType="eac096" required="true"></odin:select>
		</tr>
		<tr>
			<odin:select property="eac097" label="民办退休教师" codeType="eac097" required="true"></odin:select>
			<odin:select property="eac098" label="农村劳动模范" codeType="eac098"  required="true"></odin:select>
			
		</tr>
	</table>
</odin:form>
</odin:base>
</body>
</html>

