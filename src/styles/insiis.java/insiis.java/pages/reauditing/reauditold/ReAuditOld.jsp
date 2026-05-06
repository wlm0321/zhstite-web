<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3" %>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gbk" />
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
<title>养老待遇业务审核</title>
<odin:MDParam></odin:MDParam>
<odin:head/>
<script type="text/javascript" src="ReAuditOld.js"></script>
<odin:audittreemenu/>
<tags:SysParam/>
</head>
<body>
<odin:form action="/com/insigma/siis/local/module/reauditing/reauditold/ReAuditAction.do?method=reAudit" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="保存"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
 <table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
 <div id="mainmenu2">
 <table border="0" cellpadding="0" width="100%" height="120" cellspacing="0" style="clear:both">
 	<tr>
 	<td id="mainmenu">
 	</td>
 	<td>
 	<table>
 		<tr>
 		  <odin:numberEdit property="bili" label="比例(%)"></odin:numberEdit>
 		  <odin:select property="aae011" label="经办人" codeType="AAE011"></odin:select>
 		  <odin:hidden property="functionid"/>
 		  <odin:hidden property="aae002"/>
 		  <odin:hidden property="auditList"/>
 		</tr>
 		<tr>
 		  <odin:dateEdit property="begin" label="开始时间" format="Ymd"></odin:dateEdit>
 		  <odin:dateEdit property="end" label="结束时间" format="Ymd"></odin:dateEdit>
 		</tr>
 		
 	</table>
 	
 	</td>
 	</tr>
 </table></div>
<div id="bizarea">
<odin:gridWithPagingTool property="auditGrid"   title="待审核列表"  url="/common/pageQueryAction.do?method=query" width="780" rowDbClick="doRowDClick" height="320" >
	<odin:gridJsonDataModel id="opseno" root="data" >
				<odin:gridDataCol name="pass"   />
				<odin:gridDataCol name="fail"  />
				<odin:gridDataCol name="functiontitle"  />
				<odin:gridDataCol name="opseno" />
				<odin:gridDataCol name="opseno_src" />
				<odin:gridDataCol name="digest"  />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn/>	
				<odin:gridColumn  header="通过" dataIndex="pass" width="60" editor="checkbox"  edited="true"/>  
				<odin:gridColumn  header="不通过" dataIndex="fail" width="60" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="模块名称" dataIndex="functiontitle" width="160" editor="text" />
				<odin:gridColumn  header="业务流水号" dataIndex="opseno"  width="80" editor="text" />
				<odin:gridColumn  header="源业务流水号" dataIndex="opseno_src" hidden="true" width="80" editor="text" />
				<odin:gridColumn  header="摘要信息" dataIndex="digest" width="220"  />
				<odin:gridColumn  header="经办人" dataIndex="aae011" width="80" editor="text" />
				<odin:gridColumn  header="经办时间" dataIndex="aae036" width="160" editor="text" isLast="true"/>				
	</odin:gridColumnModel>
	<odin:gridJsonData>
			{
      			data:[]
  			}
	</odin:gridJsonData>		
</odin:gridWithPagingTool>
</div>
</odin:form>
</body>
 <sicp3:errors/>
</html>


