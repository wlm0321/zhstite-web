<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育报销</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="subProStub.js"></script>
<script type="text/javascript" src="checkInfoStub.js"></script>
<script type="text/javascript" src="checkPeopleStub.js"></script>
<script type="text/javascript" src="MedMaternity.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script> 

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text=""/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="com/insigma/siis/local/module/medicalmgmt/medmaternity/SaveAction.do?method=save" method="post">

<odin:groupBox title="录入报销信息">
			<table border="0" id="myform" align="center" width="96%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>   
				 <odin:textEdit property="ekz028" label="生育证号" /> 
				 <odin:textEdit property="ekz029" label="出生证号" /> 
				 <odin:select property="ekz030" codeType="EKZ030" label="诊断类型" required="true" onchange="doQuery()"/> 
			   </tr> 
			   <tr>   
			     
				 <odin:textEdit property="akb081" label="总费用" onchange="changeAkb0811()" /> 
				 <odin:textEdit property="elc007" label="报销金额" required="true" /> 
				 
				 <odin:select property="sakb020" hideTrigger="true" minChars="2" 
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1" size="30" required="true" label="医疗机构">		   
   				 </odin:select>
			   	  <odin:textEdit property="gaoji1" label="<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />
			   </tr>
			   <tr>
			     <odin:dateEdit property="aae030" label="出生时间" required="true" onchange="checkInfo1(this)"/>
			   	 
				 <odin:textEdit property="aae013" label="备注" />
				 <odin:hidden property="aac001"/>
			     <odin:hidden property="aaz107"/>
			     <odin:hidden property="aac003"/>
			     <odin:hidden property="akb020"/>
			   </tr> 
			</table>
</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

