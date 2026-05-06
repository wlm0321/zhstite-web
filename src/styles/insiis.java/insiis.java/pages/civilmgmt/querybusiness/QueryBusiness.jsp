<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>低保待办事件</title>
<odin:head/>
<script type="text/javascript" src="QueryBusiness.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:gridSelectColJs name="hkc310" codeType="HKC310" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc184" codeType="HKC184" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" sm="cell" topToolBar="true" url="/com/insigma/siis/local/module/civilmgmt/querybusiness/QuerybusinessAction.do?method=querybusiness"  width="786" height="420" autoFill="false"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="hkc311"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc310"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="hkc184"/>
	  <odin:gridDataCol name="hkc052"/> 
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae217" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="120" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
  	  <odin:gridColumn  header="流程流水号" width="80" hidden="true" edited="false" dataIndex="hkc311" />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="functionid" width="80" hidden="true" edited="false" dataIndex="functionid" />
  	  <odin:gridColumn  header="opseno" width="80" hidden="true" edited="false" dataIndex="opseno" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="110" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="HKC310" editor="select" dataIndex="hkc310" />
	  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="结果" width="70" edited="false" dataIndex="hkc184" editor="select" codeType="hkc184" />
	  <odin:gridColumn  header="备注"  width="190" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="经办人"   width="50" dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间" width="80" dataIndex="aae217"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:base>
<script>
	Ext.onReady(function(){
		query();
	});
</script>
</body>
</html>

