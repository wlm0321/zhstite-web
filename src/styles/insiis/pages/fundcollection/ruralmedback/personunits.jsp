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
<body>
<odin:base>
<script type="text/javascript" src="personunits.js"></script>
<script type="text/javascript" src="findPersonInsureInfoEndStub.js"></script>
<tags:ShortcutKey />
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
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/ruralmedback/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="checkUnitsInsuresState" selectFailure="orgSearch"/>
			   </tr>			    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>

<odin:hidden property="eac001" />
<odin:hidden property="aac001" />
<odin:hidden property="aac003" />
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:editgrid property="ac25" title="险种信息" width="784" height="400"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="ezd001"/>  
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="aaz289"/>
    <odin:gridDataCol name="aaz001"/>
   <odin:gridDataCol name="aaz157"/>
  <odin:gridDataCol name="aaz159" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="险种"  width="80" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
   <odin:gridColumn  header="单位名称" width="180" dataIndex="aab004"  edited="false" hidden="false"/>
  <odin:gridColumn  header="单位编码" width="80" dataIndex="aab001"  edited="false" hidden="false"/>
  <odin:gridColumn  header="险种规则" width="160" dataIndex="aaz289"  editor="select" codeType="AAZ289" edited="false" hidden="false"/>
  <odin:gridColumn  header="特殊标志" width="100" dataIndex="ezd001" codeType="EZD001" edited="false" editor="select"/>
    <odin:gridColumn  header="单位ID" width="80" dataIndex="aaz001"  edited="false" hidden="true"/>
  <odin:gridColumn  header="人员保险明细ID" width="120" hidden="true" dataIndex="aaz157" edited="false" />
  <odin:gridColumn  header="人员参保关系ID" width="120" hidden="true" dataIndex="aaz159" edited="false" isLast="true"/>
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
<tags:SysParam/>
<tags:SysCalControl/>


