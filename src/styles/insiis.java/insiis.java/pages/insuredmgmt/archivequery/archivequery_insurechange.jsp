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

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:editgrid property="ac24"  title="人员参保记录变更明细" autoFill="false"  width="485" height="320">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aae121" />
  <odin:gridDataCol name="aae123" />
  <odin:gridDataCol name="aae124" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="变更险种" width="100" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>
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

<script>
	Ext.onReady(function(){
	    var aaz002=document.all.aaz002.value;
	    var changeFlag=document.all.changeFlag.value;
	    var archiveFlag=document.all.archiveFlag.value;
	    var propertyFlag='<%=request.getParameter("propertyFlag") %>';
	    getPersonChangeInfo(aaz002,changeFlag,archiveFlag,propertyFlag,getPersonChangeInfo1Success,null);		
	});
	
	function getPersonChangeInfo1Success(response){
  		var ac24Store=Ext.getCmp("ac24").store;
  		var ac24Data=new Array(response.data.ac24Lst.length);
  		for(var i=0;i<response.data.ac24Lst.length;i++){
  			ac24Data[i]=new Ext.data.Record({});
            ac24Data[i].data.aae140=response.data.ac24Lst[i].aae140;
            ac24Data[i].data.aae121=response.data.ac24Lst[i].aae121;
            ac24Data[i].data.aae123=response.data.ac24Lst[i].aae123;
            ac24Data[i].data.aae124=response.data.ac24Lst[i].aae124;
        }
  		ac24Store.removeAll();
  		ac24Store.add(ac24Data);     	
	}
</script>
</body>
</html>

