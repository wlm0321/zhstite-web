<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="retriveDeadParamStub.js"></script>
<script type="text/javascript" src="BenefitDeadParam.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老死亡待遇参数维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitdeadparam/SaveAction.do?method=save" method="post">
<odin:hidden property="delData"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="retriveInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:ShortcutKey/>
<br><br>
<table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:gridSelectColJs name="eac045" codeType="EAC045"></odin:gridSelectColJs>
<odin:editgrid sm="checkbox" property="gridItem" applyTo="div_grid" afteredit="afteredit" title="调资项目" width="765" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="eaz046" />
  <odin:gridDataCol name="eac045" />
  <odin:gridDataCol name="aae041" />  
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="aic249" />
  <odin:gridDataCol name="aic250"  isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="" dataIndex="flag"  hidden="true" />
  <odin:gridColumn  header="参数ID"  dataIndex="eaz046" hidden="true"/>
  <odin:gridColumn  header="死亡类型"  dataIndex="eac045" codeType="EAC045" editor="select" edited="true" width="180"/>
  <odin:gridColumn  header="开始年月" dataIndex="aae041" editor="number"  edited="true" format="Ym" width="100"/>
  <odin:gridColumn  header="终止年月" dataIndex="aae042" editor="number"  edited="true" format="Ym" width="100"/>
  <odin:gridColumn  header="丧葬费" dataIndex="aic249"  editor="number" edited="true"  width="90" /> 
  <odin:gridColumn  header="抚恤金" dataIndex="aic250"  editor="number" edited="true" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<br>
<table border="0" id="myform3" align="center" width="765"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="460"></td>
    <td width="70" align="center"><odin:button text="增加项目" handler ="addProject"/></td>
    <td width="70" align="center"><odin:button text="减少项目" handler ="reduceProject"/></td>
   </tr>
</table>  
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

