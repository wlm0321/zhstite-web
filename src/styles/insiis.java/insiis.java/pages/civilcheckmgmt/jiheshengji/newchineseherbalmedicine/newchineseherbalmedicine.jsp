<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>中草药单贴味数统计</title>
<odin:head/>
<script type="text/javascript" src="newchineseherbalmedicine.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="20味查询(<U>S</U>)" handler="query1" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="25味查询(<U>S</U>)" handler="query2" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:groupBox title="查询条件">
	<table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:dateEdit property="ake010S" label="开始时间"   onkeydown="doTab(this)" onblur="doTime(this)" />
			<odin:dateEdit property="ake010E" label="结束时间" onkeydown="doTab(this)" onblur="doAke010(this)" />
			<td colspan="2"><odin:button text="20味查询" handler="query1" /></td>
			<td colspan="2"><odin:button text="25味查询" handler="query2" /></td>
		</tr>
		<tr>
		  <odin:select label="管理员"  property="ekf004" codeType="EKF004"  required="fasle"></odin:select>
		</tr>
	</table>	
</odin:groupBox>

<odin:hidden property="aae030a"/>
<odin:hidden property="aae031a"/>
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
<odin:gridWithPagingTool property="grid" topToolBar="myToolBar"  width="786" height="500" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20">
<odin:gridJsonDataModel>
	   <odin:gridDataCol name="eac001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="aaz216"/>
	  <odin:gridDataCol name="ake054"/>
	  <odin:gridDataCol name="ake010"/>
	  <odin:gridDataCol name="aae044"/>
	  <odin:gridDataCol name="ws" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="社保编码" width="80" hidden="true" edited="false" dataIndex="eac001" />
  	  <odin:gridColumn  header="姓名" width="80" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="结算号"  width="70" edited="false"  dataIndex="aaz216" />
  	  <odin:gridColumn  header="可报金额"  width="70" edited="false"  dataIndex="ake054" />
  	  <odin:gridColumn  header="结算时间"  width="70" edited="false"  dataIndex="ake010" />
  	  <odin:gridColumn  header="机构名称"  width="150" edited="false"  dataIndex="aae044" />
	  <odin:gridColumn  header="味数"  width="50" dataIndex="ws" edited="false"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:gridWithPagingTool>	
</odin:base>
<script>
	Ext.onReady(function(){
		
	});
</script>
</body>
</html>

