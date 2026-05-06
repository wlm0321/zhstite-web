<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>非常规单病种明细</title>
<odin:head/>
<script type="text/javascript" src="getKfz4Stub.js"></script>
</head>
<body>

<odin:gridSelectColJs name="eaz006" codeType="eaz006" ></odin:gridSelectColJs>  
<odin:editgrid property="kfz4"  width="634" height="228" topBarId="myToolBar" autoFill="false" counting="true" grouping="true" groupCol="费用分组"  autoFill="false">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="eaz006"/>
	  <odin:gridDataCol name="eaz014" /> 
	  <odin:gridDataCol name="ekb022" /> 
	  <odin:gridDataCol name="eke043" />
	  <odin:gridDataCol name="ake030"/>
	  <odin:gridDataCol name="akb094" /> 
	  <odin:gridDataCol name="费用分组" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn  header="非常规大类" width="80" dataIndex="eaz006" editor="select"  edited="false"/>
	  <odin:gridColumn  header="单病种人次" width="90" dataIndex="eaz014" countType="sum" edited="false"/>
	  <odin:gridColumn  header="单病种定额" width="80" dataIndex="ekb022" edited="false" />
	  <odin:gridColumn  header="统筹定额" width="80" dataIndex="eke043" edited="false"/> 
	  <odin:gridColumn  header="单病种材料费用" width="90" dataIndex="ake030" countType="sum" edited="false" />  
	  <odin:gridColumn  header="应支付金额" dataIndex="akb094"  edited="false" countType="sum" width="150" />
	  <odin:gridColumn  hidden="true" dataIndex="费用分组" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	    
</body>
<script>
	var obj = window.dialogArguments;
	Ext.onReady(function(){
	   var eaz024=obj.eaz024;
	   var qDTO={};
	   qDTO.eaz024 = eaz024;
       getKfz4(qDTO,getKfz4Success,null);
	});
	function getKfz4Success(response){
       var store=Ext.getCmp("kfz4").store;
  	   var data=new Array(response.data.length);
  	   for(var i=0;i<response.data.length;i++){
  			data[i]=new Ext.data.Record({});
  			data[i].data.eaz006=response.data[i].eaz006;	
  			data[i].data.eaz014=response.data[i].eaz014;
  			data[i].data.ekb022=response.data[i].ekb022;
  			data[i].data.eke043=response.data[i].ekb009;
  			data[i].data.ake030=response.data[i].ake030;
  			data[i].data.akb094=response.data[i].akb094;
  	   }  		
  	   store.removeAll();
  	   store.add(data);     
	}
</script>
</html>

