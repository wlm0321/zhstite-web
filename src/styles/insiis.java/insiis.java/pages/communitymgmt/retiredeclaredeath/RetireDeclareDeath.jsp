<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<script type="text/javascript" src="RetireDeclareDeath.js"></script>
<script type="text/javascript" src="getRetirePersonInfoStub.js"></script>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="getRetirePerson" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/communitymgmt/retiredeclaredeath/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
	  <odin:groupBox title="单位信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>		       
				 <odin:select property="eab009" label="街道" required="true" codeType="EAB009"/>
				 <odin:select property="eaz076" label="社区" codeType="EAZ076"/>
				 <odin:dateEdit property="alc040" label="死亡时间" />  
			   </tr>
			   <tr>		       
				 <odin:textEdit property="aae013" label="备注" colspan="6" size=""/>  
			   </tr>			   
			</table>
	   </odin:groupBox>
	  </td>
  </tr>
</table>
<odin:hidden property="aac001"/>
</odin:form>
</odin:base>
<tags:SysParam/>
<script type="text/javascript">
   Ext.onReady(function(){
	 	insertAlc040();
	});
</script>
</body>
</html>

