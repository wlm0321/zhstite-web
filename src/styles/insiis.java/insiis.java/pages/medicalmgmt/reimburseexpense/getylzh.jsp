<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
 
<odin:head/>
<odin:MDParam></odin:MDParam>


</head>
 
<body>
 <odin:base>
 <script>
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
 	if(obj.value<document.all.aae030.value){
 		alert("开始时间不能大于结束时间！");
 		obj.value="";
 	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function special(){
if(document.all.ake003.value=='1'){
//alert(document.all.ake001.value);
 
		var obj ={};
		obj.biaoji="1";
		obj.xianshi="1";
		obj.ake001=document.all.ake001.value;
		obj.MDParam = MDParam;
		 
 		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");


}
if(document.all.ake003.value=='2'){
//alert(document.all.ake001.value);
	var obj ={};
		obj.biaoji="1";
		obj.xianshi="1";
		obj.ake001=document.all.ake001.value;
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	

}
}
 function save(){
 
 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 var dto={};
 dto.aae030=document.all.aae030.value;
 dto.aae031=document.all.aae031.value;
  window.returnValue=dto;
  window.close();
 }else{
 alert("请输入开始时间");
 }
 }
 
 function ss(){
 var dto={};
// alert();
 dto.ylzh=document.all.ylzh.value;
 //dto.aae031=document.all.aae031.value;
  window.returnValue=dto;
  window.close();
 
 }
 </script>
 
 
 <odin:groupBox title="医疗证号">
 		 	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
	          <tr>			 
		        <odin:textEdit property="ylzh" size="21" label="医疗证号"  onblur="ss()" colspan="2">  </odin:textEdit>
		 	  
		                 </tr>
		       
		       </table>
	</odin:groupBox> 
	<script>
Ext.onReady(function(){	
 
	     
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

