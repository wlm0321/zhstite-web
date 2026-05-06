<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地报表补打</title>
<odin:head/>

<script type="text/javascript" src="<%=request.getContextPath()%>/js/callReportPrint.js"></script>
<script type="text/javascript" src="getPrintItemByAac001Stub.js"></script>
<script type="text/javascript" src="getReportDataStub.js"></script>
<script type="text/javascript" src="PrintAgain.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>


<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="重新打印(<U>S</U>)"  handler="print" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>


<div id="div_aaaa"></div>
<odin:groupBoxNew contentEl="div_aaaa" property="grid3" collapsible="false" title="报表信息"></odin:groupBoxNew>
<odin:gridSelectColJs name="icn210" codeType="ICN210" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:editgrid property="list3" applyTo="div_aaaa"  width="770" height="220"  autoFill="true" title="" >
<odin:gridJsonDataModel>
    <odin:gridDataCol name="check"/>
    <odin:gridDataCol name="icn200"/>
    <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aae135"/>
    <odin:gridDataCol name="icn210"/>
    <odin:gridDataCol name="aaa121"/>
    <odin:gridDataCol name="aae036" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
    <odin:gridColumn header="请选择" gridName="list3"  width="30" dataIndex="check"  edited="false"  editor="checkbox" edited="true" checkBoxClick="checkJBclick" />
 	<odin:gridColumn header="主键" width="20" dataIndex="icn200"  hidden="true" edited="false"/>
    <odin:gridColumn header="姓名" width="60" dataIndex="aac003"  hidden="false" edited="false"/>
 	<odin:gridColumn header="身份证" width="120" dataIndex="aae135"  hidden="false" edited="false"/>
 	<odin:gridColumn header="报表名称" width="150" dataIndex="icn210"  hidden="false" edited="false" editor="select" codeType="ICN210"/>
 	<odin:gridColumn header="经办业务" width="170" dataIndex="aaa121"  hidden="false" edited="false" editor="select" codeType="AAA121"/>
    <odin:gridColumn header="经办时间" width="110" dataIndex="aae036"  edited="false"  hidden="false" isLast="true"/>
  </odin:gridColumnModel>
<odin:gridJsonData>{ data:[] }</odin:gridJsonData>    
</odin:editgrid>





</odin:base>
</body>
</html>

