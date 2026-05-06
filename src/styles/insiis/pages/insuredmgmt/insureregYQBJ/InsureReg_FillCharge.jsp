<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>最近的历史补缴信息</title>
<odin:head/>
</head>

<body>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:editgrid  property="grid3"  title="个人应征明细信息" counting="true" grouping="true" groupCol="year"  autoFill="false"  width="804" height="390" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	  	<odin:gridDataCol name="aae180"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	  	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="80" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="80"/>
		<odin:gridColumn  header="费款所属期" dataIndex="aae002" edited="false" width="80"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="120"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aae180" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="80"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
	  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="140" editor="select" codeType="AAE078" edited="false"/>
	  	<odin:gridColumn  header="到账年月" dataIndex="aae079" width="80" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>

<table border="0" id="myform1" align="center" width="102%"  cellpadding="0" cellspacing="0">
    <tr align="center">
        <td width="40%"></td>
        <td><odin:button text="&nbsp确定&nbsp" handler="windowClose"/></td>
        <td><odin:button text="&nbsp取消&nbsp" handler="cancelOperationLog"/></td>
        <td width="40%"></td>
    </tr> 
</table>
<script>
	Ext.onReady(function(){	
	    var response = window.dialogArguments;	
        getInsureCollectInfoSuccess(response);
	});
	function getInsureCollectInfoSuccess(response){
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
            collectData[i].data.year=response.data.ac43Lst[i].year;
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;	
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aae180=response.data.ac43Lst[i].aae180;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;	
            collectData[i].data.aae079=response.data.ac43Lst[i].aae079;
  		} 
  		collectStore.removeAll();
  		collectStore.add(collectData);  	
	}
	function fail(response){
	    odin.showErrorMessage(response);
	}
	function windowClose(){
	    window.close();
	}
	function cancelOperationLog(){
	    window.returnValue="openLog";
	    window.close();
	}
</script>
</body>
</html>

