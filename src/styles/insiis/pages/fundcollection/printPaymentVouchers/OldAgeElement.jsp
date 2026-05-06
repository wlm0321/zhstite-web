<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费凭证打印</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<script type="text/javascript" src="retriveElementsInfoStub.js"></script>
<script type="text/javascript" src="checkChargeOrNotStub.js"></script>
<script type="text/javascript" src="OldAgeElement.js"></script>
<script type="text/javascript" src="personHjandStateStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="checkAae140Stub.js"></script>
<script type="text/javascript" src="checkAe140_20Stub.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="getpersonHjandState"/>

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="打印医保缴费凭证(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="daying" />
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="other" isLast="true"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/printPaymentVouchers/SaveAction.do?method=save" method="post">
	<table width="100%">
<odin:hidden property="aac001"/>
<odin:hidden property="eac001" />
<odin:hidden property="aac003" />
<odin:hidden property="aae135" />
<odin:hidden property="aaz001"/>
<odin:hidden property="aae042"/>
<odin:hidden property="aac010"/>
		<tr>
			<odin:textEdit property="state" label="人员状态" readonly="true" width="110"/>
			<td>
			<odin:button handler="outprint" text="缴费凭证打印"></odin:button>
			</td>
		</tr>
		<tr>
			<odin:textEdit property="charge" label="欠费信息" readonly="true" width="490" colspan="6"/>
		</tr>
	</table>
	<table align="left">
		<tr>
			<td valign="top">
				<div id="div_grid"></div>
			</td>
		</tr>
	</table>
<odin:gridSelectColJs name="eie003" codeType="EIE003"></odin:gridSelectColJs>
<odin:editgrid sm="checkbox" property="gridItem" topBarId="myToolBar" counting="true" grouping="true" groupCol="hz" applyTo="div_grid" autoFill="false"  title="指数信息" width="775" height="390">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aic020" />  
  <odin:gridDataCol name="eac003" />
  <odin:gridDataCol name="eae026" />
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eic003" />
  <odin:gridDataCol name="eic002"  isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
  <odin:gridColumn  header="" dataIndex="aaz001" hidden="true"/>
  <odin:gridColumn  header="年度"  dataIndex="aae001" edited="false" width="100"/>
  <odin:gridColumn  header="缴费基数" dataIndex="aic020" edited="false" width="100"/>
  <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" edited="false" width="100"/>
  <odin:gridColumn  header="上年省平工资" dataIndex="eae026"  edited="false"  width="90" />
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="指数" dataIndex="eic003" countType="sum" edited="false" width="90" />
  <odin:gridColumn  header="指数(补足后)" dataIndex="eic002" countType="sum" edited="false" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script>
/*
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
	*/
</script>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

