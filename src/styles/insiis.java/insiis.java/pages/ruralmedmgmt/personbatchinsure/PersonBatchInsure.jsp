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
<title>特殊人员批量参保</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PersonBatchInsure.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/ruralmedmgmt/personbatchinsure/SaveAction.do?method=save" method="post">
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
	<odin:groupBox title="特殊人员批量参保">
		<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">	
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>" readonly="true" disabled="true"></odin:dateEdit>
				<odin:select property="eab009" label="镇街" value="<%=eab009 %>" codeType="EAB009" filter=" aaa102 between '330782001' and '330782015'" onchange="filterEaz076"></odin:select>
				<odin:select property="eaz076" label="村居委会" ></odin:select>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaz077" codeType="EAZ077"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="grid" title="参保人员" isFirstLoadData="false" autoFill="false" forceNoScroll="false"
		width="782" height="400" url="/com/insigma/siis/local/module/ruralmedmgmt/personbatchinsure/QueryAction.do?method=query">
		<odin:gridJsonDataModel id="eaz089" root="data" totalProperty="totalCount">
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac004"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aaa156"></odin:gridDataCol>
			<odin:gridDataCol name="eaz077"></odin:gridDataCol>
			<odin:gridDataCol name="eac048"></odin:gridDataCol>
			<odin:gridDataCol name="eac094"></odin:gridDataCol>
			<odin:gridDataCol name="eac095"></odin:gridDataCol>
			<odin:gridDataCol name="eac096" isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="eaz089" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="160"></odin:gridColumn>
			<odin:gridColumn dataIndex="aac004" header="性别" width="50" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" header="户号" width="80" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa156" header="与户主关系" width="80" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz077" header="街路巷" width="100" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac048" header="低保" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac094" header="征地" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac095" header="独" width="40" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="eac096" header="在乡" width="40" isLast="true" editor="checkbox"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	//filterEaz076();
		var eab009 = document.all.eab009.value;
	if(eab009 != "330782001" && eab009 != "330782003" && eab009 != "330782004" && eab009 != "330782005"
	 && eab009 != "330782006" && eab009 != "330782007" && eab009 != "330782008" && eab009 != "330782009"
	 && eab009 != "330782010" && eab009 != "330782011" && eab009 != "330782013" && eab009 != "330782014"
	 && eab009 != "330782015"){
	 	document.all.eab009.readonly = false;
	 	//odin.setSelectValue('eab009','330782001');
	 	//filterEaz076();
	}
	else{
		document.all.eab009.readonly = true;
		odin.setComboReadOnly('eab009',true);
		filterEaz076();
	}
});
</script>
</body>
</html>

