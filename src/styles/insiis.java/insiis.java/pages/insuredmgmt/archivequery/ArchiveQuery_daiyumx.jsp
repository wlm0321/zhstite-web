<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇明细</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src="tab8_1dbclickStub.js"></script>
<script type="text/javascript" src="tab8_2dbclickStub.js"></script>
	<script>
	var obj = window.dialogArguments;
	Ext.onReady(function(){ 
		var aac001=obj.aac001;
		var eaz047=obj.eaz047;
		if(aac001!=null){
		tab8_1dbclick(aac001,succ1,null);
		}else if (eaz047!=null){
		tab8_2dbclick(eaz047,succ2,null);
		}
	});
	 function succ1(response){
	 	var gridStore=Ext.getCmp("daiyumx").store;
  		var gridData=new Array(response.data.ac60ac61List.length);
  		for(var i=0;i<response.data.ac60ac61List.length;i++){
  			gridData[i]=new Ext.data.Record({});
			gridData[i].data.aae019 =response.data.ac60ac61List[i].aae019 ;
			gridData[i].data.aaa037 =response.data.ac60ac61List[i].aaa037 ;
  			}	
  			gridStore.removeAll();
			gridStore.add(gridData);
	 }
	 
	 function succ2(response){
	 	var gridStore=Ext.getCmp("daiyumx").store;
  		var gridData=new Array(response.data.ac82ac83List.length);
  		for(var i=0;i<response.data.ac82ac83List.length;i++){
  			gridData[i]=new Ext.data.Record({});
			gridData[i].data.aae019 =response.data.ac82ac83List[i].aae019 ;
			gridData[i].data.aaa037 =response.data.ac82ac83List[i].aaa037 ;
  			}	
  			gridStore.removeAll();
			gridStore.add(gridData);
	 }
	</script>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>  
     	<odin:editgrid property="daiyumx" autoFill="false" width="300" height="220"  title="待遇信息">
		<odin:gridJsonDataModel>
	     <odin:gridDataCol name="aaa037" />
		  <odin:gridDataCol name="aae019" isLast="true"/>     
		</odin:gridJsonDataModel>
		<odin:gridColumnModel> 
		  <odin:gridColumn  header="待遇项目名称"  dataIndex="aaa037" width="150"/>	
		  <odin:gridColumn  header="金额" dataIndex="aae019" width="100" isLast="true"/>	
		</odin:gridColumnModel>
		<odin:gridJsonData>
			 	{
			        data:[]
			    }				
		</odin:gridJsonData>
		</odin:editgrid>
</odin:base>
</body>

