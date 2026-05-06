<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费基数申报</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkOrgPersonStub.js"></script>
<script type="text/javascript" src="PaymentWageImport.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="getOrgPersonStub.js"></script>
</head>
<body >
<odin:base>
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="申报表打印(<U>P</U>)" handler="inprint" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="企业养老人员导出(<u>E</u>)"  handler="excelOrgEmployee" />	
	<odin:buttonForToolBar  text="事业养老人员导出(<u>E</u>)"  handler="excelOrgEmployee1" />	
	<odin:buttonForToolBar  text="就业保险人员导出(<u>E</u>)"  handler="excelOrgEmployee3" />	
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>I</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="记录(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/paymentwageimport/SaveAction.do?method=save" method="post">

	<odin:groupBox title="查询条件">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" selectFailure="orgSearch" dispWidth="520"/>
		   </tr>
		   <tr>
				<odin:select property="aae140" label="险种" codeType="AAE140" editor="false"/>
				<td><odin:button handler="searchPerInfo" text="查询"></odin:button></td>
		</tr>
	    </table>
    </odin:groupBox>
<odin:groupBox title="盘片导入(盘片格式 <序号><社保编码> <姓名> <身份证> <申报基数>)">
	<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>		 
	     <td><odin:checkbox property="port" label="使用导盘" onclick="changeflag()"></odin:checkbox>
	   </tr>			    		   
	</table>
</odin:groupBox>
<odin:toolBar property="ToolBar">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <!-- odin:separator  -->
	  <!-- odin:buttonForToolBar text="校验" handler="checkPersonBatch" -->
	  <odin:separator />
	  <odin:buttonForToolBar text="删除" handler="doCancel" isLast="true" /> 
	</odin:toolBar>    
<odin:editgrid property="payimport" title="人员基数申报列表" width="785"  height="380" 
	 url="/common/pageQueryAction.do?method=query" sm="row"
	 afteredit="changeSelect" autoFill="false" topBarId="ToolBar" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
   <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="aic020" />
  <odin:gridDataCol name="aac040" />
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="payimport" dataIndex="check" width="30" editor="checkbox" edited="false"/>
  <odin:gridColumn  header="组织ID" dataIndex="aaz001" hidden="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="人员ID" dataIndex="aac001" editor="number" edited="true" hidden="true"/>
  <odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证" dataIndex="aae135" width="150" renderer="changeToUrl"/>
  <odin:gridColumn  header="申报基数" dataIndex="aic020" editor="number" decimalPrecision="2" edited="true" width="80"/>
  <odin:gridColumn  header="工资" dataIndex="aac040" editor="number" decimalPrecision="2" edited="false" width="60" hidden="true"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="250"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="缴费基数申报人员导出" id="simpleExpWin" height="160"></odin:window>
<odin:hidden property="personcount"/>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="mode" value="2"/>
</odin:form>
</odin:base>
</body>
<script type="text/javascript">
   Ext.onReady(function(){
   		odin.setSelectValue("aae140",'10');
   		var str="aaa102 in('10','11')";
   		odin.loadDataForSelectStore('aae140','AAE140',null,str,true);
		//Ext.getCmp('mygroupBox1').hide();
   		document.all.aae140.value='10';
   		document.all.port.checked=false;
   }
   );
</script>
</html>
<tags:SysCalControl/>
<tags:SysParam />

