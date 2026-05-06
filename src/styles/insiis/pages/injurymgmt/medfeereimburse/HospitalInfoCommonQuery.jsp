<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>医院基本信息通用查询</title>
<odin:head/>
<script type="text/javascript" src="getHospitalInfoStub.js"></script>

</head>
<body>
<odin:base>
<odin:groupBox title="查询条件">
	<table align="center" width="100%" >
	<odin:tabLayOut/>
	<tr>
		<odin:textEdit property="akb020" label="医疗机构编号"/>
		<odin:textEdit property="aae044" label="医疗机构名称"/>
		<odin:select property="aka101" label="医院等级" codeType="AKA101"/>
	</tr>
	</table>
</odin:groupBox>

<odin:hidden property="aac001"/>
<odin:hidden property="akb022"/>
<odin:hidden property="flag"/>

<odin:gridSelectColJs name="aka101" codeType="aka101"/>

<odin:grid property="queryList" title="查询结果" isFirstLoadData="false" rowDbClick="doDbClick" autoFill="true" forceNoScroll="false" 
	width="780" height="300">
	<odin:gridJsonDataModel id="aaz107" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz107" />
	  	<odin:gridDataCol name="akb020"/>
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="aaa161" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="医疗机构ID" dataIndex="aaz107"/>
		<odin:gridColumn  header="医疗机构编号" dataIndex="akb020"/>
		<odin:gridColumn  header="医疗机构名称" dataIndex="aae044"/>
		<odin:gridColumn  header="医院等级" dataIndex="aka101" editor="select" codeType="AKA101" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:grid>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="查询" handler="query"/></td>
    			<td width="60"><odin:button text="确定" handler="doDbClick"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 

<script type="text/javascript">

	Ext.onReady(function(){
		document.all.aac001.value=<%=request.getParameter("aac001")%>;
		var aac001 = document.all.aac001.value;	
		document.all.flag.value = "1";	
		document.all.akb022.value = "";
	});
	
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		//alert(grid == null);
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aaz107);
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	
	function query(){
		odin.ext.getCmp('queryList').store.removeAll();
		var dto={};
		dto.akb020 = document.all.akb020.value;
		dto.aae044 = document.all.aae044.value;
		dto.aka101 = document.all.aka101.value;
		dto.aac001 = document.all.aac001.value;
		dto.akb022 = document.all.akb022.value;
		dto.flag = document.all.flag.value;
  		getHospitalInfo(dto,querySuccess,null);
	}
	
	function querySuccess(response){
     	var queryListStore=Ext.getCmp("queryList").store;
  		var queryListData=new Array(response.data.length);
  		//var aaz001=document.all.aaz001.value; 
  		for(var i=0;i<response.data.length;i++){
  			queryListData[i]=new Ext.data.Record({});
  			queryListData[i].data.akb020=response.data[i].akb020;
  			queryListData[i].data.aae044=response.data[i].aae044;
  			queryListData[i].data.aka101=response.data[i].aka101;
  			queryListData[i].data.aaz107=response.data[i].aaz107;
  		}       			
  		queryListStore.removeAll();
  		queryListStore.add(queryListData);  		
    }   
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
	
</script>

</odin:base>
</body>
</html>

