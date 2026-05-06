<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>中草药均贴费用统计</title>
<odin:head/>
<script type="text/javascript" src="newchmpostcharge.js"></script>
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
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:groupBox title="查询条件">
	<table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<td colspan="1">
				<table>
				<tr>
					<td nowrap>&nbsp;&nbsp;&nbsp;</td>
					<odin:dateEdit property="aae002" label="费用年月" required="true" format="Ym" onchange="aae002Change()" size="8" />
				</tr>			
				</table> 
			</td>
			<odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td colspan="3"><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	  		 <odin:hidden property="akb020" /> 
	 		 <odin:hidden property="aaz107" />
			<td colspan="2"><odin:button text="查询" handler="query" /></td>
		</tr>
		<tr>
		  <odin:select label="管理员"  property="ekf004" codeType="EKF004"  required="fasle"></odin:select>
		</tr>
	</table>	
</odin:groupBox>

<odin:hidden property="aae030"/>
<odin:hidden property="aae031"/>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>		
	<odin:separator />
	<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
</odin:toolBar>	
<odin:gridSelectColJs name="aka101" codeType="AKA101"></odin:gridSelectColJs>  
<odin:gridWithPagingTool property="grid" topToolBar="myToolBar"  width="786" height="420" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae044"/>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="aae019"/>
	  <odin:gridDataCol name="eke056"/>
	  <odin:gridDataCol name="jtfy"/>
	  <odin:gridDataCol name="aka101" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="机构名称"  width="270" edited="false"  dataIndex="aae044" />
  	  <odin:gridColumn  header="费用年月" width="80"  edited="false" dataIndex="aae002" />
  	  <odin:gridColumn  header="当月中药饮片可报医保费用" width="160" edited="false" dataIndex="aae019" />
  	  <odin:gridColumn  header="当月总帖数" width="80" edited="false" dataIndex="eke056" />
  	  <odin:gridColumn  header="均贴费用"  width="80" edited="false"  dataIndex="jtfy" />
	  <odin:gridColumn  header="机构等级"  width="80" codeType="AKA101" editor="select" dataIndex="aka101" edited="false" isLast="true"/>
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
		var date=SysParam.sysdate;
		var d=new Date(date.format('Y'),(date.format('m')-2),1);
		document.all.aae002.value = d.format('Ym');
		
		var d=new Date(date.format('Y'),(date.format('m')-1),1);
		d.setDate(d.getDate()-1);
		document.all.aae030.value=d. format('Ym')+"01";
		document.all.aae031.value=d.format('Ymd');
	});
</script>
</body>
</html>
<tags:SysParam/>

