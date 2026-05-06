<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="CounterfeitInformationInput.js"></script>
<script type="text/javascript" src="checkpersonStub.js"></script>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>冒领情况录入</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="checkEnterbenefitConfirm" />
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/counterfeitinformationinput/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
   		<odin:groupBox title="输入冒领人员信息">
   			<table align="center" width="750">
 				<odin:tabLayOut/> 
   				<tr> 
   				 	<odin:dateEdit property="aic340" label="交回时间"   required="true"/> 
   					<odin:textEdit property="eic024" label="查实途径" required="true"/>    
	  				<odin:textEdit property="aic336" label="冒领原因" required="true"/> 
  				</tr>
   			   	<tr>    	   
			       	<odin:dateEdit property="aic335" label="冒领时间"  required="true"/> 
			       	<odin:textEdit property="aic281" label="冒领月数"  required="true"/>
			       	<odin:textEdit property="aic282" label="冒领金额"  required="true"/>			       	
			   	</tr>
			   	<tr> 
	       			 	<odin:textEdit property="aic337" label="冒领累计"  required="true"/>	
			       	 	<odin:textEdit property="aic338" label="追回金额"  required="true"/>	
			       		<odin:textEdit property="aic339" label="累计追回"  required="true"/> 
			   	</tr>		
			   	<tr> 	       			
			       	 	<odin:textEdit property="aae013" label="备注" colspan="6" size="128" />	
			   	</tr>				   			
			</table>
		</odin:groupBox> 
<odin:hidden property="aac001"/><!-- renID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
</odin:form>
</odin:base>
</body>
</html>
 <tags:SysCalControl/>

