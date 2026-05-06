<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="MedterAccountRemit.js"></script>
<body>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="医保划账(<u>J</u>)" handler="compute" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>



<odin:form action="/com/insigma/siis/local/module/accoutmgmt/yearendaccount/MederRemitSaveAction.do?method=mederRemitSave">
<table width="100%"  >     
<tr>
	<td>
		<odin:groupBox title="划账年月(月末划上个月的医保账户，月初划上上个月的医保账户)"> 
		  <table border="0" title="" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:dateEdit  property="aae002"  label="年月" format="Ym"  required="true"/>	     
			   </tr>
		  </table>
		</odin:groupBox> 
	</td>
  </tr>
</table>  

</odin:form>
<script type="text/javascript">
   Ext.onReady(function(){
      var date=new Date();
      document.all.aae002.value=date.format('Ym');
   });
</script> 



</body>
</html>

