<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>困境儿童超龄处理</title>
<odin:head/>
<script type="text/javascript" src="Troubledchildren.js"></script>
<script type="text/javascript" src="takehxk1Stub.js"></script>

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
<odin:gridSelectColJs name="hxk002" codeType="HXK002"></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hxk002"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="aae030"/>
	  <odin:gridDataCol name="aae031"/>
	  <odin:gridDataCol name="hkc036" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="80" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="80" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="救助类别"     dataIndex="hxk002" hidden="false" edited="false" width="150" codeType="HXK002" />
	  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="提交人"   width="80" dataIndex="hkc036" edited="false"  edited="false"/>
	  <odin:gridColumn  header="开始时间"  width="90"  dataIndex="aae030"  edited="false" />
	  <odin:gridColumn  header="结束时间"  width="90"  dataIndex="aae031"  edited="false" isLast="true"/>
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

