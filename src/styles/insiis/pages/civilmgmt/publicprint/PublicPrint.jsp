<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>公示打印</title>
<odin:head/>
<script type="text/javascript" src="PublicPrint.js"></script>
<script type="text/javascript" src="getPeopleArchiveQueryStub.js"></script>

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
	<odin:buttonForToolBar  text="查询(<U>S</U>)"  handler="query"  iconCls="iconToolBarBtnQuery" isLast="true" />
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/publicprint/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:groupBox title="信息录入">
	<table>
	    <odin:tabLayOut/>
		<tr>
			<odin:dateEdit property="hkc075" label="公示结束时间"></odin:dateEdit>
			<td></td><td></td>
			<td></td><td></td>
		</tr>
	</table>
</odin:groupBox>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  rowDbClick="getChangeInfo">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="aae284"/> 
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aaa121"/> 
	  <odin:gridDataCol name="aae011"/> 
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="aaz002" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="80" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="80" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
	  <odin:gridColumn  id="yes" header="业务年月" width="70" edited="false" dataIndex="aae002" />
	  <odin:gridColumn  header="业务所属时间" hidden="true" width="80" dataIndex="aae284" edited="false"/>
	  <odin:gridColumn  header="经办时间" width="130" dataIndex="aae217"  edited="false"/>
	  <odin:gridColumn  header="业务类型" width="110" dataIndex="aaa121" codeType="AAA121"  editor="select" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办人" width="90" dataIndex="aae011" edited="false"/>
	  <odin:gridColumn  header="操作日志ID" width="100" hidden="true"  dataIndex="opseno" edited="false"/>
	  <odin:gridColumn  header="业务ID" width="100" hidden="true"   dataIndex="aaz002"  edited="false" isLast="true"/>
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

