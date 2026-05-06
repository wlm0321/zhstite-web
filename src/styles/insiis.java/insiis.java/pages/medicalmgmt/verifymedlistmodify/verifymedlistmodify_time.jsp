<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>匹配目录信息</title>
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
 dto.ake003=document.all.ake003.value;
 dto.aae013=document.all.aae013.value;
  window.returnValue=dto;
  window.close();
 }else{
 alert("请输入开始时间");
 }
 }
 function savenopass(){
  var dto={};
  dto.saveno='1';
  window.returnValue=dto;
  window.close();
 }
 </script>
 
 
 <odin:groupBox title="目录明细信息">
 		 	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
	          <tr>			 
           		 <odin:textEdit property="aae044" size="21" label="医院名称" readonly="true"  >  </odin:textEdit>
		        <odin:dateEdit property="aae030" onkeydown="doTab(this)" onblur="doTime(this)" label="生效时间" required="true" size="13"  />
		    	<odin:dateEdit property="aae031" onkeydown="doTab(this)" onblur="doAae031(this)" label="失效时间"      size="13"/>	
                </tr>
                <tr>
                 	<odin:select property="saka063" label="收费类别" codeType="AKA063"  readonly="true" filter=" aaa102 not in(400)"   size="17"  />  
                   <odin:select property="ake003" codeType="ake003" label="目录类别" readonly="true"     size="17"/>    	
     			   <odin:textEdit property="aka061s" size="17" label="招标商品名"  readonly="true"   >  </odin:textEdit>
                
                </tr>
                <tr>  
	    		  <odin:textEdit property="ake002" label="中心名称" size="17" readonly="true"  > </odin:textEdit>
		  		  <odin:textEdit property="ake001" label="中心编码" readonly="true" size="17"  > </odin:textEdit>
		 		</tr>
               
               <tr>
	              <odin:textEdit property="aka074s" size="17" label="中心规格"  readonly="true"  >  </odin:textEdit>
	              <odin:textEdit property="aka070s" size="17" label="中心剂型"   readonly="true"  >  </odin:textEdit>
	              <odin:textEdit property="aka052s" size="17" label="中心单位"  readonly="true"   >  </odin:textEdit>
              </tr>     
             
              <tr>
                  <odin:textEdit property="aka041s" size="17" label="中心转换比"  readonly="true"  >  </odin:textEdit>
                  <odin:textEdit property="aka042s" size="17" label="中心包装材质"  readonly="true"  >  </odin:textEdit>
                  <odin:textEdit property="aka068s" size="17" label="中心价格"  readonly="true"  >  </odin:textEdit>
              </tr>  
             
 			  <tr>                  
 			   <odin:textEdit property="aka043" size="17" label="招标通用名"  readonly="true"   >  </odin:textEdit>
                 <td colspan="4">
		          <table>
		             	
                  <odin:textEdit property="eke001s" size="60" label="中心产地"  readonly="true"    >  </odin:textEdit>
              	 	 
              	  </table>
              	 <td>
              </tr> 
               <tr>  
           		  <odin:textEdit property="ake006" size="17" label="医院名称" readonly="true"  >  </odin:textEdit>
		          <odin:textEdit property="ake005" size="17" label="医院编码"  readonly="true"  >  </odin:textEdit>      
              </tr>	
               <tr>
	              <odin:textEdit property="aka074" size="17" label="医院规格"  readonly="true"  >  </odin:textEdit>
	              <odin:textEdit property="aka070" size="17" label="医院剂型"   readonly="true"  >  </odin:textEdit>
	              <odin:textEdit property="aka052" size="17" label="医院单位"  readonly="true"   >  </odin:textEdit>
              </tr>
              <tr>
                  <odin:textEdit property="aka041" size="17" label="医院转换比"  readonly="true"  >  </odin:textEdit>
                  <odin:textEdit property="aka042" size="17" label="医院包装材质"  readonly="true"  >  </odin:textEdit>
                  <odin:textEdit property="aka068" size="17" label="医院价格"  readonly="true"  >  </odin:textEdit>
              </tr>             
              <tr>
 			  	  <odin:textEdit property="aka061" size="17" label="医院商品名"  readonly="true"   >  </odin:textEdit>
                 <td colspan="4">
		          <table>
		            
                  <odin:textEdit property="eke001" size="60" label="医院产地"  readonly="true"  >  </odin:textEdit>
              	  	 
              	  </table>
              	 <td>
              </tr>
              <tr>
              <odin:textarea property="aae013" cols="100" rows="3" colspan="6" maxlength="100" label="备注"></odin:textarea>
              </tr>
               <tr>
               <td align="right" colspan="2"><odin:button text="确定"  property="chaxun"  handler ="save" /> </td>
               <td align="right" colspan="2	"><odin:button text="目录详细"   handler ="special" /></td>
               <td align="right" colspan="2"><odin:button text="审核不通过"  property="chaxun1"   handler ="savenopass"  /></td>  
               		 					   			         	
		     	<odin:hidden property="aae011"/><odin:hidden property="aae036"/>
               </tr>
		       
		        	</table>
	</odin:groupBox> 
	<script> 
Ext.onReady(function(){	
	//	var date=SysParam.sysdate;
	//	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	//	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	//	var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
    var obj = window.dialogArguments;
		 document.all.aae030.value=obj.aae030;
		 if(obj.aae031!=null){ 
		  document.all.aae031.value=obj.aae031;
  }
	 document.all.aae044.value=obj.aae044;
	  odin.setSelectValue("ake003",obj. ake003); 
	 document.all.ake002.value=obj.ake002;
	 document.all.ake001.value=obj.ake001;
	
	 document.all.ake006.value=obj.ake006;
	 document.all.ake005.value=obj.ake005;
	  
	  odin.setSelectValue("saka063",obj. aka063); 
	  if(obj.aka074!=null){
	   document.all.aka074.value=obj.aka074;
	  }
	  if(obj.aka074s!=null){
	   document.all.aka074s.value=obj.aka074s;
	  }
	   if(obj.aka070!=null){
	   document.all.aka070.value=obj.aka070;
	 }
	  if(obj.aka070s!=null){
	   document.all.aka070s.value=obj.aka070s;
	 }
	   if(obj.aka052!=null){
	     document.all.aka052.value=obj.aka052;
	     }
	      if(obj.aka052s!=null){
	     document.all.aka052s.value=obj.aka052s;
	     }  
	      if(obj.aka068!=null){
	     document.all.aka068.value=obj.aka068;
	     }
	      if(obj.aka068s!=null){
	     document.all.aka068s.value=obj.aka068s;
	     }
	      if(obj.eke001!=null){
	     document.all.eke001.value=obj.eke001;
	     }
	       if(obj.eke001s!=null){
	     document.all.eke001s.value=obj.eke001s;
	     }  
	 
	     if(obj.aka061!=null){
	     document.all.aka061.value=obj.aka061;
	     }  
	     if(obj.aka061s!=null){
	     document.all.aka061s.value=obj.aka061s;
	     }  
	     if(obj.aka041!=null){
	     document.all.aka041.value=obj.aka041;
	     }  
	     if(obj.aka041s!=null){
	     document.all.aka041s.value=obj.aka041s;
	     } 
	      if(obj.aka042!=null){
	     document.all.aka042.value=obj.aka042;
	     } 
	      if(obj.aka042s!=null){
	     document.all.aka042s.value=obj.aka042s;
	     }    
 		if(obj.aka043!=null){
	     document.all.aka043.value=obj.aka043;
	     }
	     document.all.aae011.value=obj.aae011;
	    
	     document.all.aae036.value=obj.aae036;
	     if(obj.aae013==null){
	     document.all.aae013.value="";
	     }else{
	     	document.all.aae013.value=obj.aae013;}
	   //  if(obj.eke110!=null){
	   //  document.all.eke110.value=obj.eke110;
	   //  }
	    //  if(obj.aae035!=null){
	    // document.all.aae035.value=obj.aae035;
	   //   }
	    
	     if(  obj.chaxun == 'chaxun'){
	    document.getElementById("chaxun1").style.display="none";    
	 	document.getElementById("chaxun").style.display="none";     
	    } 
	    
	     
	     
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

