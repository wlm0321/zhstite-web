<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费基数申报查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PaymentWageQuery.js"></script>
<script type="text/javascript" src="getOrgPaymentWageParaInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

</head>
<body>
<odin:groupBox title="查询信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
	   <tr>
           <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="getOrgInsureInfo" selectFailure="orgSearch"/>
	   </tr>
    </table>	
</odin:groupBox>
<odin:gridWithPagingTool property="queryList" title="查询结果" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
	width="786" height="400" pageSize="50" url="/com/insigma/siis/local/module/fundcollection/paymentwagequery/GetOrgPaymentWageParaInfoAction.do?method=getOrgPaymentWageParaInfo" >
	<odin:gridJsonDataModel id="aaz001" root="data" totalProperty="totalCount">
	    <odin:gridDataCol name="aaz001" />
		<odin:gridDataCol name="aab001" />
	  	<odin:gridDataCol name="aab004"/>
	  	<odin:gridDataCol name="allperson"/>
	  	<odin:gridDataCol name="havedeclareperson"/>
	  	<odin:gridDataCol name="nodeclareperson"/>
	  	<odin:gridDataCol name="query" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridColumn  header="组织ID"  dataIndex="aaz001" hidden="true" width="60"/>
	    <odin:gridColumn  header="单位编码"  dataIndex="aab001" width="120"/>
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="250"/>
		<odin:gridColumn  header="全部人数" dataIndex="allperson" width="100"/>
		<odin:gridColumn  header="已申报人数" dataIndex="havedeclareperson"  width="100"/>
	  	<odin:gridColumn  header="未申报人数" dataIndex="nodeclareperson" width="100" />
	  	<odin:gridColumn  header="单位申报人员查询" dataIndex="query" renderer="Query" width="140" isLast="true"/>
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
	    var aaz001 = document.all.aaz001.value;	    
		odin.loadPageGridWithQueryParams("queryList",{aaz001:aaz001});	 
	});
</script>
</body>
</html>

