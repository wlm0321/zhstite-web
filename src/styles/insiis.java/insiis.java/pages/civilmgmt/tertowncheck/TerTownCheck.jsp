<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>镇/街道审批</title>
<odin:head/>
<script type="text/javascript" src="TerTownCheck.js"></script>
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
<odin:gridSelectColJs name="hkc051" codeType="HKC051" ></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc051"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="hkc052"/> 
	  <odin:gridDataCol name="hkc078"/>
	  <odin:gridDataCol name="hkc079" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="80" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="80" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="HKC051" editor="select" dataIndex="hkc051" />
	  <odin:gridColumn  header="审批机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="审批意见" hidden="true" width="80" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="经办人"   width="110" dataIndex="hkc078" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间" width="100" hidden="true"   dataIndex="hkc079"  edited="false" isLast="true"/>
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

