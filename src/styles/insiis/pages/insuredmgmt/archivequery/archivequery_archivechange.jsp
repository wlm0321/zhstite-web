<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>变更信息</title> 

</head>
<body>
<%
  //String aae002=request.getParameter("aaz002");
  //out.println(aae002);
%>
<script type="text/javascript" src="getPersonChangeInfoStub.js"></script>

<odin:editgrid property="ac31"  title="人员基本信息变更" autoFill="false"  width="485" height="320">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae121" />
  <odin:gridDataCol name="aae123" />
  <odin:gridDataCol name="aae124" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="变更项中文含义" width="120" dataIndex="aae121" />
  <odin:gridColumn  header="变更前信息" width="120" dataIndex="aae123" />
  <odin:gridColumn  header="变更后信息" width="120" dataIndex="aae124" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>   
<odin:hidden property="aaz002" value='<%=request.getParameter("aaz002") %>'/>
<odin:hidden property="changeFlag" value='<%=request.getParameter("changeFlag") %>'/>
<odin:hidden property="archiveFlag" value='<%=request.getParameter("archiveFlag") %>'/>
<odin:hidden property="propertyFlag" value='<%=request.getParameter("propertyFlag") %>'/>
<script>
	Ext.onReady(function(){
	    var aaz002=document.all.aaz002.value;
	    var changeFlag=document.all.changeFlag.value;
	    var archiveFlag=document.all.archiveFlag.value;
        var propertyFlag=document.all.propertyFlag.value;
		getPersonChangeInfo(aaz002,changeFlag,archiveFlag,propertyFlag,getPersonChangeInfo2Success,null);
	
	});
	
	function getPersonChangeInfo2Success(response){
  		var ac31Store=Ext.getCmp("ac31").store;
  		var ac31Data=new Array(response.data.ac31Lst.length);
  		for(var i=0;i<response.data.ac31Lst.length;i++){
  			ac31Data[i]=new Ext.data.Record({});
            ac31Data[i].data.aae121=response.data.ac31Lst[i].aae121;
            ac31Data[i].data.aae123=response.data.ac31Lst[i].aae123;
            ac31Data[i].data.aae124=response.data.ac31Lst[i].aae124;
        }
  		ac31Store.removeAll();
  		ac31Store.add(ac31Data);     	
	}	
</script>
</body>
</html>

