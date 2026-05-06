<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>调整信息镇、街道审核</title>
<odin:head/>
<script type="text/javascript" src="TownChangeAudit.js"></script>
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

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc303" codeType="HKC303" ></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aaz002"/>
	  <odin:gridDataCol name="aaz308"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="aaa121"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="hkc303"/> 
	  <odin:gridDataCol name="hkc052"/> 
	  <odin:gridDataCol name="hkc078"/>
	  <odin:gridDataCol name="hkc079" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="60" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="业务日志ID" width="80" hidden="true" edited="false" dataIndex="aaz002" />
  	  <odin:gridColumn  header="事件ID" width="80" hidden="true" edited="false" dataIndex="aaz308" />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="110" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="AAA121" editor="select" dataIndex="aaa121" />
	  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="调整原因"  width="80" dataIndex="hkc303" editor="select" codeType="hkc303" edited="false"/>
	  <odin:gridColumn  header="调整备注"  width="190" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="经办人"   width="50" dataIndex="hkc078" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间" width="80" dataIndex="hkc079"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
<script>
	Ext.onReady(function(){
		query();
	});
</script>
</body>
</html>

