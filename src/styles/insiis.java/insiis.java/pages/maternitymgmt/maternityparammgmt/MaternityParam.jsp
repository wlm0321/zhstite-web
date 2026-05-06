<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="retriveMaternityParamStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/maternitymgmt/maternityparammgmt/MaternityParam.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育参数维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/maternityparammgmt/SaveAction.do?method=save" method="post">
<odin:hidden property="delData"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="retriveInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br><br>
<table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr></table>
<odin:gridSelectColJs name="amc026" codeType="AMC026"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae011" codeType="EAE011"></odin:gridSelectColJs>
<odin:editgrid sm="checkbox" property="gridItem" applyTo="div_grid" title="调资项目" width="765" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="eaz046" />
  <odin:gridDataCol name="amc026" />
  <odin:gridDataCol name="amc028" /> 
  <odin:gridDataCol name="aae041" />  
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="eae010" />
  <odin:gridDataCol name="eae012" />
  <odin:gridDataCol name="eae011"  isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="参数ID"  dataIndex="eaz046" hidden="true"/>
  <odin:gridColumn  header="生育类别"  dataIndex="amc026" codeType="AMC026" editor="select" edited="true" width="120"/>
  <odin:gridColumn  header="胎儿数" dataIndex="amc028" editor="number" edited="true" width="70"/>
  <odin:gridColumn  header="开始年月" dataIndex="aae041" editor="number"  edited="true" format="Ym" width="90"/>
  <odin:gridColumn  header="终止年月" dataIndex="aae042" editor="number"  edited="true" format="Ym" width="90"/>
  <odin:gridColumn  header="待遇项目代码" dataIndex="aaa036"  editor="text" edited="true"   width="90" />
  <odin:gridColumn  header="待遇系数" dataIndex="eae010"  editor="number" edited="true" decimalPrecision="4" width="90" />
  <odin:gridColumn  header="失业期间待遇系数" dataIndex="eae012"  editor="number" decimalPrecision="4" edited="true" width="70"/> 
  <odin:gridColumn  header="待遇基数类别" dataIndex="eae011" codeType="EAE011" editor="select" edited="true" width="120" isLast="true"/>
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

