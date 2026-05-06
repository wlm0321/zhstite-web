<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基数规则参数维护</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BaseParaMaintain.js"></script>
<script type="text/javascript" src="getBaseParaStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/baseparamaintain/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar  text="新增" handler="add" iconCls="iconToolBarBtnAdd"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="基数规则参数维护">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aae140" label="险种类型" codeType="AAE140" width="210" onchange="clear()" editor="false"/>
			</tr>
			<tr>
				<odin:select property="aaa022" label="参考基准类型" codeType="EAA022" width="210"/>
				<odin:select property="eaa015" label="上限值参考类型" codeType="EAA022" width="210"/>
			</tr>
			<tr>
				<odin:textEdit property="aaa023" label="基数核定规则名称" width="210"/>
				<odin:select property="eaa016" label="下限值参考类型" codeType="EAA022" width="210"/>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>	
	<odin:gridSelectColJs name="aaa022" codeType="EAA022"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaa015" codeType="EAA022"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eaa016" codeType="EAA022"></odin:gridSelectColJs>
	<odin:grid property="aa06" width="782" height="380" rowDbClick="doubleclick" title="基数规则参数信息列表------请双击编辑信息">
		<odin:gridDataModel>
			<odin:gridDataCol name="aaz136"></odin:gridDataCol>
			<odin:gridDataCol name="aaa023"></odin:gridDataCol>
			<odin:gridDataCol name="aae140"></odin:gridDataCol>
			<odin:gridDataCol name="aaa022"></odin:gridDataCol>
			<odin:gridDataCol name="eaa015"></odin:gridDataCol>
			<odin:gridDataCol name="eaa016" isLast="true"></odin:gridDataCol>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn></odin:gridRowNumColumn>
			<odin:gridColumn dataIndex="aaz136" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa023" width="190" header="基数核定规则名称"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" width="80" header="险种类型" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa022" width="190" header="参考基准类型(市社平)" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaa015" width="190" header="上限值参考类型" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaa016" width="190" header="下限值参考类型" editor="select" isLast="true"></odin:gridColumn>
		</odin:gridColumnModel>
		<odin:griddata>
			{data:[]}
		</odin:griddata>
	</odin:grid>
	
<odin:hidden property="aaz136" value="0"/>
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
    	//getbasepara();
});
</script>
</odin:base>
</body>
</html>

