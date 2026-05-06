<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老指数维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<script type="text/javascript" src="retriveElementsInfoStub.js"></script>
<script type="text/javascript" src="OldAgeElement.js"></script>
<script type="text/javascript" src="newElementInfoStub.js"></script>
<script type="text/javascript" src="retriveEae026ValueStub.js"></script>
<script type="text/javascript" src="retriveEic002ValueStub.js"></script>
<script type="text/javascript" src="loadAzz001InfoStub.js"></script>
<script type="text/javascript" src="newAccountInfoStub.js"></script>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/oldageelement/SaveAction?method=save" method="post">

<tags:ShortcutKey/>
<odin:hidden property="aac001"/>
<odin:hidden property="aaz001"/>
<odin:hidden property="aae042"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<!-- <odin:buttonForToolBar  text="帐户结息" handler="accountInfo"/> -->
	<odin:buttonForToolBar  text="重新生成" handler="newInfo"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table align="left"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:gridSelectColJs name="eie003" codeType="EIE003"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:separator />
  <odin:buttonForToolBar text="增加" handler="addProject" ></odin:buttonForToolBar>  
  <odin:separator />
  <odin:buttonForToolBar text="删除" handler="reduceProject"  isLast="true"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid sm="checkbox" property="gridItem" topBarId="myToolBar" counting="true" grouping="true" groupCol="hz" applyTo="div_grid" afteredit="afteredit" autoFill="false"  title="指数信息" width="775" height="390">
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
  <odin:gridColumn  header="年度"  dataIndex="aae001" editor="number"  edited="true" width="100"/>
  <odin:gridColumn  header="缴费基数" dataIndex="aic020" editor="number"  edited="true" width="100"/>
  <odin:gridColumn  header="缴费月数" dataIndex="eac003" editor="number"  countType="sum" summaryRenderer="odin.defaultSumRender" edited="true" format="Ym" width="100"/>
  <odin:gridColumn  header="上年省平工资" dataIndex="eae026"  editor="number" edited="true"  width="90" />
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="指数" dataIndex="eic003"  editor="number" decimalPrecision="5" renderer="defaultSumRender"  countType="sum" edited="true" width="90" />
  <odin:gridColumn  header="指数(补足后)" dataIndex="eic002"  editor="number" decimalPrecision="5" renderer="defaultSumRender"  countType="sum" edited="true" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

