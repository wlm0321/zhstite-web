<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="EnterpriseAlert.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/enterprisealert/SaveAction.do?method=save" method="post">
	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<table width="100%"> 
<tr>
  <td>
	  <odin:groupBox title="更改信息" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
	   <tr>
        	<tags:BasicCorpInfoSimple selectSuccess="retrieveOldAgeArchiveInfo" required="true" />

	   </tr>
			    <tr>
			 	  <odin:dateEdit property="aae002" label="缴费开始年月" required="true"  format="Y-m" onchange="doChangeDate(this)"/> 
			   	  <odin:dateEdit property="aae002_1" label="缴费终止年月" required="true"  format="Y-m" onchange="doChangeDate(this)"/> 
			      <odin:select   property="aae017"   label="核销标志" codeType="AAE017" required="true" />
			   </tr>  		      
	  </table>
	   </odin:groupBox>
	</td>
</tr>
</table>
</odin:form>	   
</odin:base>
</body>
</html>
<tags:SysCalControl/>

