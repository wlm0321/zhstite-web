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

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:editgrid property="ab34"  title="单位险种变更明细" autoFill="false"  width="500" height="340">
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
	    getOrgChangeInfo(aaz002,changeFlag,archiveFlag,getOrgChangeInfo1Success,null);		
	});
	
	function getOrgChangeInfo1Success(response){
  		var ab34Store=Ext.getCmp("ab34").store;
  		var ab34Data=new Array(response.data.ab34Lst.length);
  		for(var i=0;i<response.data.ab34Lst.length;i++){
  			ab34Data[i]=new Ext.data.Record({});
            ab34Data[i].data.aae140=response.data.ab34Lst[i].aae140;
            ab34Data[i].data.aae121=response.data.ab34Lst[i].aae121;
            ab34Data[i].data.aae123=response.data.ab34Lst[i].aae123;
            ab34Data[i].data.aae124=response.data.ab34Lst[i].aae124;
        }
  		ab34Store.removeAll();
  		ab34Store.add(ab34Data);     	
	}
</script>
</body>
</html>

