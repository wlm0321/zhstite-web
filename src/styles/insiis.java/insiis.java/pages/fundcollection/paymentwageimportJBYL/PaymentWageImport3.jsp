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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="审核不通过"  handler="save1" />	
	<odin:buttonForToolBar isLast="true" text="审核通过"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/fundcollection/paymentwageimport/SaveAction.do?method=save" method="post">
	<odin:groupBox title="查询条件">
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
		   <tr>
				<odin:select property="flagg" label="是否审核" value="0" data="['1','是'],['0','否']" editor="false"/>
				<td><odin:button handler="setPayimport1" text="查询"></odin:button></td>
		</tr>
	    </table>
    </odin:groupBox>
<odin:toolBar property="ToolBar">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <!-- odin:separator  -->
	  <!-- odin:buttonForToolBar text="校验" handler="checkPersonBatch" -->
	  <odin:separator />
	 <odin:buttonForToolBar text="确定" handler="setPayimport2"   isLast="true"  ></odin:buttonForToolBar> 
	</odin:toolBar>   

	<odin:editgrid property="payimport1" title="未审核列表" width="785"  height="380" 
	 url="/common/pageQueryAction.do?method=query" sm="row"
	 afteredit="changeSelect" autoFill="true" topBarId="ToolBar" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="checked1" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" />
  <odin:gridDataCol name="aaz001f" />
  <odin:gridDataCol name="count1" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="payimport1" dataIndex="checked1" width="30" checkBoxClick="setPayimport2" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="单位编码" dataIndex="aab001" />
  <odin:gridColumn  header="单" dataIndex="aaz001f" hidden="true"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" />
  <odin:gridColumn  header="人数" dataIndex="count1" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>
	
	 
<odin:editgrid property="payimport2" title="人员基数申报列表" width="785"  height="380" 
	 url="/common/pageQueryAction.do?method=query" sm="row"
	 afteredit="changeSelect" autoFill="true" topBarId="ToolBar" >
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check2" />
  <odin:gridDataCol name="checked" />
   <odin:gridDataCol name="num" />
   <odin:gridDataCol name="numid" />
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" /> 
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aaz157" />
  <odin:gridDataCol name="aic020" />
  <odin:gridDataCol name="aac040" />
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="申请状态" dataIndex="check2" width="100" />
  <odin:gridColumn  header="组织" dataIndex="checked" hidden="true"/>
  <odin:gridColumn  header="组织ID" dataIndex="aaz001" hidden="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="主键"  dataIndex="numid" hidden="true"/>
  <odin:gridColumn  header="险种"  dataIndex="aae140" hidden="true"/>
  <odin:gridColumn  header="a"  dataIndex="aaz157" hidden="true"/>
  <odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true"/>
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
<odin:hidden property="rizhi"/>
<odin:hidden property="flag" value="1"/>
<odin:hidden property="mode" value="3"/>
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

