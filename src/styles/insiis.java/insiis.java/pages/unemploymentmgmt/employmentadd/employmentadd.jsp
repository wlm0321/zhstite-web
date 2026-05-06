<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>发放名册维护</title>
<odin:head/>
<script type="text/javascript" src="employmentadd.js"></script>
<script type="text/javascript" src="checkCanRegStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/employmentadd/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tr>
  <td>
	  <odin:groupBox title="失业人员享受信息" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
    		<tr>
    		  	<odin:select   property="ejc004" codeType="ejc004" label="失业类型" readonly="true"/>
    		  	<odin:textEdit property="ejc001" label="失业证号"  />	
    		    <odin:dateEdit property="ajc090" label="失业时间"  readonly="true" /> 
			</tr>
			<tr>	
			    <odin:textEdit property="ajc151" label="失业金"  width="160" readonly="true"/>
    			<odin:textEdit property="ajc076" label="医疗补助金"  width="160" readonly="true"/>
 				<odin:select   property="ajc093" codeType="ajc093" label="失业原因"   readonly="true"/>  		  		   
			</tr>
   </table>
	   </odin:groupBox>
	</td>
</tr>	

<tr>
  <td>
	  <odin:groupBox title="维护信息" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
			<tr>	
				<odin:dateEdit property="aae002" label="生成年月"   required="true"   onchange="doChangeDate(this)"  readonly="true"/> 
				<odin:select property="eab036" label="所属镇/街道" codeType="EAB036"  required="true"/> 
			</tr>
   </table>
	   </odin:groupBox>
	</td>
</tr>
<odin:hidden property="aac001"/>	
<odin:hidden property="aaz159"/>	
<odin:hidden property="aaz001"/>	
<odin:hidden property="eae007"/>	
<odin:hidden property="eae008"/>	

<script>
	Ext.onReady(function(){
       var aae002=SysParam.sysdate;
       document.all.aae002.value=aae002.format('Y-m');
	});
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam/>

