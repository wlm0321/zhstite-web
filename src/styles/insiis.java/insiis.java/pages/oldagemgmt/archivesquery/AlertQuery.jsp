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
<script type="text/javascript" src="AlertQuery.js"></script>
<script type="text/javascript" src="AlertQueryStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>修改查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<odin:grid property="gridItem"  title="修改查询" width="770" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="eae015" />
  <odin:gridDataCol name="eae001" />
  <odin:gridDataCol name="eae016" />
  <odin:gridDataCol name="eae017" /> 
  <odin:gridDataCol name="eae018" />  
  <odin:gridDataCol name="eic021" />
  <odin:gridDataCol name="aae011"/>
  <odin:gridDataCol name="aae036" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="50"/>
  <odin:gridColumn  header="字段名" dataIndex="eae015" width="100"  hidden="true"/>
  <odin:gridColumn  header="表名" dataIndex="eae001"  width="100"  hidden="true"/>
  <odin:gridColumn  header="字段中文名" dataIndex="eae016" width="100"/>
  <odin:gridColumn  header="老数据" dataIndex="eae017" width="100"/>
  <odin:gridColumn  header="新数据" dataIndex="eae018" width="100"/>
  <odin:gridColumn  header="修改原因" dataIndex="eic021" width="150" />
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="60"/>
  <odin:gridColumn  header="经办日期" dataIndex="aae036" width="110" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<script>
	Ext.onReady(function(){
		
		AlertQuery1(<%=aac001%>);
	});
</script>
</odin:base>
</body>
</html>

