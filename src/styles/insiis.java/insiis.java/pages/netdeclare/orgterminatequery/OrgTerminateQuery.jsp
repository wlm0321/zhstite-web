<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title></title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>

<body>
<script type="text/javascript" src="OrgTerminateQuery.js"></script>
<script type="text/javascript" src="getOrgTerminateInfoStub.js"></script>
<odin:base>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:groupBox title="单位注销查询条件">
   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <odin:tabLayOut />
	   <tr>
	       <odin:dateEdit  property="jsrq" label="接收日期" onchange="doChangeDate(this)"/>
	       <odin:dateEdit  property="aae036" label="处理日期" onchange="doChangeDate(this)"/>
	       <odin:select  property="flag" label="处理标记" data="['0','未处理'],['1','已处理']" />
	   </tr>   
   </table>	
 </odin:groupBox>
 
 <odin:hidden property="count"/>
 <odin:hidden property="cae001"/>
 <odin:hidden property="cae002"/>
 <odin:hidden property="aae044"/>
 <odin:hidden property="aaz001"/>
  <odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="已审核列表" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
	width="782" height="360" pageSize="100" url="/com/insigma/siis/local/module/netdeclare/orgterminatequery/GetOrgTerminateInfoAction.do?method=getOrgTerminateInfo" >
	<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="sbbm"/>
	  	<odin:gridDataCol name="qymc"/>
	  	<odin:gridDataCol name="jjxz"/>
	  	<odin:gridDataCol name="zt"/>
	  	<odin:gridDataCol name="jsrq"/>
	  	<odin:gridDataCol name="flag"/>
	  	<odin:gridDataCol name="aae036" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="单位编码"  dataIndex="sbbm" width="90"/>
		<odin:gridColumn  header="企业名称" dataIndex="qymc"  width="150"/>
	  	<odin:gridColumn  header="经济性质" dataIndex="jjxz" width="100" />
	  	<odin:gridColumn  header="地税单位参保状态" dataIndex="zt" renderer="changeZt" width="110" />
	  	<odin:gridColumn  header="接收日期" dataIndex="jsrq" width="130" />
	  	<odin:gridColumn  header="处理标志" dataIndex="flag" width="70" renderer="changeFlag" />
	  	<odin:gridColumn  header="处理日期" dataIndex="aae036" width="130" isLast="true"/>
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
	    var jsrq=document.all.jsrq.value;
	    var aae036=document.all.aae036.value;
        var flag=document.all.flag.value;
	    odin.loadPageGridWithQueryParams("queryList",{jsrq:jsrq,aae036:aae036,flag:flag});
	});
</script>
</body>
</html>

