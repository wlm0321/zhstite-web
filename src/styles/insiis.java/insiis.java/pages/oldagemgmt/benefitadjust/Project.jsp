<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String eae003 = request.getParameter("eae003");
	
%>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script>

	var eae003=<%=eae003%>;
	function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		var grid=Ext.getCmp('gridItemProject');
		var record=grid.getSelectionModel().getSelections()[0];
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
</script>
<script type="text/javascript" src="addProjStub.js"></script>
<script type="text/javascript" src="Project.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>新增项目</title>
<odin:head/>
<odin:MDParam></odin:MDParam> 
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae003" codeType="EAE003"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae004" codeType="EAE004"></odin:gridSelectColJs>
<odin:grid property="gridItemProject"  title="项目信息" width="680" height="439" autoFill="false" rowDbClick="doDbClick">
<odin:gridDataModel>
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" /> 
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="eae003" />   
  <odin:gridDataCol name="eae004" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="项目代码" dataIndex="aaa036" width="100"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="120"/>
  <odin:gridColumn  header="险种类型" dataIndex="aae140" codeType="AAE140" edited="false" editor="select" width="120"/>
  <odin:gridColumn  header="待遇类别" dataIndex="eae003" codeType="EAE003" edited="false" editor="select" width="120"/>
  <odin:gridColumn  header="项目支付类型" dataIndex="eae004" edited="false" editor="select" codeType="EAE004" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{ 
        data:[]
    }
</odin:gridJsonData>	 	
</odin:grid>
<script>		
		retrieveProjllkkInfo();
</script>
</odin:base>
</body>
</html>

