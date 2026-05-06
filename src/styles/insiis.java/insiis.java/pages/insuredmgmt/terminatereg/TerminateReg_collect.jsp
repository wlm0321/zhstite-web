<%@ page language="java" contentType="text/html" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员险种欠费信息</title>
<odin:head/>
</head>
<script type="text/javascript" src="getCollectArrearageStub.js"></script>
<script>
    function getInsureCollect(){
      var aac001=document.all.aac001.value;
      if(aac001 != ""){
        	getCollectArrearage(aac001,getInsureCollectSuccess,null);
       	}
    }
    function getInsureCollectSuccess(response){
  		var ac43Store=Ext.getCmp("ac43").store;
  		var ab43Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab43Data[i]=new Ext.data.Record({});
  			ab43Data[i].data.aae140=response.data[i].aae140;
  			ab43Data[i].data.aae003=response.data[i].aae003;	
            ab43Data[i].data.aae180=response.data[i].aae180;
            ab43Data[i].data.eac003=response.data[i].eac003;
  			ab43Data[i].data.aae058=response.data[i].aae058; 	
  			ab43Data[i].data.aae020=response.data[i].aae020; 
  			ab43Data[i].data.aae022=response.data[i].aae022; 		
  		} 
  		ac43Store.removeAll();
  		ac43Store.add(ab43Data);
    }


</script>

<body onload="getInsureCollect()">

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>

<odin:editgrid property="ac43" title="险种欠费信息" width="770" height="490" autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aae003" />   
  <odin:gridDataCol name="aae180"/>
  <odin:gridDataCol name="eac003"/>
  <odin:gridDataCol name="aae058"/>
  <odin:gridDataCol name="aae020"/>
  <odin:gridDataCol name="aae022" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="险种"  width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  <odin:gridColumn  header="对应费款所属期" width="120" dataIndex="aae003" edited="false"/>
  <odin:gridColumn  header="人员缴费基数" width="100"  dataIndex="aae180" edited="false"/>
  <odin:gridColumn  header="缴费月数" width="80" dataIndex="eac003" edited="false"/>
  <odin:gridColumn  header="总金额" width="80" dataIndex="aae058" edited="false"/>
  <odin:gridColumn  header="单位应缴金额" width="80" dataIndex="aae020" edited="false" />
  <odin:gridColumn  header="个人应缴金额" width="80" dataIndex="aae022" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>
<odin:hidden property="aac001" value="<%=request.getParameter("aac001")%>"/>
</body>
</html>

