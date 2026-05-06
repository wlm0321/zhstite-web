<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位基本信息</title>
<odin:head/>
<script type="text/javascript" src="getOrgBasePropertyInfoStub.js"></script>
</head>
<body>
 
<odin:editgrid property="org"  width="380" height="200"  autoFill="false" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="key"/>
	  <odin:gridDataCol name="value" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn header="单位属性"  width="150" dataIndex="key" />
	  <odin:gridColumn  header="单位信息" dataIndex="value"  width="200" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="aab030" value='<%=request.getParameter("aab030") %>'/>
<script>
	Ext.onReady(function(){
	    var aab030=document.all.aab030.value;
	    if(aab030!=""){
		     getOrgBasePropertyInfo(aab030,getOrgBasePropertyInfoSuccess,getOrgBasePropertyInfoFail);
		}
	});
	
	function getOrgBasePropertyInfoSuccess(response){
  		var orgStore=Ext.getCmp("org").store;
  		var orgData=new Array();
  		for(var i=0;i<response.data.length;i++){
  			orgData[i]=new Ext.data.Record({});
            orgData[i].data.key=response.data[i].key;
            orgData[i].data.value=response.data[i].value;
        }
  		orgStore.removeAll();
  		orgStore.add(orgData);     	
	}
	function getOrgBasePropertyInfoFail(response){
        odin.showErrorMessage(response);   	
	}		
</script>
</body>
</html>

