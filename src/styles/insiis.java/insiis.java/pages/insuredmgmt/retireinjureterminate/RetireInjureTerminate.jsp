<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="RetireInjureTerminate.js"></script>
<script type="text/javascript" src="getPersonInjureNeedTerminateStub.js"></script>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<table>
  <tr>
    <td><div id="gridDiv_grid1"></div></td>
    <td><div id="gridDiv_grid2"></div></td>
  </tr>
</table>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/retireinjureterminate/SaveAction.do?method=save" method="post">
<odin:editgrid property="men" title="大于60周岁工伤缴费的男性职工" width="391" height="442" 
applyTo="gridDiv_grid1" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aac003"/>   
  <odin:gridDataCol name="aae135"/> 
  <odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="men"  dataIndex="check"  editor="checkbox" width="30" edited="true"/>
  <odin:gridColumn  id="yes" header="人员ID"  width="50"  hidden="true" dataIndex="aac001"  edited="false"/>
  <odin:gridColumn  header="组织ID"  width="50"  hidden="true" dataIndex="aaz001"  edited="false"/>
  <odin:gridColumn  header="姓名" width="70" dataIndex="aac003" edited="false"/>
  <odin:gridColumn  header="身份证" width="140"  dataIndex="aae135" edited="false"/>
  <odin:gridColumn  header="单位名称" width="120" dataIndex="aae044" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

<odin:editgrid property="women" title="大于50周岁工伤缴费的女性职工" width="390" height="442" 
 applyTo="gridDiv_grid2" autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aac003"/>   
  <odin:gridDataCol name="aae135"/> 
  <odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="selectall" gridName="women" dataIndex="check"  editor="checkbox" width="30" edited="true"/>
  <odin:gridColumn  header="人员ID"  width="50"  hidden="true" dataIndex="aac001"  edited="false"/>
  <odin:gridColumn  header="组织ID"  width="50"  hidden="true" dataIndex="aaz001"  edited="false"/>
  <odin:gridColumn  header="姓名" width="70" dataIndex="aac003" edited="false"/>
  <odin:gridColumn  header="身份证" width="140"  dataIndex="aae135" edited="false"/>
  <odin:gridColumn  header="单位名称" width="120" dataIndex="aae044" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>
<odin:hidden property="aae035"/>
<odin:hidden property="date"/>
<odin:hidden property="countmen"/>
<odin:hidden property="countwomen"/>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
	    insertAae035();	
	    getManInjureNeedTerminate();
	});
</script>

<tags:SysParam/>
</html>

