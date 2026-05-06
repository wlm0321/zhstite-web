<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="retrieveOldAccountInfoStub.js"></script>
<script type="text/javascript" src="OldAccount.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老账户信息</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:grid property="gridItem"  title="养老账户信息" width="770" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aic200" />
  <odin:gridDataCol name="aic201" /> 
  <odin:gridDataCol name="aic340" /> 
  <odin:gridDataCol name="aic202" />
  <odin:gridDataCol name="total" />  
  <odin:gridDataCol name="eia001" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="年度" dataIndex="aae001" width="100"/>
  <odin:gridColumn  header="险种类型" dataIndex="aae140" edited="false" editor="select" codeType="AAE140" width="100"/>
  <odin:gridColumn  header="年初帐户存储额" dataIndex="aic200" width="100"/>
  <odin:gridColumn  header="本年帐户利息" dataIndex="aic201" width="100"/>
  <odin:gridColumn  header="本年帐户支出" dataIndex="aic340" width="100"/>
  <odin:gridColumn  header="年帐户支出额产生的利息" dataIndex="aic202" width="100"/>
  <odin:gridColumn  header="本年末帐户储存额" dataIndex="total" width="100"  decimalPrecision="2" renderer="defaultSumRender"/>
  <odin:gridColumn  header="记帐利率" dataIndex="eia001" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<script>
	Ext.onReady(function(){
		retrievehhhOldInfo();
	});
</script>
</odin:base>
</body>
</html>

