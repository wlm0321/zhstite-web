<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>已经修改过的人员信息</title>
<script type="text/javascript" src="getPersonChangedByAac001Stub.js"></script>
</head>
<body>
<odin:base>
<odin:editgrid property="grid4"  title="人员变更信息" width="784" height="388" autoFill="false"  >
		<odin:gridJsonDataModel>
		    <odin:gridDataCol name="aae121"/>
		    <odin:gridDataCol name="aae123"/>
			<odin:gridDataCol name="aae124" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="变更项目" width="100"
				dataIndex="aae121" edited="false"/>	
			<odin:gridColumn  header="变更前信息" width="100"
				dataIndex="aae123" edited="false"/>	
			<odin:gridColumn header="变更后信息" width="150" dataIndex="aae124" 
				edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
<script>
	Ext.onReady(function(){
	    var aac001='<%=request.getParameter("aac001")%>';
        if(aac001!="null"&&aac001!=""){
	        getPersonChangedByAac001(aac001,getPersonChangedByAac001Success,failfun);	
	    }	
	});
    //////////////////////获取修改的人员信息回调成功///////////////////////////////////////
    function getPersonChangedByAac001Success(response){
         var ab10Store=Ext.getCmp("grid4").store;
	  	 var ab10Data=new Array(response.data.ac31Lst.length);
	  	 for(var i=0;i<response.data.ac31Lst.length;i++){
  			ab10Data[i]=new Ext.data.Record({});
  			ab10Data[i].data.aae121=response.data.ac31Lst[i].aae121;
  	        ab10Data[i].data.aae123=response.data.ac31Lst[i].aae123;
  	        ab10Data[i].data.aae124=response.data.ac31Lst[i].aae124;
          }      			
  		 ab10Store.removeAll();
  		 ab10Store.add(ab10Data);  	
    }
    ///////////////////////回调失败//////////////////////////////////////
    function failfun(response){
    	odin.showErrorMessage(response);
    }
</script>
</odin:base>
</body>
</html>

