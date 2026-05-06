<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>人员体检费用查询</title>
<odin:head />
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="examExpenseQuery.js"></script>
<script>

</script>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit"/>

<odin:groupBox title="输入查询条件" width="100">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
	<tr>
		<td colspan="1">
			<odin:select property="aka077" label="退费标志" codeType="AKA077" size="15"></odin:select>
		</td>
		<td colspan="4">
			<table>
				<tr>
					<odin:select property="aae140" label="险种类型" codeType="AAE140" filter="aaa102 in ('20','25')" size="15"></odin:select>
					<odin:select property="aae044" hideTrigger="true"   onblur="oncle(this)"
						displayField="value" minChars="2" onchange="getInfo"  
						url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
						editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21"
						 label="定点机构"></odin:select>
					<odin:textEdit property="gaoji2" label="<a href=javascript:openQuery();>高级</a>" width="0" />					     		     		     
				</tr>
			</table>
		</td>
	</tr>
	<tr>
		<td colspan="5">
			<table>
				<tr>
				    <odin:dateEdit property="ake010beg" onkeydown="doTab(this)" onblur="doTime(this)" label="结算日期"  size="11"  />
				    <td nowrap>—</td>
				    <odin:dateEdit property="ake010end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="11"/>
					<odin:dateEdit property="ake007" onkeydown="doTab(this)" onblur="doTime(this)" label="体检日期"  size="11"  />
					<odin:textEdit property="aae001" label="年度" size="15" ></odin:textEdit>
				 	<td align="right" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery"/></td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</odin:groupBox>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aaz107"/>

<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae052" codeType="AAE052" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expMyExcelML" tooltip="导出全部记录EXCEL"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
 <odin:gridWithPagingTool property="kc77" topToolBar="myToolBar" title="人员体检结算信息"
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"  
 		width="785" height="350" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
  	<odin:gridDataCol name="aka077"/>
  	<odin:gridDataCol name="eac001"/>
    <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aae135"/>
  	<odin:gridDataCol name="aae140"/>
	<odin:gridDataCol name="aae044"/>
 	<odin:gridDataCol name="akb020"/>
    <odin:gridDataCol name="akc194"/>
  	<odin:gridDataCol name="ake007"/> 
  	<odin:gridDataCol name="aae052"/>
  	<odin:gridDataCol name="aae019" type="float"/>
  	<odin:gridDataCol name="akc190"/>
   	<odin:gridDataCol name="aae001"/>
  	<odin:gridDataCol name="aae013"/>
  	<odin:gridDataCol name="aae011"/>
  	<odin:gridDataCol name="aaz216"/> 
  	<odin:gridDataCol name="aaz285" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
  	<odin:gridColumn  header=" " width="40" dataIndex="aka077" editor="select" edited="false"/>
  	<odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" editor="text" width="80"/>
    <odin:gridColumn  header="姓名" dataIndex="aac003" edited="false" editor="text" width="60"/>
    <odin:gridColumn  header="身份证号" dataIndex="aae135" edited="false" editor="text" width="140"/>
  	<odin:gridColumn  header="险种类型" width="80" dataIndex="aae140" edited="false" editor="select"/>
  	<odin:gridColumn  header="体检医院" width="160" dataIndex="aae044" edited="false"/>
    <odin:gridColumn  header="医院编码" width="80" dataIndex="akb020" edited="false"/>
   	<odin:gridColumn  header="结算时间" width="120" dataIndex="akc194" edited="false"/>
   	<odin:gridColumn  header="体检日期" width="80" dataIndex="ake007" edited="false"/>
   	<odin:gridColumn  header="体检标准" width="80" dataIndex="aae052" editor="select" edited="false"/>
   	<odin:gridColumn  header="体检费用" width="80" dataIndex="aae019" edited="false"/>
   	<odin:gridColumn  header="体检号" width="80" dataIndex="akc190" edited="false"/>
   	<odin:gridColumn  header="体检年度" width="80" dataIndex="aae001" edited="false"/>
   	<odin:gridColumn  header="备注" width="100" dataIndex="aae013" edited="false"/>
   	<odin:gridColumn  header="经办人" width="80" dataIndex="aae011" edited="false"/>
    <odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216" edited="true" editor="text" renderer="copyAaz216"/> 
    <odin:gridColumn  header="原结算流水号" width="80" dataIndex="aaz285" edited="true" editor="text" renderer="copyAaz285" isLast="true"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<script type="text/javascript">
Ext.onReady(function(){
	var date =SysParam.sysdate	;
	document.all.ake010end.value=date.format('Y-m-d')	; 
	document.all.ake010beg.value=date.format('Y')+"-01-01"	;
});  
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>


