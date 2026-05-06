<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医疗结算明细</title>
<odin:head/>
<script type="text/javascript" src="queryEspItemStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script>
</script>
<odin:editgrid property="grid2" title="结算明细信息" counting="true" grouping="true" groupCol="费用统计" width="768" height="300">
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaz217" />	  
	  <odin:gridDataCol name="ake010" />
	  <odin:gridDataCol name="akc264" type="float"/>   
	  <odin:gridDataCol name="akc228" type="float"/>
	  <odin:gridDataCol name="eke060" type="float" />
	  <odin:gridDataCol name="ake051" type="float" />
	  <odin:gridDataCol name="费用统计" />
	  <odin:gridDataCol name="akb081" type="float" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn/>
	  <odin:gridColumn  header="就诊ID" id="yes" dataIndex="aaz217"/>
	  <odin:gridColumn  header="结算日期" dataIndex="ake010" />
	  <odin:gridColumn  header="医保费用" countType="sum" dataIndex="akc264" />
	  <odin:gridColumn  header="自付金额" countType="sum" dataIndex="akc228" />
	  <odin:gridColumn  header="自理金额" countType="sum" dataIndex="eke060" />
	  <odin:gridColumn  header="自费金额" countType="sum" dataIndex="ake051" />
	  <odin:gridColumn  header="费用统计" hidden="true" dataIndex="费用统计" />
	  <odin:gridColumn  header="费用总额" countType="sum" dataIndex="akb081" isLast="true" />
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
<script>
    var obj = window.dialogArguments;
	Ext.onReady(function(){
		query();
	  	});
	function query(){
		var eblDTO={};
		eblDTO.aac001=obj.aac001;
		eblDTO.startDate=obj.startDate;
		eblDTO.endDate=obj.endDate;
		queryEspItem(eblDTO,getInfoSuccess,null);
		}
	function getInfoSuccess(response){
		var gridStore=Ext.getCmp("grid2").store;
	  	var gridData=new Array(response.data.kc24List.length); 
		for(var i=0;i<response.data.kc24List.length;i++){		
			gridData[i]=new Ext.data.Record({});
			gridData[i].data.aaz217=(response.data.kc24List[i]).aaz217;
			gridData[i].data.ake010=(response.data.kc24List[i]).ake010;
			gridData[i].data.akc264=(response.data.kc24List[i]).akc264;
			gridData[i].data.akc228=(response.data.kc24List[i]).akc228;
			gridData[i].data.eke060=(response.data.kc24List[i]).eke060;
			gridData[i].data.ake051=(response.data.kc24List[i]).ake051;
			gridData[i].data.akb081=(response.data.kc24List[i]).akb081;
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
</script>
</body>
</html>

