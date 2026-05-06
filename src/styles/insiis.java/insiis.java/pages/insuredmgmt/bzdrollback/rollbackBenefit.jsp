<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>企业职工退休人员信息回退</title>
<odin:head/>

<script type="text/javascript" src="rollbackBenefti.js"></script>
<script type="text/javascript" src="getDy0011BaseStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/bzdrollback/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="回退(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:hidden property="aac001"/>


<table width="98%" align="center" >       
  <tr>
	 <td>		
   		<odin:editgrid  property="grid1" title="已上传人员信息" autoFill="false"  width="773" height="300" >
			<odin:gridJsonDataModel>
			  	<odin:gridDataCol name="aac002"/>
			  	<odin:gridDataCol name="aac003"/>	
			  	<odin:gridDataCol name="aic162"/>	
			  	<odin:gridDataCol name="aic160"/>
			  	<odin:gridDataCol name="fsbz" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>	
		    	<odin:gridRowNumColumn />
				<odin:gridColumn  header="社会保障号" dataIndex="aac002" edited="false" width="150"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" edited="false" width="150"/>
				<odin:gridColumn  header="离退休日期" dataIndex="aic162" edited="false" width="150"/>
				<odin:gridColumn  header="享受待遇开始年月" dataIndex="aic160" edited="false" width="150"/>
			  	<odin:gridColumn  header="上传状态" dataIndex="fsbz" edited="false" width="100" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>{data:[]}</odin:gridJsonData>
		</odin:editgrid>	
	 </td>
   </tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

