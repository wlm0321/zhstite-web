<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>罕见病登记备案未审核人员</title>
<odin:head/>
<script type="text/javascript" src="RareQuery.js"></script>
<script type="text/javascript" src="takeHKM2Stub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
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
	<odin:opLogButtonForToolBar></odin:opLogButtonForToolBar>
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:gridSelectColJs name="hkm003" codeType="HKM003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkm002" codeType="HKM002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz107" codeType="AAZ107" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
<odin:gridJsonDataModel>	
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkm002"/>
	  <odin:gridDataCol name="hkc002"/>
	  <odin:gridDataCol name="hkm001"/>
	  <odin:gridDataCol name="aka121"/>
	  <odin:gridDataCol name="aaz107"/>
	  <odin:gridDataCol name="hkm003"/>
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae036"/>
	  <odin:gridDataCol name="aab301" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="100" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc002" />
  	  <odin:gridColumn  header="姓名" width="69" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="130" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="参保险种" width="70" edited="false" codeType="HKM002"  editor="select" dataIndex="hkm002" />
  	  <odin:gridColumn  header="备案编号"     dataIndex="hkm001" hidden="false" edited="false" width="90"/>
  	  <odin:gridColumn  header="疾病名称" width="70" edited="false" hidden="false"  dataIndex="aka121" />
  	  <odin:gridColumn  header="诊断医院" width="70" edited="false" dataIndex="aaz107" codeType="AAZ107"  editor="select"/>
  	  <odin:gridColumn  header="家庭困难类型" width="70" edited="false" codeType="HKM003"  editor="select" dataIndex="hkm003" />
	  <odin:gridColumn  header="所属区" width="70" edited="false" dataIndex="aab301" codeType="AAB301" editor="select"/>
	  <odin:gridColumn  header="经办人"   width="60" dataIndex="aae011" edited="false"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>

<script type="text/javascript">
	Ext.onReady(
		function(){
			doSelect();
		}
	);
</script>
</body>
</html>

