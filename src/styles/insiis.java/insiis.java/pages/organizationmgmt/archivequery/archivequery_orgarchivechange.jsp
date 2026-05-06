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
<script type="text/javascript" src="getOrgChangeInfoStub.js"></script>
<odin:editgrid property="ae19"  title="单位基本信息变更" autoFill="false"  width="500" height="340">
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
<script>
	Ext.onReady(function(){
	    var aaz002=document.all.aaz002.value;
	    var changeFlag=document.all.changeFlag.value;
	    var archiveFlag=document.all.archiveFlag.value;
		getOrgChangeInfo(aaz002,changeFlag,archiveFlag,getOrgChangeInfoSuccess,null);
	
	});
	
	function getOrgChangeInfoSuccess(response){
  		var ae19Store=Ext.getCmp("ae19").store;
  		var ae19Data=new Array(response.data.ae19Lst.length);
  		for(var i=0;i<response.data.ae19Lst.length;i++){
  			ae19Data[i]=new Ext.data.Record({});
            ae19Data[i].data.aae121=response.data.ae19Lst[i].aae121;
            ae19Data[i].data.aae123=response.data.ae19Lst[i].aae123;
            ae19Data[i].data.aae124=response.data.ae19Lst[i].aae124;
        }
  		ae19Store.removeAll();
  		ae19Store.add(ae19Data);     	
	}	
</script>
</body>
</html>

