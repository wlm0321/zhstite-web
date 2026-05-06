<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="wdxncx.js"></script>
<script type="text/javascript" src="checkpersonStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
   		<odin:groupBox title="">
   			<table align="center" width="750">
 				<odin:tabLayOut/> 
   				<tr> 
   				 	<odin:textEdit property="ice001" label="1998年前实际缴费年限" readonly="true" /> 
   					<odin:textEdit property="ice002" label="1998年后实际缴费年限" readonly="true"/>    
	  				
  				</tr>
  				<tr>
  				   <odin:textEdit property="ice003" label="视作缴费年限" readonly="true"/> 
  				   <odin:textEdit property="ice004" label="中断年限"  readonly="true"/>		
  				</tr>
   			   	<tr>    	   
			       	<odin:textEdit property="ice005" label="土征年限"  readonly="true"/> 
			       	<odin:textEdit property="ice006" label="实际缴费年限合计(不含土征)"  readonly="true"/>
			   	</tr>	
			   	<tr>
			   	    <odin:textEdit property="ice007" label="医疗年限"  readonly="true"/>
			   	</tr>		   			
			</table>
		</odin:groupBox> 
<odin:hidden property="aac001"/><!-- renID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
</odin:base>
</body>
</html>
 <tags:SysCalControl/>

