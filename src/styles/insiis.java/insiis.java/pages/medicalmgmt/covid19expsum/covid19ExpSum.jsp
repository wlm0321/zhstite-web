<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新冠费用汇总数据生成</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="covid19ExpSum.js"></script>
</head>
<body>
<odin:base> 
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="生成数据(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/covid19expsum/SaveAction.do?method=save" method="post">
<odin:groupBox title="输入查询条件">
<table border="0" id="table1" align="center" width="100%" cellpadding="0" cellspacing="0">
	<tr>
		<odin:textEdit property="aae002" label="清算期别" required="true" size="16"   /> 
		<td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>  
	</tr>
</table>
</odin:groupBox>

<odin:toolBar property="myToolBar1">
	<odin:separator />
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出汇总数据" handler="expExcelData"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="导出财务数据" handler="expExcelData1" isLast="true"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid property="grid" autoFill="false" topBarId="myToolBar1" width="784" height="420" url="/common/pageQueryAction.do?method=query" title="汇总数据列表">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aae002" />
		<odin:gridDataCol name="aaz107" />
		<odin:gridDataCol name="aae044" />
		<odin:gridDataCol name="aab304" />
		<odin:gridDataCol name="ake039" />
	    <odin:gridDataCol name="ake049" />
	    <odin:gridDataCol name="eke045" />
		<odin:gridDataCol name="aae013" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="清算期别" dataIndex="aae002" editor="text" edited="false" width="80"/>
		  <odin:gridColumn header="医疗机构本地代码" dataIndex="aaz107" editor="text" edited="true" width="100"/>
		  <odin:gridColumn header="医疗机构名称" dataIndex="aae044" editor="text" edited="true" width="120"/>
		  <odin:gridColumn header="就医地点" dataIndex="aab304" editor="text" edited="true" width="80"/>
		  <odin:gridColumn header="职工医保统筹支付金额" dataIndex="ake039" editor="text" edited="true" width="100"/>
		  <odin:gridColumn header="居民医保统筹支付金额" dataIndex="ake049" editor="text" edited="true" width="100"/>
		  <odin:gridColumn header="民政救助支付金额" dataIndex="eke045" editor="text" edited="true" width="100"/>
		  <odin:gridColumn header="备注" dataIndex="aae013" editor="text" edited="true" width="100" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}
	</odin:gridJsonData>
</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>

