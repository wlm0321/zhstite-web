<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<script type="text/javascript" src="retriveBenefitItemParamStub.js"></script>
<script type="text/javascript" src="BenefitItemParam.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇项目参数维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefititemparam/SaveAction.do?method=save" method="post">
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
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae003" codeType="EAE003"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae004" codeType="EAE004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae005" codeType="EAE005"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa157" codeType="AAA157"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae036" codeType="EAE036"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae050" codeType="EAE050"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae060" codeType="EAE060"></odin:gridSelectColJs>

<odin:editgrid sm="checkbox" property="gridItem" applyTo="div_grid" beforeedit="beforeedit" afteredit="afteredit" title="待遇项目" width="765" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="aaa036" />
  <odin:gridDataCol name="aaa037" /> 
  <odin:gridDataCol name="aae140" />  
  <odin:gridDataCol name="eae003" />
  <odin:gridDataCol name="eae004" />
  <odin:gridDataCol name="eae005" />
  <odin:gridDataCol name="eae036" />
  <odin:gridDataCol name="aaa157" />
  <odin:gridDataCol name="eae050" />
  <odin:gridDataCol name="eae060"  isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header=""  dataIndex="flag" hidden="true" />
  <odin:gridColumn  header="项目代码"  dataIndex="aaa036" editor="text" edited="true" width="70"/>
  <odin:gridColumn  header="项目名称" dataIndex="aaa037" editor="text" edited="true" width="90"/>
  <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="true"  width="70"/>
  <odin:gridColumn  header="待遇类别" dataIndex="eae003" codeType="EAE003" editor="select"  edited="true"  width="70"/>
  <odin:gridColumn  header="支付类型" dataIndex="eae004" codeType="EAE004" editor="select" edited="true" width="70" />
  <odin:gridColumn  header="统筹类型" dataIndex="eae005" codeType="EAE005" editor="select" edited="true"  width="70" />
  <odin:gridColumn  header="医保划帐基数标志" dataIndex="eae036" codeType="EAE036" editor="select" edited="true"  width="90" />
  <odin:gridColumn  header="基金列支类型" dataIndex="aaa157" codeType="AAA157" editorId="aae140_filter" editor="select" edited="true" width="90"/>
  <odin:gridColumn  header="抚恤金基数标志" dataIndex="eae050" codeType="EAE050" editor="select" edited="true" width="90"/>	
   <odin:gridColumn  header="调整原因" dataIndex="eae060" codeType="EAE060" editor="select" edited="true" width="90" isLast="true"/>	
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

