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
<script type="text/javascript" src="ZhigFoundByAazStub.js"></script>
<script type="text/javascript" src="zhigaccount.js"></script>
<script type="text/javascript" src="jsjfhdsStub.js"></script>
<body>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar  text="结算缴费核定(<u>C</u>)" handler="jsjfhd" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/zhigaccount/ZhigSaveAction.do?method=zhigSave">

<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="fingByAaz001" selectFailure="orgSearch"/>
				   </tr>		   			    		   			    		   
			</table>
</odin:groupBox>
<table width="100%" > 


<tr>
	<td>
		<odin:groupBox title="结算年月"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:dateEdit  property="aae002"  label="结算年月" format="Ym"  required="true" readonly="true" />	     
			   </tr>
			   <tr>
			   	 <odin:select property="operate" editor="true" label="操作" 
				colspan="2" data="['1', '结算']" required="true"/>
			   </tr>
			   <tr>提示：</tr>
			   <tr>&nbsp;&nbsp;&nbsp;&nbsp;1.结算年月、操作必须选择</tr>
			   <tr>&nbsp;&nbsp;&nbsp;&nbsp;2.当不选择单位时，将在所选结算年月进行统一结算或回退；</tr>
			   <tr>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;当选择单位时，将会按照所选单位、所选年月进行单个月结算或回退</tr>
			   <tr>&nbsp;&nbsp;&nbsp;&nbsp;3.选择结算年月、操作后保存进行月结算或回退</tr>
			   <tr>&nbsp;</tr>
			   <odin:hidden property="aaz001_"/>
			   	<odin:hidden property="aab001_"/>
			   	   	   <odin:hidden property="aab003_"/>
		  </table>
		</odin:groupBox> 
	</td>
  </tr>
</table>
	

</odin:form>
<script type="text/javascript">
   Ext.onReady(function(){
    	var data=SysParam.opym;
      document.all.aae002.value=data;
   });
</script> 
</body>
</html>
<tags:SysParam/>

