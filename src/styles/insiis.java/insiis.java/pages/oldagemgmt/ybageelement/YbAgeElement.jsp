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
<title>医保年限维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<script type="text/javascript" src="geizhnxStub.js"></script>
<script type="text/javascript" src="YbAgeElement.js"></script>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/ybageelement/SaveAction?method=save" method="post">

<tags:ShortcutKey/>
<odin:hidden property="aac001"/>
<odin:hidden property="zhnx"/>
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
<odin:editgrid sm="checkbox" property="gridItem"  counting="true" grouping="true" groupCol="hz" applyTo="div_grid"  autoFill="false"  title="年限信息" width="775" height="800" url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel>

  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="ybnx" type="int"/>
  <odin:gridDataCol name="ylnx" type="int"/>
  <odin:gridDataCol name="synx" type="int"/>  
  <odin:gridDataCol name="bzdnx" type="int"/>
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="qcnx" type="int" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="年度"  dataIndex="aae001" editor="number"  edited="true" width="100"/>
  <odin:gridColumn  header="医保年限" dataIndex="ybnx" editor="number"  countType="sum" summaryRenderer="odin.defaultSumRender"   width="100"/>
  <odin:gridColumn  header="养老年限" dataIndex="ylnx" editor="number"  countType="sum" summaryRenderer="odin.defaultSumRender"   width="100"/>
  <odin:gridColumn  header="事业年限" dataIndex="synx" editor="number"  countType="sum" summaryRenderer="odin.defaultSumRender"  width="100"/>
  <odin:gridColumn  header="被征地年限" dataIndex="bzdnx" editor="number"  countType="sum" summaryRenderer="odin.defaultSumRender"   width="100"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="去重年限" dataIndex="qcnx" editor="number"  countType="sum" summaryRenderer="odin.defaultSumRender"   width="100" isLast="true" />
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

