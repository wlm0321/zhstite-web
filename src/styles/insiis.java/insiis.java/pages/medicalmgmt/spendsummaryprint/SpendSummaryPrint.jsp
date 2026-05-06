<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基本医疗保险支出情况表打印</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="SpendSummaryPrint.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="Q" alt="true"  fn="printInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="saveInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="打印(<U>p</U>)" handler="printInfo" />
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="addInfo" iconCls="iconToolBarBtnAdd"  />	    
	<odin:buttonForToolBar text="删除(<U>d</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"  />
	<odin:buttonForToolBar text="更新(<U>u</U>)" handler="saveInfo" iconCls="iconToolBarBtnSave" />	
	<odin:buttonForToolBar text="" isLast="true"/>			
</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/spendsummaryprint/SaveAction.do?method=save" method="post">
<div id="basicinfo">
 <table cellspacing="4">

 	<tr >
 		<odin:dateEdit property="aae0301" label="结算日期" size="15"  onkeydown="doTab(this)" required="true" onblur="doTime(this)" />
     	<odin:dateEdit property="aae0311" label="-" size="15" onkeydown="doTab(this)" onblur="doAae031(this)" />
     	<!-- <td></td>
        <odin:select property="aaz324" codeType="AAZ324" label="是否包含救助费用" required="true" value="0" size="15"/> -->
 	</tr>
 	<tr>
		<odin:textEdit property="aae013" label="备注" colspan="4" size="45"/>
	</tr>
 	<tr>
 	 <odin:hidden property="aac001" />
 	 <odin:hidden property="aae135" />
 	 <odin:hidden property="aac003" />
 	 <odin:hidden property="eac001" />
 	 <odin:hidden property="aae030" />
 	 <odin:hidden property="aae031" />
 	 <odin:hidden property="aaz325" />
 	 <odin:hidden property="aaz324" value="1" />
 	 <odin:hidden property="flag" />
 	 </tr>
</table>
 </div>
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="查询信息" collapsible="true"/>


<odin:gridSelectColJs name="aaz324" codeType="AAZ324" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" topToolBar="false" autoFill="false" title="打印记录" 
	url="/common/pageQueryAction.do?method=query" pageSize="50" width="768" rowDbClick="doDbClick" height="320" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz325" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aaz324" />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="ake007" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
   <odin:gridColumn header="打印号" dataIndex="aaz325" width="80" edited="false" />
  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="80" edited="false"/>	 
  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="80" edited="false"/>
  <odin:gridColumn  header="是否包含救助费用" dataIndex="aaz324" width="120" hidden="true" codeType="aaz324" editor="select" edited="false" />
  <odin:gridColumn  header="备注" dataIndex="aae013" width="80" edited="false"/>
  <odin:gridColumn  header="打印日期" dataIndex="ake007" width="80" edited="false"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="80" edited="false"/>
  <odin:gridColumn  header="经办时间"   dataIndex="aae036" width="80" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:form>
<script>
	Ext.onReady(function(){	
	 var nowDate=new Date();
	 var abc=nowDate.format("Ymd");
	 var year=abc.substring(0,4)-1;
	 document.all.aae0301.value=year+"-01-01"; 
	 document.all.aae0311.value=year+"-12-31";
	});
</script>	
</odin:base>
</body>
</html>
<tags:SysParam/>



