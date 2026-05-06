<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>匹配目录审核时间</title>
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
 
 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 var dto={};
 dto.aae030=document.all.aae030.value;
 dto.aae031=document.all.aae031.value;
 dto.aae013=document.all.aae013.value;
  window.returnValue=dto;
  window.close();
 }else{
 alert("请输入开始时间");
 }
 }
 </script>
 <odin:groupBox title="时间期限">
 		        <table>
		           <tr>			 
		                 
		              <odin:dateEdit property="aae030" onkeydown="doTab(this)" onblur="doTime(this)" label="生效时间" required="true" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="aae031" onkeydown="doTab(this)" onblur="doAae031(this)" label="失效时间"   size="10"/>
		          
		    					   			
		               </tr>
		               <tr>			 
		              <td colspan="6">   
		              <table>
		           		<tr>	
		              <odin:textEdit property="aae013" label="备注" size="50"  />
		              </tr>			
		        	</table>	
		    		  </td>   			
		               </tr>	
		                 <td align="right" colspan="5"><odin:button text="确定" handler ="save" /></td>	 	
		        </table>	
 </odin:groupBox>

	<script>
Ext.onReady(function(){	
		var date=SysParam.sysdate;
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
		 document.all.aae030.value=sysdate;
 
	 
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

