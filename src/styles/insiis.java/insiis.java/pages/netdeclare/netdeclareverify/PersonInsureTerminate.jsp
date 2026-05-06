<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="getNetDeclareAlterInfoStub.js"></script>
</head>
<body>
<odin:groupBox title="人员基本信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
		 <tr>
               <odin:textEdit property="aac003" label="姓名" readonly="true"/>
               <odin:textEdit property="aae044" label="单位名称" readonly="true"/>
               <odin:textEdit   property="aaz316" label="中断时间" readonly="true"/>
		 </tr>
		 <tr>
               <odin:select property="aaz317" label="中断原因" codeType="AAE160" readonly="true"/>
		 </tr>			   		   		   			   			   
	  </table>	
</odin:groupBox>  
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>  
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>  
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs> 
<odin:editgrid property="ac22"  width="734" height="228" topBarId="myToolBar"  autoFill="false">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac066" /> 
	  <odin:gridDataCol name="aae180" />
	  <odin:gridDataCol name="aaz289"  /> 
	  <odin:gridDataCol name="aab033" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn  id="yes" header="险种类型" width="80" dataIndex="aae140" editor="select"  edited="false"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" edited="false" editor="select" />
	  <odin:gridColumn  header="缴费基数" width="80" dataIndex="aae180" edited="false" editor="number" decimalPrecision="2" /> 
	  <odin:gridColumn  header="征缴费率" dataIndex="aaz289" codeType="AAZ289"  edited="false" editor="select" width="180"/>
	  <odin:gridColumn  header="征收方式" dataIndex="aab033" codeType="AAB033" edited="false" editor="select" width="180" isLast="true"/>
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
	   var cae001=window.parent.cae001.value;
	   var cae002=window.parent.cae002.value;
       getNetDeclareAlterInfo(cae001,cae002,getNetDeclareAlterInfoSuccess,null,true,true);
	});
	function getNetDeclareAlterInfoSuccess(response){
       document.all.aac003.value=response.data.ac23.aac003;
       document.all.aae044.value=response.data.ac23.aae044;
       document.all.aaz316.value=response.data.ac23.aaz316;
       odin.setSelectValue('aaz317',response.data.ac23.aaz317);
       var ac22Store=Ext.getCmp("ac22").store;
  	   var ac22Data=new Array(response.data.insureLst.length);
  	   for(var i=0;i<response.data.insureLst.length;i++){
  			ac22Data[i]=new Ext.data.Record({});
  			ac22Data[i].data.check=true;
  			ac22Data[i].data.aae140=response.data.insureLst[i].aae140;	
  			ac22Data[i].data.aaz289=response.data.insureLst[i].aaz289;
  			ac22Data[i].data.aae180=response.data.insureLst[i].aae180;
  			ac22Data[i].data.eac066=response.data.insureLst[i].eac066;
  			ac22Data[i].data.aab033=response.data.insureLst[i].aab033;
  	   }  		
  	   ac22Store.removeAll();
  	   ac22Store.add(ac22Data);     
	}
</script>
</html>

