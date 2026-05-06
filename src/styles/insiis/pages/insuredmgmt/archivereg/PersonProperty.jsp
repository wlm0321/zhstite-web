<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员基本信息</title>
<odin:head/>
<script type="text/javascript" src="getPersonBasePropertyInfoStub.js"></script>
</head>
<body>

<odin:editgrid property="ac01"  width="404" height="308"  autoFill="false" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="key"/>
	  <odin:gridDataCol name="value" type="float"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn header="人员属性"  width="150" dataIndex="key" />
	  <odin:gridColumn  header="人员信息" dataIndex="value"  width="200" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="aae135" value='<%=request.getParameter("aae135") %>'/>
<script>
	Ext.onReady(function(){
	    var idCard=document.all.aae135.value;
	    if(idCard!=""){
		    getPersonBasePropertyInfo(idCard,getPersonBasePropertyInfoSuccess,getPersonBasePropertyInfoFail);
		}
	
	});
	
	function getPersonBasePropertyInfoSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({});
            ac01Data[i].data.key=response.data[i].key;
            ac01Data[i].data.value=response.data[i].value;
        }
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data);     	
	}
	function getPersonBasePropertyInfoFail(response){
        odin.showErrorMessage(response);   	
	}		
</script>
</body>
</html>

