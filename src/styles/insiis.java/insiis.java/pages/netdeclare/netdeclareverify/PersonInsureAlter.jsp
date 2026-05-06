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
               <odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"/>
               <odin:textEdit property="aac006" label="出生日期" readonly="true"/>
		 </tr>
		 <tr>
               <odin:select property="aac009" label="户口性质" codeType="AAC009" readonly="true"/>
               <odin:select property="aac005" label="民族" codeType="AAC005" readonly="true"/>
               <odin:textEdit property="aac007" label="参加工作日期" readonly="true"/>
		 </tr>
		 <tr>
               <odin:select   property="aaz315" label="参保原因" codeType="AAE160" readonly="true"/>
               <odin:textEdit property="aac039" label="缴费工资" readonly="true"/>
               <odin:select property="aac013" label="用工性质" codeType="AAC013" readonly="true"/>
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
	  <odin:gridDataCol name="aae035" /> 
	  <odin:gridDataCol name="eac066" /> 
	  <odin:gridDataCol name="aae180" />
	  <odin:gridDataCol name="eaz036"/>
	  <odin:gridDataCol name="aaz289"  /> 
	  <odin:gridDataCol name="aab033" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridColumn  id="yes" header="险种类型" width="80" dataIndex="aae140" editor="select"  edited="false"/>
	  <odin:gridColumn   header="本次参保日期" width="90" dataIndex="aae035"  edited="false"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" edited="false" editor="select" />
	  <odin:gridColumn  header="缴费基数" width="80" dataIndex="aae180" edited="false" editor="number" decimalPrecision="2" /> 
	  <odin:gridColumn  header="补缴开始年月" width="90" dataIndex="eaz036" edited="false" />  
	  <odin:gridColumn  header="征缴费率" dataIndex="aaz289" codeType="AAZ289"  edited="false" editor="select" width="150"/>
	  <odin:gridColumn  header="征收方式" dataIndex="aab033" codeType="AAB033" edited="false" editor="select" width="150" isLast="true"/>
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
	   document.all.aac003.value=response.data.ac21.aac003;
	   document.all.aac007.value=response.data.ac21.aac007;
	   document.all.aac039.value=response.data.ac21.aac039;
	   odin.setSelectValue('aac004',response.data.ac21.aac004);
	   odin.setSelectValue('aac009',response.data.ac21.aac009);
	   odin.setSelectValue('aac005',response.data.ac21.aac005);
       odin.setSelectValue('aaz315',response.data.ac21.aaz315);
       odin.setSelectValue('aac013',response.data.ac21.aac013);
       
       var ac22Store=Ext.getCmp("ac22").store;
  	   var ac22Data=new Array(response.data.ac22Lst.length);
  	   for(var i=0;i<response.data.ac22Lst.length;i++){
  			ac22Data[i]=new Ext.data.Record({});
  			ac22Data[i].data.check=true;
  			ac22Data[i].data.aae140=response.data.ac22Lst[i].aae140;	
  			ac22Data[i].data.aae035=response.data.ac22Lst[i].aae035;
  			ac22Data[i].data.aaz289=response.data.ac22Lst[i].aaz289;
  			ac22Data[i].data.aae180=response.data.ac22Lst[i].aae180;
  			ac22Data[i].data.eac066=response.data.ac22Lst[i].eac066;
  			ac22Data[i].data.eaz036=response.data.ac22Lst[i].eaz036;
  			ac22Data[i].data.aab033=response.data.ac22Lst[i].aab033;
  	   }  		
  	   ac22Store.removeAll();
  	   ac22Store.add(ac22Data);     
	}
</script>
</html>

