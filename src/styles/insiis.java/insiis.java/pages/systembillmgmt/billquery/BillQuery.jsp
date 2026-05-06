<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="BillQuery.js"></script>
<body>
<odin:groupBox title="单子查询条件<font color='red'>(..)</font>">

	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	       <odin:select  property="billstyle" label="业务类型" codeType="BILLSTYLE"  size="13"/>
	     <td>
	        <table align="center">
	           <tr>
	              <odin:dateEdit  property="xtbeg" label="单子提交日期" format="Ymd" size="8"/>
	              <td>----</td>
	              <odin:dateEdit  property="xtend" label="" format="Ymd" size="8"/>
	           </tr>
	        </table>
	     </td>
	     <odin:select  property="billflag" label="单子状态" codeType="BILLFLAG"  size="13"/>
	     <td><odin:button text="查询(alt+Q)"  handler="query"/></td>      
	   </tr> 	 
 	    		   
	</table>
</odin:groupBox>
<odin:gridSelectColJs name="billstyle" codeType="BillSTYLE"/>
<odin:gridSelectColJs name="billflag" codeType="BILLFLAG"/>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
	width="786" height="380" pageSize="50" url="/com/insigma/siis/local/module/systembillmgmt/billquery/BillQueryAction.do?method=billQuery" >
	<odin:gridJsonDataModel id="moduleid" root="data" totalProperty="totalCount">
    	<odin:gridDataCol name="moduleid" />
		<odin:gridDataCol name="kstjr" />
	  	<odin:gridDataCol name="lxdh"/>
	  	<odin:gridDataCol name="billstyle"/>
	  	<odin:gridDataCol name="billflag" />
	  	<odin:gridDataCol name="particularinfo" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="模块修改ID"  dataIndex="moduleid" width="90"/>
		<odin:gridColumn  header="科室提交人" dataIndex="kstjr" width="90"/>
		<odin:gridColumn  header="联系电话" dataIndex="lxdh" width="150"/>
		<odin:gridColumn  header="单子类型" dataIndex="billstyle" editor="select" codeType="BillSTYLE" width="100"/>
	  	<odin:gridColumn  header="单子状态" dataIndex="billflag"  editor="select" codeType="BILLFLAG" width="130" />
	  	<odin:gridColumn  header="详细信息" dataIndex="particularinfo"  renderer="changeToUrl" width="100" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>
<script>
	Ext.onReady(function(){ 
	    var billstyle=document.all.billstyle.value;
	    var xtbeg=document.all.xtbeg.value;
        var xtend=document.all.xtend.value;
	    var billflag=document.all.billflag.value;
		odin.loadPageGridWithQueryParams("queryList",{billstyle:billstyle,xtbeg:xtbeg,xtend:xtend,billflag:billflag});
	});
</script>
</body>
</html>

