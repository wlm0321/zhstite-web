<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工会互助人员查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="UnionPersonQuery.js"></script>
	<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
				   <tr>  
				    <td> 
				    <table>
					 <tags:BasicPeopleInfoSimple />
					 <odin:textEdit property="aac003" label="&nbsp;&nbsp;&nbsp;&nbsp;姓名" /> 
					 <odin:textEdit property="aae135" label="&nbsp;&nbsp;&nbsp;&nbsp;身份证" />
					 
					 </table>
					 </td>
				   </tr> 
				   <tr>	
				   <td>
				   <table>
				   		<odin:textEdit property="aae001" label="年度" size="8" maxlength="4" required="true" onchange="aae001Change()" />
						<odin:select property="aab301" label="所属区" codeType="AAB301" filter="aaa102 in('330400', '330402', '330411', '330403')" size="12"/>
						<odin:textEdit property="aab004" label="工作单位" size="24"/>
						<odin:select property="eac184" label="特殊人员标识" codeType="EAC184" size="18" />
						<td colspan="10"></td>
						<td align="right" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
				</table>

				</table>
			</odin:groupBox></td>
		</tr>
	</table>
	
<odin:toolBar property="myToolBar1">
	<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData" ></odin:buttonForToolBar> 
	<odin:separator />
	<odin:fill></odin:fill>  
	<odin:separator isLast="true"/>
</odin:toolBar>	
	<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac184" codeType="EAC184"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="grid1" autoFill="false" title="工会互助人员信息" topToolBar="myToolBar1"
	 url="/common/pageQueryAction.do?method=query" pageSize="2000" width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaz308"/>
		    <odin:gridDataCol name="aac001"/>
		    <odin:gridDataCol name="aab301"/>
		    <odin:gridDataCol name="eab021"/>
		    <odin:gridDataCol name="aac003"/>
		    <odin:gridDataCol name="aae135"/>
		    <odin:gridDataCol name="aab004"/>
		    <odin:gridDataCol name="eac184"/>
		    <odin:gridDataCol name="aae001"/>
		    <odin:gridDataCol name="aae013" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		  	<odin:gridColumn  header="ID" dataIndex="aaz308" editor="number" width="40" edited="false" hidden="true"/>
		    <odin:gridColumn  header="人员ID" dataIndex="aac001" editor="number" width="80" edited="false" hidden="true"/>
		    <odin:gridColumn  header="所属区"  dataIndex="aab301" width="80" editor="select" codeType="AAB301" edited="false"/>
		    <odin:gridColumn  header="姓名"  dataIndex="aac003" width="50" editor="text" edited="false"/>
		    <odin:gridColumn  header="身份证号" dataIndex="aae135" width="130" editor="text" edited="false" />
		    <odin:gridColumn  header="工作单位"  dataIndex="aab004" width="220" editor="text" edited="false"/>
		    <odin:gridColumn  header="特殊人员标识"  dataIndex="eac184" width="100" editor="select" codeType="EAC184" edited="false"/>
		    <odin:gridColumn  header="年度" dataIndex="aae001" width="50" editor="text" edited="false" hidden="false"/>
		    <odin:gridColumn  header="备注"  dataIndex="aae013" isLast="true" editor="text" width="100" edited="false"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>
	</odin:gridWithPagingTool>

	<script type="text/javascript">
Ext.onReady(function(){ 
		var date =SysParam.sysdate;
		document.all.aae001.value=date.format('Y')+1;
});

var g_username='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';

</script>

</odin:base>

</body>
</html>

<tags:SysParam />

