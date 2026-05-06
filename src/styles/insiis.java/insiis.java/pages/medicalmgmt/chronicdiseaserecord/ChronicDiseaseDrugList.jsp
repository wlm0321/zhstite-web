<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<%
	request.getContextPath();
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>慢性病药品明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="ChronicDiseaseDrugList.js"></script>

<odin:hidden property="aaz267" />
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

 <br>
  <div id="test1">
<table border="0" id="table1" align="center" width="98%"  cellpadding="0" cellspacing="0">
	<odin:textEdit property="ake001" label="中心目录编码" size="15" />
	<odin:textEdit property="ake002" label="中心目录名称" size="15" />
	<odin:dateEdit property="aae030" onkeydown="doTab(this)" onblur="doTime(this)" label="开始时间" size="15" />
    <odin:dateEdit property="aae031" onkeydown="doTab(this)" onblur="doAae031(this)" label="结束时间" size="15"/>
 	<td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
</table>
</div>

<odin:gridWithPagingTool property="grid1" autoFill="false"  pageSize="500" forceNoScroll="false" 
	 url="/common/pageQueryAction.do?method=query" width="983" height="500" isFirstLoadData="true" >
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="ekz027" />
		  <odin:gridDataCol name="aaz267" />
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />
		  <odin:gridDataCol name="aka070" />
		  <odin:gridDataCol name="aka061" />
		  <odin:gridDataCol name="aka074" />
		  <odin:gridDataCol name="eke003" />
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aka068" type="float" />
		  <odin:gridDataCol name="aae030" />     
		  <odin:gridDataCol name="aae031" />
		  <odin:gridDataCol name="aae036" />
      	  <odin:gridDataCol name="aae013" />
		  <odin:gridDataCol name="aae100"  isLast="true" /> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="ekz027" dataIndex="ekz027" hidden="true"/>
		  <odin:gridColumn  header="aaz267" dataIndex="aaz267" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="120"/>
		  <odin:gridColumn  header="中心名称" dataIndex="ake002"  width="160"/>
	      <odin:gridColumn  header="中心剂型" dataIndex="aka070" width="60"/>
          <odin:gridColumn  header="商品名" dataIndex="aka061" width="120"/>
          <odin:gridColumn  header="规格" dataIndex="aka074"  width="70"/>
	      <odin:gridColumn  header="用法用量" dataIndex="eke003" width="60"/>
		  <odin:gridColumn  header="数量" dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
	      <odin:gridColumn  header="开始时间" dataIndex="aae030" width="80"/>
		  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="140"/>
		  <odin:gridColumn  header="备注" dataIndex="aae013" width="100"/>
		  <odin:gridColumn  header="当前有效标志" dataIndex="aae100" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:gridWithPagingTool>

<script>
Ext.onReady(function(){
	var param={}
		param.aaz267='<%=request.getParameter("aaz267")%>';
	document.all.aaz267.value=param.aaz267;
	if(query.aaz267!=""){
		query();
	}
});
</script>
</odin:base>
</body>
</html>

