<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>代发单位综合信息查询</title>
<odin:head/>
<script type="text/javascript" src="compangSelect.js"></script>
<script type="text/javascript" src="canChangeStub.js"></script>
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
	<odin:buttonForToolBar  text="" handler="query" isLast="true"/>
</odin:toolBar>

<table width="100%">
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
	<tr>
		<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
		dispWidth="515" selectFailure="orgSearch" label="单位查询" />
	</tr>
	<tr>
		<odin:dateEdit property="aae002" label="操作时间" colspan="8" format="Ym" onchange="getAllInfo()"></odin:dateEdit>
	</tr>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>


<odin:hidden property="aaz001"/>
<odin:gridSelectColJs name="eae003" codeType="EAE003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae116" codeType="AAE116" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator /> 				
		</odin:toolBar>	
<odin:editgrid property="grid" width="786" title="代发人员" height="200" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="eac001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="eae003"/>
	  <odin:gridDataCol name="eae007"/>
	  <odin:gridDataCol name="eae008"/>
	  <odin:gridDataCol name="aae116" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="社保编码" width="100" hidden="false" edited="false" dataIndex="eac001" />
  	  <odin:gridColumn  header="姓名" width="80" hidden="false" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="130" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="待遇类别" width="100" edited="false" dataIndex="eae003" codeType="EAE003" editor="select"/>
  	  <odin:gridColumn  header="待遇享受开始时间" width="120" edited="false" dataIndex="eae007" codeType="AAE145"/>
  	  <odin:gridColumn  header="待遇享受结束时间" width="120" edited="false"  dataIndex="eae008" />
  	  <odin:gridColumn  header="待遇发放状态" width="100" edited="false" dataIndex="aae116" editor="select" codeType="AAE116" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>	
</odin:editgrid>

<odin:gridSelectColJs name="eae003" codeType="EAE003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae014" codeType="EAE014" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator /> 				
		</odin:toolBar>	
<odin:editgrid property="grid1" width="786" title="代发明细" height="200" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="aaa037"/>
	  <odin:gridDataCol name="eae003"/>
	  <odin:gridDataCol name="eae014"/>
	  <odin:gridDataCol name="eac046"/>
	  <odin:gridDataCol name="aae008"/>
	  <odin:gridDataCol name="aae010"/>
	  <odin:gridDataCol name="aae019" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="业务期" width="80" hidden="false" edited="false" dataIndex="aae002" />
  	  <odin:gridColumn  header="项目名称" width="130" hidden="false" edited="false" dataIndex="aaa037" />
  	  <odin:gridColumn  header="待遇类别" width="80" edited="false" dataIndex="eae003" codeType="EAE003" editor="select"/>
  	  <odin:gridColumn  header="待遇支付类型" width="100" edited="false" dataIndex="eae014" codeType="eae014" editor="select"/>
  	  <odin:gridColumn  header="支付金额" width="80" edited="false" dataIndex="eac046" codeType="AAE145"/>
  	  <odin:gridColumn  header="银行名称" width="80" edited="false"  dataIndex="aae008" codeType="AAE008" editor="select"/>
  	  <odin:gridColumn  header="银行账号" width="120" edited="false" dataIndex="aae010" />
  	  <odin:gridColumn  header="待遇金额" width="80" edited="false" dataIndex="aae019" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>	
</odin:editgrid>

</odin:base>
</body>
</html>


