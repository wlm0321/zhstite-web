<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>低收入核对申请审核</title>
<odin:head/>
<script type="text/javascript" src="ApplyInfoAudit.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>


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
<odin:hidden property="ywyx"/>
<odin:gridSelectColJs name="hkc142" codeType="HKC142"></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc142"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="title"/> 
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="hkc052"/>
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="openiman" />
	  <odin:gridDataCol name="ekc001" />
	  <odin:gridDataCol name="aae012" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="80" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="业务影像" renderer="Openiman"  dataIndex="openiman" width="100"/> 
  	  <odin:gridColumn header="受理编号" dataIndex="ekc001" width="100"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="80" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
  	  <odin:gridColumn  header="opseno" hidden="true" width="70" edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true" width="70"  dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="title" hidden="true" width="80"  dataIndex="title" edited="false"/>
	  <odin:gridColumn  header="aae011" hidden="true" width="110" dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="核对意见"  width="120" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="经办人"   width="80" dataIndex="aae012" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间"  width="90"  dataIndex="aae217"  edited="false" isLast="true"/>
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

