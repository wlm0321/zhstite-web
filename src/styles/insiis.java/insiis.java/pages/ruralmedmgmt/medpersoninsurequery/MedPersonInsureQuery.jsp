<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<% 
	String eab009 = com.lbs.leaf.cp.util.SysUtil.getCacheCurrentUser().getUser().getDept();
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城医农医都参保人员确认</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MedPersonInsureQuery.js"></script>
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
	<odin:groupBox title="特殊人员批量参保">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">	
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
				<odin:select property="eab009" label="镇街" value="<%=eab009 %>" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'"></odin:select>
				<odin:select property="eaz076" label="村居委会" codeType="EAZ076"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz077" codeType="EAZ077"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz090" codeType="EAZ090"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="grid" title="参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false"
		width="782" height="400" url="/com/insigma/siis/local/module/ruralmedmgmt/medpersoninsurequery/QueryAction.do?method=query">
		<odin:gridJsonDataModel id="aaz308" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aaa156"></odin:gridDataCol>
			<odin:gridDataCol name="eaz077"></odin:gridDataCol>
			<odin:gridDataCol name="eac093"></odin:gridDataCol>
			<odin:gridDataCol name="eac094"></odin:gridDataCol>
			<odin:gridDataCol name="eac048"></odin:gridDataCol>
			<odin:gridDataCol name="eac095"></odin:gridDataCol>
			<odin:gridDataCol name="eac096"></odin:gridDataCol>
			<odin:gridDataCol name="eac097"></odin:gridDataCol>
			<odin:gridDataCol name="eac098"></odin:gridDataCol>
			<odin:gridDataCol name="eaz090"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aaz308" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="60"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="140"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="40" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" header="户号" width="60" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa156" header="户主关系" width="60" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz077" header="街路巷" width="80" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac093" header="城保" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac094" header="征地" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac048" header="低保" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac095" header="独生子女" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac096" header="复员军人" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac097" header="民办教师" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac098" header="农村劳模" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz090" header="参保类型" width="80" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="140" isLast="true" editor="select"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	filterEaz076();
});
</script>
</body>
</html>

