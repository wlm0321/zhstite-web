<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算登帐时间</title>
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
 function save(){
 
 if(document.all.eke111.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 var dto={};
 dto.eke111=document.all.eke111.value;
 //dto.aae031=document.all.aae031.value;
  window.returnValue=dto;
  window.close();
 }else{
 alert("请输入登帐时间");
 }
 }
 </script>
 <odin:groupBox title="时间期限">
 		        <table>
		           <tr>			 
		                 
		              <odin:dateEdit property="eke111" onkeydown="doTab(this)" onblur="doTime(this)" label="登帐时间" required="true" size="10"  />
		            <td></td>
		           <td align="right" colspan="2"><odin:button text="确定" handler ="save" /></td>	 	 
		    					   			
		               </tr>	
		               
		        </table>	
 </odin:groupBox>

	<script>
Ext.onReady(function(){	
		var date=SysParam.sysdate;
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
		 document.all.eke111.value=sysdate;
 
	 
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

