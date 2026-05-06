<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aae002 = request.getParameter("aae002");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>发送地税</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="sendtax.js"></script>
<script type="text/javascript" src="getFinanceDataStub.js"></script>
<script type="text/javascript" src="sendTaxStub.js"></script>
<script type="text/javascript" src="resendStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="发送" handler="sendtax"/>
</odin:toolBar>
	<odin:groupBox title="发送地税">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit label="费款所属期" property="aae002"/>
			</tr>
			<tr>
				<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
			</tr>
		</table>
	</odin:groupBox>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
	<odin:editgrid autoFill="true" forceNoScroll="false" property="ad10list" 
			title="结算数据" width="480" height="320" >
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="ead001" />
			<odin:gridDataCol name="aae002" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="total"  />
			<odin:gridDataCol name="ead168" />
			<odin:gridDataCol name="ead169" />
			<odin:gridDataCol name="do" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn dataIndex="check" header="选择" width="40" edited="true" editor="checkbox"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead001" header="应征ID" width="80" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae002" header="费款所属期" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae140" header="险种" width="80" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaa121" header="业务类型" width="80" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aab033" header="征收方式" width="80" editor="select"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae020" header="单位应征" hidden="true" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae022" header="个人应征" hidden="true" width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="total" header="总金额"  width="80"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead168" header="社保应征总额" hidden="true" width="40"></odin:gridColumn>
			<odin:gridColumn dataIndex="ead169" header="地税应征总额" hidden="true" width="40" ></odin:gridColumn>
			<odin:gridColumn header="操 作" width="50" renderer="doOption" dataIndex="do" edited="false" editor="text" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
 			{data:[]} 
		</odin:gridJsonData>
	</odin:editgrid>
</odin:base>
<script>
	Ext.onReady(function(){
		document.all.aae002.value = <%=aae002%>;
	});
</script>
</body>
</html>

