<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>社保退费</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="shebaohexiao.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:form action="/com/insigma/siis/local/module/chengxiangliangfei/shebaohexiao/SaveAction.do?method=save" method="post">
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar   text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	
	<odin:hidden property="aac001"/>
	<odin:editgrid property="grid" topBarId="myToolBar1" title="险种明细" width="780" height="380" autoFill="false" url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
	 		<odin:gridDataCol name="check" />
			<odin:gridDataCol name="sblsh" /> 
			<odin:gridDataCol name="ssqsrq" />
			<odin:gridDataCol name="sszzrq" />
			<odin:gridDataCol name="zszmbm" />
			<odin:gridDataCol name="gryjje" />
			<odin:gridDataCol name="fsbz" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="grid" dataIndex="check" editor="checkbox" edited="true"/>	
			<odin:gridColumn header="社保流水号" width="100" dataIndex="sblsh" editor="text"  edited="false" />
			<odin:gridColumn header="所属起始时间" width="80" dataIndex="ssqsrq" editor="text"  edited="false" />
			<odin:gridColumn header="所属结束时间" width="80" dataIndex="sszzrq" editor="text"  edited="false" />
			<odin:gridColumn header="险种" width="80" dataIndex="zszmbm" editor="text"  edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="gryjje" editor="text" edited="false" />
			<odin:gridColumn header="是否已经发送税务" width="120" dataIndex="fsbz" isLast="true" edited="false"/>		
		</odin:gridColumnModel>
<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>

</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>

