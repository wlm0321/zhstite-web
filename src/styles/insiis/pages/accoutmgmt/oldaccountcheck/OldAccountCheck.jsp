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
<title>事业账户数据整理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body> 
<script type="text/javascript" src="OldAccountCheck.js"></script>
<script type="text/javascript" src="getAccountInfoStub.js"></script>
<script type="text/javascript" src="getInsureInfoStub.js"></script>
<style type="text/css">
.redbackgroundcolor {
	background-color: #F00000;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="query"/>

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar  text="计算<u>C</u>)" iconCls="iconToolBarBtnCompute" handler="compute" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)" iconCls="iconToolBarBtnSave" handler="save" isLast="true"/> 
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/oldaccountcheck/SaveAction.do?method=save">
	<table width="100%">
		<odin:hidden property="aac001"/>
		<odin:hidden property="aaz159"/>
		
	</table>
	<table align="left">
		<tr>
			<td valign="top">
				<div id="div_grid"></div>
			</td>
		</tr>
	</table>
<odin:gridSelectColJs name="zcxz" codeType="ZCXZ"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:separator />
  <odin:buttonForToolBar text="增加" handler="addProject"  isLast="true"></odin:buttonForToolBar>  
</odin:toolBar>
<odin:editgrid property="gridItem" topBarId="myToolBar" applyTo="div_grid" autoFill="false"  title="账户信息" width="775" height="480">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aaz159" />
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aic080" />
  <odin:gridDataCol name="aic079" />
  <odin:gridDataCol name="xtbj" />  
  <odin:gridDataCol name="xzqsf" />
  <odin:gridDataCol name="sjsf" />
  <odin:gridDataCol name="xzqcy" />
  <odin:gridDataCol name="sjcy" />
  <odin:gridDataCol name="xghjfjs" />
  <odin:gridDataCol name="zcxz" />
  <odin:gridDataCol name="xghzfbj"  isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn  header="人员id"  dataIndex="aac001" hidden="true" edited="false" width="60"/>
<odin:gridColumn  header="参保id"  dataIndex="aaz159"  hidden="true" edited="false" width="60"/>
  <odin:gridColumn  header="年度"  dataIndex="aae001" edited="true"  editor="text" width="60"/>
  <odin:gridColumn  header="缴费基数" dataIndex="aic080" edited="false"  width="60"/>
  <odin:gridColumn  header="缴费月数" dataIndex="aic079" edited="true"  editor="text" width="60"/>
  <odin:gridColumn  header="划入金额" dataIndex="xtbj"  edited="false"  width="60" />
  <odin:gridColumn  header="秀洲政策"  dataIndex="xzqsf" edited="false"  width="60"/>
  <odin:gridColumn  header="市级政策" dataIndex="sjsf"   edited="false" width="60" />
  <odin:gridColumn  header="秀洲差异"  dataIndex="xzqcy" edited="false" width="60"/>
  <odin:gridColumn  header="市级差异"  dataIndex="sjcy" edited="false"  width="60"/>
  <odin:gridColumn  header="修改后基数"  dataIndex="xghjfjs" edited="true" editor="text" width="100"/>
  <odin:gridColumn  header="政策选择"  dataIndex="zcxz" edited="true"  editor="select"  codeType="ZCXZ" width="80"/>
  <odin:gridColumn  header="计算后划入金额" dataIndex="xghzfbj"  edited="false" width="100" isLast="true"/>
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

