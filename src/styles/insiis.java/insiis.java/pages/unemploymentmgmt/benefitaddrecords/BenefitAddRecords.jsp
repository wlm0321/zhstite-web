<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="retrivePersonInfoStub.js"></script>
<script type="text/javascript" src="BenefitAddRecords.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业缴费记录补登</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retrieveInfo"/>
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/benefitaddrecords/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>		
		<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			   <tr>
			     <tags:BasicCorpInfoSimple  dispWidth="266" />
			     <odin:hidden property="aac001"/>   
			   </tr>
			   <tr> 
			  	 <odin:dateEdit property="aae003" label="补登起止年月" required="true" format="Ym"/>
			  	 <odin:dateEdit property="aae002" label="-" required="true" format="Ym"/>
			  	 <odin:numberEdit property="aae180" label="人员缴费基数" required="true"/>
			   </tr>
			   <tr>   	 
			   	 <odin:numberEdit property="aae020" label="单位应缴金额" required="true"/>
			   	 <odin:numberEdit property="aae022" label="个人应缴金额" required="true"/>
			   	 <td></td><td><odin:button handler="addRecord" text="确定"></odin:button></td>
			   </tr>
			</table>
		</odin:groupBox> 	
<odin:toolBar property="myToolBar" >
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar isLast="true"  text="&nbsp&nbsp&nbsp减&nbsp少&nbsp" handler="reduceRecord"/>
</odin:toolBar>
<div id="div_grid"></div>

<odin:editgrid property="gridItem" sm="row" applyTo="div_grid" topBarId="myToolBar" title="补登缴费记录" width="780" height="160">
<odin:gridDataModel>
  <odin:gridDataCol name="aae003" />
  <odin:gridDataCol name="aae002" />   
  <odin:gridDataCol name="eac003" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="补登开始年月" dataIndex="aae003" width="150"/>
  <odin:gridColumn  header="补登结束年月" dataIndex="aae002" width="150"/>
  <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid> 
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

