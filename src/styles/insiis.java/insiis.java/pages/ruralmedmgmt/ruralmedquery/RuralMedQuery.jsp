<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民医疗保险参保情况查询</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RuralMedQuery.js"></script>
<script type="text/javascript" src="queryBasicInfoStub.js"></script>
<script type="text/javascript" src="getPoliceDataStub.js"></script>
<script type="text/javascript" src="getRuralMedInsInfoStub.js"></script>
</head>
<body>
<odin:base>
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)" isLast="true" handler="query" iconCls="iconToolBarBtnQuery"/>
	</odin:toolBar>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aac003" label="姓名"></odin:textEdit>
				<odin:textEdit property="aae135" label="身份证号"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac005" codeType="AAC005"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac017" codeType="AAC017"></odin:gridSelectColJs>
	<odin:grid property="basicinfo" width="782" height="120" rowDbClick="getRuralMedInfo"> 
		<odin:gridDataModel>
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="aac005"></odin:gridDataCol>
			<odin:gridDataCol name="aac006"></odin:gridDataCol>
			<odin:gridDataCol name="aac017" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>	
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="aac001" hidden="true" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" width="80" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" width="140" header="身份证"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" width="50"  header="性别" editor="select" codeType="AAC004"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac005" width="50"  header="民族" editor="select" codeType="AAC005"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac006" width="80"  header="出生日期" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac017" width="80"  header="婚姻状况" editor="select" codeType="AAC017" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>	
		<odin:griddata>{data:[]}</odin:griddata>
	</odin:grid>

	<odin:gridSelectColJs name="eaz079" codeType="EAZ079"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz076" codeType="EAZ076"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz077" codeType="EAZ077"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
	<odin:grid property="policedata" width="782" height="120" title="公安信息"> 
		<odin:gridDataModel>
			<odin:gridDataCol name="eaz089"></odin:gridDataCol>
			<odin:gridDataCol name="aae001"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="eaz079"></odin:gridDataCol>
			<odin:gridDataCol name="aaa156"></odin:gridDataCol>
			<odin:gridDataCol name="eaz077"></odin:gridDataCol>
			<odin:gridDataCol name="eaz076"></odin:gridDataCol>
			<odin:gridDataCol name="eab009" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
			
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="eaz089" hidden="true" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae001" width="80"  header="年度" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" width="80" header="姓名"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" width="80"  header="户号"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz079" width="80"  header="户别" editor="select" codeType="EAZ079"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa156" width="80"  header="与户主关系" editor="select" codeType="AAA156"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz077" width="80"  header="街路巷"  editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz076" width="80" header="街村委会" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eab009" width="80"  header="镇街" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>	
		<odin:griddata>{data:[]}</odin:griddata>
	</odin:grid>
	
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz076" codeType="EAZ076"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz077" codeType="EAZ077"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:grid property="ruralmedinsinfo" width="782" height="140" title="参保信息"> 
		<odin:gridDataModel>
			<odin:gridDataCol name="aae001"></odin:gridDataCol>
			<odin:gridDataCol name="aae140"></odin:gridDataCol>
			<odin:gridDataCol name="eac094"></odin:gridDataCol>
			<odin:gridDataCol name="eac048"></odin:gridDataCol>
			<odin:gridDataCol name="eac095"></odin:gridDataCol>
			<odin:gridDataCol name="eac096"></odin:gridDataCol>
			<odin:gridDataCol name="eac097"></odin:gridDataCol>
			<odin:gridDataCol name="eac098"></odin:gridDataCol>
			<odin:gridDataCol name="eaz077"></odin:gridDataCol>
			<odin:gridDataCol name="eaz076"></odin:gridDataCol>
			<odin:gridDataCol name="eab009"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>	
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn dataIndex="aae001" width="40"  header="年度" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" width="80" header="险种" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac094" width="40"  header="征地" editor="checkbox" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac048" width="40"  header="低保" editor="checkbox" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac095" width="40"  header="独生子女" editor="checkbox" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac096" width="40"  header="复员军人"  editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac097" width="40" header="退休教师" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac098" width="40"  header="农村劳模" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" width="140"  header="缴费" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>	
		<odin:griddata>{data:[]}</odin:griddata>
	</odin:grid>
	
</odin:base>
</body>
</html>

