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
<script type="text/javascript" src="CommunityTransoutApply.js"></script>
<script type="text/javascript" src="getTransinPersonInfoStub.js"></script>
<script type="text/javascript" src="getTransInEventInfoStub.js"></script>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:base>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="getTransinPerson" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/communitymgmt/communitytransoutapply/SaveAction.do?method=save" method="post">

<table width="100%">
  <tr>
     <td>
	  <odin:groupBox title="原社区">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>		       
				 <odin:select property="eab009_old" label="&nbsp;街道" readonly="true" codeType="EAB009" />
				 <odin:select property="eaz076_old" label="&nbsp;社区" readonly="true" codeType="EAZ076"/>
			   </tr>			   
			</table>
	   </odin:groupBox>
	  </td>
  </tr>
  <tr>
     <td>
	  <odin:groupBox title="转入社区">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>		       
				 <odin:select property="eab009" label="街道" required="true" codeType="EAB009" onchange="filterEaz076"/>
				 <odin:select property="eaz076" label="社区" required="true" codeType="EAZ076"/>
			   </tr>			   
			</table>
	   </odin:groupBox>
	  </td>
  </tr> 
</table>
<table width="100%">
  <tr>
     <td>
	  <odin:groupBox title="变动信息">
			<table border="0"  align="left" width="80%"  cellpadding="0" cellspacing="0">
			   <tr>	
			     <odin:dateEdit property="aae035_in" label="申报时间" /> 	       
				 <odin:dateEdit property="aae035" label="变动时间" />  
			   </tr>	       
			   <tr>
			     <odin:textarea property="aae013_2" label="备注"  rows="3" colspan="6" />
			   </tr>		   
			</table>
	   </odin:groupBox>
	  </td>
  </tr>  
</table>
<odin:hidden property="aac001"/>
<odin:hidden property="aae013"/>
</odin:form>
</odin:base>
<tags:SysParam/>
<script type="text/javascript">
   Ext.onReady(function(){
	 	insertAae035();
	});
</script>
</body>
</html>

