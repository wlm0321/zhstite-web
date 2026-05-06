<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<script type="text/javascript" src="CalParam.js"></script> 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>计算过程参数</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<div id="gridDiv_grid2"></div>
<odin:grid property="griddata" applyTo="gridDiv_grid2" title="计算过程参数" width="738" height="340">
<odin:gridDataModel>
  <odin:gridDataCol name="eia004" />
  <odin:gridDataCol name="eia005"/>
  <odin:gridDataCol name="eia008" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="规则编码" width="100" dataIndex="eia004" />
  <odin:gridColumn  header="规则名称" dataIndex="eia005" width="200" />  
  <odin:gridColumn  header="值" dataIndex="eia008" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>

</odin:base>
</body>
</html>

