<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇项目参数维护</title>
<odin:head/> 
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="retriveSysdateParamStub.js"></script>
<script type="text/javascript" src="sysdateParammgmt.js"></script>

</head>
<body> 
<odin:base>
<odin:form action="/com/insigma/siis/local/module/common/sysdateparmmgmt/SaveAction.do?method=save" method="post">
<odin:hidden property="delData"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="生成下一年日历" handler="nextSysdate" />
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/> 
<br><br>
<table align="center">
<tr>
	<odin:textEdit property="nd" label="年度" maxlength="4" width="70"></odin:textEdit>
	<td width="150"></td><td width="150"></td>
	<td width="150"></td><td width="150"></td>
</tr>
<tr><td valign="top" colspan="6"><div id="div_grid"></div></td></tr></table>
<odin:editgrid sm="checkbox" property="gridItem" applyTo="div_grid" autoFill="false" beforeedit="beforeedit" afteredit="afteredit" title="调资项目" width="765" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="eaz062" /> 
  <odin:gridDataCol name="eaz063" />   
  <odin:gridDataCol name="eaz064" />
  <odin:gridDataCol name="eaz065" />
  <odin:gridDataCol name="eaz066" />
  <odin:gridDataCol name="eaz067"  isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header=""  dataIndex="flag" hidden="true" />
  <odin:gridColumn  header="业务所属期"  dataIndex="aae002" editor="text" edited="true" width="100" required="true"/>
  <odin:gridColumn  header="征缴起始日期" dataIndex="eaz062" editor="date" edited="true" width="100" />
  <odin:gridColumn  header="征缴结束日期" dataIndex="eaz063" editor="date" edited="true"  width="100"/>
  
  <odin:gridColumn  header="征缴结算结束日期" dataIndex="eaz064" editor="date"  edited="true"  width="110"/>
  <odin:gridColumn  header="支付起始日期" dataIndex="eaz065" editor="date" edited="true"   width="100" />
  <odin:gridColumn  header="支付结束日期" dataIndex="eaz066" editor="date" edited="true"  width="100" />
  <odin:gridColumn  header="支付结算结束日期" dataIndex="eaz067" editor="date"  edited="true" width="110" isLast="true"/>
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

