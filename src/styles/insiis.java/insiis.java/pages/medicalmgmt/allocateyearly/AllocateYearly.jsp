<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>年结算</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="allocateYearly.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="年结算生成(<U>C</U>)"  handler="doSave" iconCls="iconToolBarBtnCompute"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocateyearly/SaveAction.do?method=save" method="post">
<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		       
	<odin:textEdit property="aae030" label="月结算开始日期" size="24" maxlength="8"  required="TRUE"/>
	<odin:textEdit property="aae031" label="月结算结束日期" size="24"  maxlength="8" required="TRUE" />		
	<td colspan="4">
    <table>
        <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" 
		     	tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构"/>
		<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
   </table>
    </td>
		 <odin:hidden property="aaz107" />
	 <odin:hidden property="akb020" />
   </tr>
   <tr>
     <odin:select property="ekf004" codeType="ekf004" label="&nbsp&nbsp&nbsp&nbsp管理员" disabled="false"  size="20"   ></odin:select>  
	<td></td><td></td><td></td><td></td><td></td> 
	 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="eka024" codeType="eka024"/>
<odin:editgrid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" beforeedit="do1" width="778" rowDbClick="doDbClick"  height="400">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
	<odin:gridDataCol name="aka018" />
	<odin:gridDataCol name="akb020" />
	<odin:gridDataCol name="aae044" />
	<odin:gridDataCol name="aaz107" />
	<odin:gridDataCol name="aae030" />
	<odin:gridDataCol name="aae031" />
	<odin:gridDataCol name="ekb011" />
	<odin:gridDataCol name="akb094" />
    <odin:gridDataCol name="ekz002" />
  <odin:gridDataCol name="akc264" type="float" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  	<odin:gridColumn  header="医疗机构编码" dataIndex="akb020" width="80"/>
  	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="100"/>
  	<odin:gridColumn  header="医疗机构ID" dataIndex="aaz107" hidden="true"/>
	<odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
	<odin:gridColumn  header="结束日期" dataIndex="aae031" width="80"/>
	<odin:gridColumn  header="考核金额" dataIndex="ekb011"    editor="number" width="80"/>
	<odin:gridColumn  header="年度累计应付总额" dataIndex="akb094" editor="number" edited="false" width="80"/>
 	<odin:gridColumn  header="是否已结算" dataIndex="ekz002" hidden="true"/>
	<odin:gridColumn  header="实付总额" dataIndex="akc264" width="80"   editor="number" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=SysParam.sysdate;
		 document.all.aae030.value=date.getFullYear()+"-"+'01' ;
	     document.all.aae031.value=date.getFullYear()+"-"+12 ;	
	});
</script>  

</odin:base>
</body>
</html>
<tags:SysParam/>

