<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异常交易处理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getExpInfoStub.js"></script> 
<script type="text/javascript" src="MedExpenseUpdate.js"></script>
</head>
<body>
<odin:base> 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:separator />
	<odin:buttonForToolBar text="更新(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" /> 
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medexpenseupdate/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/> 
<odin:hidden property="aac003"/> 
<odin:hidden property="eac001"/> 
<odin:hidden property="aae283"/> 
<odin:groupBox title="输入查询条件">
 <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	<tr>
		<odin:dateEdit property="aae030" label="时间段" size="10" onkeydown="doTab(this)" onblur="doTime(this)"/>
		<td>---</td>
		<odin:dateEdit property="aae031" size="10" onkeydown="doTab(this)" onblur="doAae031(this)"/>
		<td><odin:select property="aka078" label="就医类型" data="['1','门诊结算'],['2','出院结算']" size="11"/></td>		   		  
		<odin:textEdit property="aaz216" label="结算流水号" size="21" colspan="2"/> 
	</tr>
</table>
</odin:groupBox> 
 
<odin:gridSelectColJs name="aka078" codeType="AKA078"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="AKA077"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false"   title="费用信息" width="785"  pageSize="100" rowDbClick="doDbClick"
height="180" topBarId="myToolBar1" bbarId="pagetoolbar" > 
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aae283" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="aka078" />   
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="aka077" />
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="akc264" />
  <odin:gridDataCol name="elc007" />
  <odin:gridDataCol name="akb081" />
  <odin:gridDataCol name="akb067" />
  <odin:gridDataCol name="ake039" />
  <odin:gridDataCol name="ake035" />
  <odin:gridDataCol name="ake026" />
  <odin:gridDataCol name="ake034" />
  <odin:gridDataCol name="eke024" />
  <odin:gridDataCol name="ake043" />
  <odin:gridDataCol name="ake032" />
  <odin:gridDataCol name="ake036" />
  <odin:gridDataCol name="dbzf" />
  <odin:gridDataCol name="ake029" />
  <odin:gridDataCol name="eke048" />
  <odin:gridDataCol name="ake046" />
  <odin:gridDataCol name="eke045" />
  <odin:gridDataCol name="eke046" />
  <odin:gridDataCol name="eke045" /> 
  <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="结算流水号" dataIndex="aaz216" width="85" editor="text" edited="true" align="center"/>
  <odin:gridColumn  header="登记流水号" dataIndex="aaz217" width="85" hidden="true"/>
  <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="120" />
  <odin:gridColumn  header="医疗机构" dataIndex="aae044"   width="120"/>
  <odin:gridColumn  header="社保编号" dataIndex="eac001" width="80" editor="text" edited="true" />
  <odin:gridColumn  header="个人编号" hidden="true"  dataIndex="aac001" width="100" align="center"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="45" align="center"/>
  <odin:gridColumn  header="险种类型" hidden="true" dataIndex="eae020" width="80" align="center"/>
  <odin:gridColumn  header="就医类型" dataIndex="aka078" editor="select" edited="false" codeType="AKA078" width="60" align="center"/>
  <odin:gridColumn  header="结算时间" dataIndex="ake010" width="70" align="center"/>
  <odin:gridColumn  header="退费标志" dataIndex="aka077" editor="select" edited="false" codeType="AKA077" width="60" align="center"/>
  <odin:gridColumn  header="经办人"  dataIndex="aae011"  hidden="true" width="120" align="center"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" hidden="true" width="120" align="center"/>
  <odin:gridColumn  header="费用总额" dataIndex="akc264" width="80" align="center"/>
  <odin:gridColumn  header="报销金额" dataIndex="elc007" width="80" align="center"/>
  <odin:gridColumn  header="社保支付" dataIndex="akb081" width="80" align="center"/>
  <odin:gridColumn  header="现金支付" dataIndex="akb067" width="80" align="center"/> 
  <odin:gridColumn  header="统筹基金" dataIndex="ake039" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="公务员补助" dataIndex="ake035" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="企事业补助" dataIndex="ake026" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="当年账户" dataIndex="ake034" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="劳模补助支出" dataIndex="eke024" width="80" hidden="true" align="center"/> 
  <odin:gridColumn  header="离休专项基金" dataIndex="ake043" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="二乙专项基金" dataIndex="ake032" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="历年账户" dataIndex="ake036" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="大病支出" dataIndex="dbzf" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="补充医疗基金支出" dataIndex="ake029" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="残联基金支出" dataIndex="eke048" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="共济账户" dataIndex="ake046" width="80" hidden="true"/>
  <odin:gridColumn  header="医疗救助支出" dataIndex="eke045" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="优抚基金支出" dataIndex="eke046" width="80" hidden="true" align="center"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="160" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
</odin:gridJsonData>		
</odin:editgrid>  

<odin:groupBox title="费用明细信息">
<table border="0" id="myform3" align="center" width="100%"  cellpadding="0" cellspacing="0">		  
<tr>
<odin:textEdit property="aaz216_1"  label="结算流水号" size="15"  readonly="true"  />
<odin:textEdit property="aae044"  label="就诊医院" size="70" readonly="true" colspan="7"/>     
</tr>
<tr>
<odin:textEdit property="akc264"  label="费用总额" size="15" readonly="true"/>    		     
<odin:textEdit property="akb081"  label="医保费用" size="15" readonly="true"/>  			   
<odin:textEdit property="akb067"  label="现金支付" size="15" readonly="true"/> 
<odin:textEdit property="elc007"  label="合计报销" size="15" readonly="true"/>    
</tr> 
<tr>
<odin:textEdit property="ake039"  label="统筹基金" size="15" readonly="true"/>
<odin:textEdit property="ake035"  label="公务员补助" size="15" readonly="true"/>		   
<odin:textEdit property="ake026"  label="企事业补助" size="15" readonly="true"/>	
<odin:textEdit property="ake034"  label="当年账户" size="15" readonly="true"/>  
</tr> 
<tr>
<odin:textEdit property="eke024"  label="劳模补助支出" size="15" readonly="true"/>
<odin:textEdit property="ake043"  label="离休专项基金" size="15" readonly="true"/>		     		     	   
<odin:textEdit property="ake032"  label="二乙专项基金" size="15" readonly="true"/>
<odin:textEdit property="ake036"  label="历年账户" size="15" readonly="true"/>	
</tr>  
<tr> 
<odin:textEdit property="dbzf"  label="大病支出"  size="15" readonly="true"/> 
<odin:textEdit property="ake029"  label="补充医疗基金支出"  size="15" readonly="true"/> 
<odin:textEdit property="eke048"  label="残联基金支出" size="15" readonly="true"/> 
<odin:textEdit property="ake046"  label="共济账户" size="15" readonly="true"/>	
</tr>
<tr>  
<odin:textEdit property="eke045"  label="医疗救助支出"  size="15" readonly="true"/>
<odin:textEdit property="eke046"  label="优抚基金支出" size="15" readonly="true"/> 
</tr>	
<tr>  
<odin:textarea property="aae013"   label="备注" rows="5" colspan="9"   /> 
</tr>			   	   			   			   	   
</table>
 </odin:groupBox> 

</odin:form>
 <script>
	Ext.onReady(function(){
		var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae031.value=abc;
	}); 
</script>
</odin:base>
</body>
</html>

