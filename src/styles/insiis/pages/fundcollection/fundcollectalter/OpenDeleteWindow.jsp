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
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
<body>
<odin:groupBox title="查询信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:select property="aae140" label="险种" editor="false"/> 
	     <odin:select property="aae078" editor="true" codeType="AAE078" label="到帐标志" ></odin:select> 
	   </tr>		   
	</table>
    <table align="center">
       <tr>
          <odin:dateEdit property="aae003beg" label="应缴年月" format="Ym"  size="10"/>
          <td>----</td>
          <odin:dateEdit property="aae003end" size="10" format="Ym"/>
       </tr>
    </table>	
</odin:groupBox> 
<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
     <tr>
       <td width="30%"></td>
       <td>
          <odin:button text="查询"  handler="getInsureCollectInfo"/>
       </td>   
       <td>
          <odin:button text="关闭"  handler="windowClose"/>
       </td>
       <td width="30%"></td>
     </tr>  
</table>
</body>
<script type="text/javascript">
   Ext.onReady(function(){
       var aac001=window.parent.aac001_p.value;
       if(aac001==null||aac001==""){
          alert("请先输入人员社保编码");
          parent.odin.ext.getCmp('delete').hide();
          return false;
       }
       getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null);
   });
   function getAae140KeyAndValueSuccess(response){
       odin.reSetSelectData('aae140',response.data);	
	   var aae140=document.all.aae140.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window." + aae140 + "_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window."+aae140+"_select")){
            sel_data  = eval(aae140+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(aae140,sel_data[i][0]);
                }
            }
       }                 
   }
   
   function getInsureCollectInfo(){
      var aac001=window.parent.aac001_p.value;
      var aae140=document.all.aae140.value;
      var aae078=document.all.aae078.value;
      var aae003beg=document.all.aae003beg.value;
      var aae003end=document.all.aae003end.value;
      window.parent.getInsureCollectInfo2(aac001,aae140,aae078,aae003beg,aae003end);
      window.parent.deleteflag_p.value=true;
      windowClose();
   }
   
   function windowClose(){
      parent.odin.ext.getCmp('delete').hide();
   }

</script>
</html>


