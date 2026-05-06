<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>1</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="getHangAccountInfoStub.js"></script>
<body>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:editgrid  property="account"  autoFill="false"  width="260" height="300">
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="aae140"/>	
	    <odin:gridDataCol name="aae002"/>	
	  	<odin:gridDataCol name="aae020" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="80"/>
	  	<odin:gridColumn  header="挂账时间" dataIndex="aae002" width="70" />
	  	<odin:gridColumn  header="挂账金额" dataIndex="aae020" width="80"  isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
</body>
<script type="text/javascript">
   var aaz001;
   Ext.onReady(function(){ 
       aaz001=window.parent.aaz001_2.value;
       if(aaz001==null||aaz001==""){
          alert("请先输入单位编码查询挂账金额");
          parent.odin.ext.getCmp('hangAccount').hide();
          return false;
       }       
       getHangAccountInfo(aaz001,getHangAccountInfoSuccess,null,true,true);
   });

   function windowClose(){
        parent.odin.ext.getCmp('hangAccount').hide();
   }
  
   function getHangAccountInfoSuccess(response){
  		var accountStore=Ext.getCmp("account").store;
  		var accountData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			accountData[i]=new Ext.data.Record({});
  			accountData[i].data.aae140=response.data[i].aae140;	
  			accountData[i].data.aae002=response.data[i].aae002;
  			accountData[i].data.aae020=response.data[i].aae020;
  		}  		
  		accountStore.removeAll();
  		accountStore.add(accountData);     
     }
</script>
</html>


