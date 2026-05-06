<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位征缴险种核定人数记录</title>
<odin:head/>
<script type="text/javascript" src="getCollectAmountAlterInfoByAaz308Stub.js"></script>
</head>
<body>
<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>

<odin:editgrid property="collectnum" width="260" height="204" autoFill="false">
	<odin:gridJsonDataModel>
		      <odin:gridDataCol name="aae140" />
		      <odin:gridDataCol name="eab023" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn id="yes" header="险种编码" dataIndex="aae140" width="100" countType="AAE140" editor="select" edited="false" />
		<odin:gridColumn header="核定人数" width="100"  edited="false" dataIndex="eab023"  isLast="true" />
	</odin:gridColumnModel> 
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>
</odin:editgrid> 
</body>
<script>
	Ext.onReady(function(){
	   var aaz308 = window.dialogArguments;
	   if(aaz308!=null&&aaz308!=""){
	      getCollectAmountAlterInfoByAaz308(aaz308,getCollectAmountAlterInfoByAaz308Success,null,true,true);
	   }
	});
	function getCollectAmountAlterInfoByAaz308Success(response){
        var collectStore=Ext.getCmp("collectnum").store;
  		var collectData=new Array(response.data.amountLst.length);
  		for(var i=0;i<response.data.amountLst.length;i++){
  			collectData[i]=new Ext.data.Record({});
  			collectData[i].data.aae140=response.data.amountLst[i].aae140; 
  			collectData[i].data.eab023=response.data.amountLst[i].eab023;
  		}
  		collectStore.removeAll();
  		collectStore.add(collectData);         
	}
	
</script>
</html>

