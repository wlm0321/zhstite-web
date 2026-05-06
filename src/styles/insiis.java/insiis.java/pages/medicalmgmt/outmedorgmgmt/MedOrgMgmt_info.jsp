<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构信息</title>
<odin:head/>
</head>
 
<script type="text/javascript" src="getAkb020Stub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="medOrgMgmt_info.js"></script>
 

  
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/outmedorgmgmt/SaveAction.do?method=save">
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="定点医疗机构信息">
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr> 
   <odin:select property="eae055" codeType="EAE055" label="省" size="12"  onchange="eae055Change"/>
     <odin:select property="aaa027" codeType="EAE056" label="市" required="true" size="12" onchange="aaa027Change"/>  
	 <odin:textEdit property="akb020" label="医疗机构编号" onchange="getakb022()" required="true" size="15"/>
	 <odin:select property="aka101" codeType="aka101" label="等级" size="12" required="true"/>	
   </tr>
   <tr>
   <odin:textEdit property="aae044" label="医院名称" colspan="4" onchange="getIme1()" size="45" required="true"/>
	    
     <odin:textEdit property="aka020" label="拼音助记码" size="15" disabled="true"/>
	 <odin:textEdit property="aka021" label="五笔助记码" size="15" disabled="true"/>
     
   </tr>
   <tr> 
     
   </tr>
   <tr> 
        <odin:select property="akb022" codeType="akb022" filter="aaa102 in ('2','3','4' ) " onchange="getakb022" label="定点机构类型" size="12" required="true" /> 
   
   	 <odin:select property="akb023" codeType="akb023" label="类别" size="12" required="true" />  
  
     <odin:select property="aae100" codeType="aae100" label="状态" required="true" size="12"/>
	
	
     
	</tr>
   
   <tr>  
    <odin:textEdit property="aae005" label="联系电话" size="87"  colspan="8" /> 
	 
   
	
   </tr>
    <odin:textEdit property="aae007" label="邮政编码" size="15" maxlength="6"/>	
    <odin:textEdit property="aae006" label="地址" colspan="6" size="94"/>
   <odin:hidden property="aaz107" />  
     
</table>
</odin:groupBox> 
</td>
</tr>
</table>

 <table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="保存" handler ="doSave"  property="cxobj"/></td>   
   
   </tr>
</table> 
</odin:form>
 
</odin:base>
<script>
Ext.onReady(function(){
	if(obj.aaz107!=""&&obj.aaz107!=null){
		odin.setSelectValue("aka101",obj.aka101);
		odin.setSelectValue("akb022",obj.akb022);
		odin.setSelectValue("akb023",obj.akb023);
	//	odin.setSelectValue("aaa162",obj.aaa162);
    	odin.setSelectValue("aae100",obj.aae100);
		odin.setSelectValue("aaa027",obj.aaa027);
	}else{
		odin.setSelectValue("aka101","01");
		odin.setSelectValue("akb022","3");
		odin.setSelectValue("akb023","1");
		odin.setSelectValue("aae100","1");
	}
	
});
	var obj = window.dialogArguments;
	Ext.onReady(function(){
		 
		if(obj.aaz107!=""&&obj.aaz107!=null){
			document.all.aaz107.value = obj.aaz107;
			document.all.akb020.value = obj.akb020;
			document.all.aae044.value = obj.aae044;
			document.all.akb020.readOnly=true;		
	 		 document.all('aaa027_combo').readOnly = true
	 	     odin. setComboReadOnly ('aaa027',true);
	         document.all('eae055_combo').readOnly = true
	 	     odin. setComboReadOnly ('eae055',true);
		    document.all.aae005.value = obj.aae005;
	      getIme1();	 
			document.all.aae100.value = obj.aae100;
			document.all.aae005.value = obj.aae005;		 
			document.all.aae006.value = obj.aae006;
			document.all.aae007.value = obj.aae007;
	 if(obj.cxobj=='1'){
   document.getElementById("cxobj").style.display="none";  	 
	 }  
	}		
	});


 
		

</script>
</body>
</html>

