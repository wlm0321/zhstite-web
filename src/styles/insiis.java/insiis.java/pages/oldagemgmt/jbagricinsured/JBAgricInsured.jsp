<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农村养老</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="JBAgricInsured.js"></script>
<script type="text/javascript" src="personinfoStub.js"></script>
<script type="text/javascript" src="getAc02InfoStub.js"></script>

</head>
<body >
<odin:base>
<tags:ShortcutKey />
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
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbagricinsured/SaveAction.do?method=save" method="post">

<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02'))"  value="01" />  
		 <odin:textEdit property="enc110"  label="养老手册编号" required="true" />
		 </tr>
	   <tr>
	  <!-- <odin:dateEdit property="aae002" label="变更业务期" format="Ym"  readonly="false" onchange="checkaae035()" />   -->
	  <odin:dateEdit property="aae002" label ="首次参保时间" readonly ="false" format="Ymd"></odin:dateEdit> 	
	   	<odin:dateEdit property="aae036" label="操作日期" format="Ymd"  readonly="true"/>
	   </tr>			     		   
	</table>
</odin:groupBox>	
<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
				</table>
</odin:groupBox>
<odin:groupBox title="所属行政区域信息">
			<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			   <tr>
			   	  <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" filter="(aaa102 in('330400','330402','330403','330411'))" required="true" onchange="getEab009()" />
				 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  required="true" onchange="getEab030()"/>
				 <odin:select property="eab030" label="所属社区/村"  codeType="EAB030"  editor="false" required="true" />		 
			<!-- 	 <odin:hidden property="aaz001" />  --> 
				 <odin:hidden property="aac003" />
				 <odin:hidden property="aac001" />
				<odin:hidden property="eac001" />
				<odin:hidden property="aae135" />
				<odin:hidden property="aaa121"/> <!--  业务日志-->
			   </tr>
			   <tr>
			   <odin:select property="eac068" label="人员类别"  codeType="EAC068"   />
			     <odin:numberEdit property="eac101" label="联系电话"   />
			   
			      <odin:textEdit property="aae006" label="地址"  width="160" />
			     
			   </tr>
		 </table>
</odin:groupBox>		

</odin:form>
<script>
	Ext.onReady(function(){
	document.all.aae036.value=SysParam.sysdate.format('Ymd');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

