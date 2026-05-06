<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="medsettlemented.js"></script>
<!--
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="saveTiaoZhenStub.js"></script>
-->
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="生成本地月结算数据(<U>C</U>)"  handler="onSave" iconCls="iconToolBarBtnCompute"/>
	<odin:separator />
	<odin:buttonForToolBar  text="应付保存(<U>C</U>)"  handler="doChange"  />
	<odin:separator />
	<odin:buttonForToolBar  text="应收保存(<U>B</U>)"  handler="doChange1"  />
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		
    
       <odin:dateEdit property="ake010_bg" label="月结算开始日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
     <odin:dateEdit property="ake010_ed" label="月结算结束时间" size="20"    onkeydown="doTab(this)" onblur="doAae031(this)" />		
 
    <odin:textEdit property="afc004" label="清算流水号"   size="14"></odin:textEdit>  
    
	  
   </tr>
    
    <tr>
    	 <odin:select property="afc002" label="应收审核状态"  value="0" codeType="EAZ002"  filter=" aaa102 in ('0','1')"  size="20" />    
  
    	 <odin:select property="afc001" label="应付审核状态"  value="0" codeType="EAZ002"  filter=" aaa102 in ('0','1')"  size="20" />    
    <odin:hidden property="cflag" />
    
    <td colspan="1">       
    <table>
    <tr>
    <td > </td>
   	</tr> 
	</table>  
	 <td>     
	 <td  align="right" colspan="5"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
    </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
 <odin:hidden property="aka028" value="0" />  
 <odin:hidden property="eke108" />       
<odin:form  styleId="thisForm"  action="/com/insigma/siis/local/module/medicalmgmt/medsettlemented/SaveAction.do?method=save" method="post">
 <odin:hidden property="aaz272" />
	 <odin:hidden property="eaz002" />
	  <odin:hidden property="akc2641" />
	   <odin:hidden property="akb0901" />
	 <odin:hidden property="akb020" />  
	 <odin:hidden property="aka018_1" />  
	 <odin:hidden property="aaz107_1" />  
	
<odin:hidden property="grid1Data" />
<odin:hidden property="flag" />
<odin:hidden property="eae020" />
<odin:gridSelectColJs name="aka028" codeType="aka028"/>
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="afc001" codeType="eaz002"/>
<odin:gridSelectColJs name="afc002" codeType="eaz002"/>
<odin:grid property="grid1"  autoFill="false" title="社保清算费用拨付信息" width="778"  url="/common/pageQueryAction.do?method=query"    height="280">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="afc001" />
   <odin:gridDataCol name="afc002" />
   <odin:gridDataCol name="aaz107" /> 
  <odin:gridDataCol name="akb100" />
    <odin:gridDataCol name="akb101" />
    
   <odin:gridDataCol name="afc004" />
  <odin:gridDataCol name="aae030" />
   <odin:gridDataCol name="aaz272" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="akb065" type="float"/>
  <odin:gridDataCol name="ekb009" type="float"/>
  <odin:gridDataCol name="akb079" type="float"/>
  <odin:gridDataCol name="ekb014" type="float"/>
  <odin:gridDataCol name="ekb015" type="float"/>
  <odin:gridDataCol name="akb068" type="float"/>
  <odin:gridDataCol name="ekb001" type="float"/>
  <odin:gridDataCol name="ekb002" type="float"/>
  <odin:gridDataCol name="ekb005" type="float"/> 
  <odin:gridDataCol name="ekb003" type="float"/>
  <odin:gridDataCol name="ekb017" type="float"/> 
  <odin:gridDataCol name="ekb004" type="float"/>
  <odin:gridDataCol name="akb094" type="float"/>
  <odin:gridDataCol name="akb082" type="float"/>
  <odin:gridDataCol name="akb090" type="float"/>
  <odin:gridDataCol name="ekb011" type="float"/>
  <odin:gridDataCol name="akb069" type="float"/>
  <odin:gridDataCol name="ekb020" type="float"/>
    <odin:gridDataCol name="ekb021" type="float"/>
    <odin:gridDataCol name="ekb022" type="float"/>
    <odin:gridDataCol name="ekb023" type="float"/>
    <odin:gridDataCol name="ekb024" type="float"/>
    <odin:gridDataCol name="ekb025" type="float"/>
    <odin:gridDataCol name="ekb026" type="float"/>
    <odin:gridDataCol name="ekb027" type="float"/>
    <odin:gridDataCol name="ekb028" type="float"/>
    <odin:gridDataCol name="ekb029" type="float"/>
    <odin:gridDataCol name="aae013" />
    <odin:gridDataCol name="ake056" />
  <odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="应付审核状态" dataIndex="afc001" codeType="eaz002" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="应收审核状态" dataIndex="afc002" codeType="eaz002" editor="select" edited="false"  width="60"/>

 <odin:gridColumn  header="平台下载清算id" dataIndex="afc004"    width="90"/>
 <odin:gridColumn  header=" id" dataIndex="aaz272"  hidden="true"   width="90"/>
    <odin:gridColumn  header="平台下载应付" dataIndex="akb100" width="90"/>
    <odin:gridColumn  header="平台下载应收" dataIndex="akb101" width="90"/>
    <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true" width="90"/>  
    <odin:gridColumn  header="清算开始日期" dataIndex="aae030" width="90"/>
    <odin:gridColumn  header="清算结束日期" dataIndex="aae031" width="90"/>
    <odin:gridColumn  header="月结算日期" dataIndex="ake056" width="90"/>
        <odin:gridColumn  header="社保实付总额" dataIndex="akc264" width="80"  />
    
    <odin:gridColumn  header="总费用"       dataIndex="akb065"  width="80"/>  
    <odin:gridColumn  header="门诊人次"     dataIndex="ekb009"  width="80"/>
    <odin:gridColumn  header="住院人次"     dataIndex="akb079"  width="80"/>  
    <odin:gridColumn  header="家庭病床人次"  dataIndex="ekb022"  width="80"/>  
    <odin:gridColumn  header="规定病人次"    dataIndex="ekb021" width="80"/>  
    <odin:gridColumn  header="当年账户"     dataIndex="ekb014"  width="80"/>
    <odin:gridColumn  header="历年账户"     dataIndex="ekb015"  width="80"/>
    <odin:gridColumn  header="统筹基金"     dataIndex="akb068"  width="60"/> 
    <odin:gridColumn  header="公务员补助"    dataIndex="ekb002"  width="80"/> 
    <odin:gridColumn  header="单位补助"      dataIndex="ekb005"  width="80"/>
     <odin:gridColumn  header="二乙基金"     dataIndex="ekb017"  width="80"/>
    <odin:gridColumn  header="劳模基金"      dataIndex="ekb004"  width="80"/>
    <odin:gridColumn  header="离休基金"      dataIndex="ekb003"  width="80"/>
   <odin:gridColumn  header="社保支付"        dataIndex="akb094" width="80"/>
   <odin:gridColumn  header="补充支付"        dataIndex="ekb001" width="100"/>
     <odin:gridColumn  header="审核扣款(明细)" dataIndex="akb069" editor="text" width="100"  />
      <odin:gridColumn  header="备注" dataIndex="aae013" width="120" isLast="true"/>
 
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
<!--
 <odin:groupBox title="拨付详细信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	   
	     <odin:textEdit property="aae044_1" label="定点机构"  readonly="true" size="12"/>
	     <odin:textEdit property="aae030_1" label="登帐开始时间"  readonly="true" size="12"/>
	     <odin:textEdit property="aae031_1" label="登帐结束时间"  readonly="true" size="12"/>
	     <odin:textEdit property="ekb009" label="门诊人次"  readonly="true" size="12"/> 
	   </tr>
	   <tr>
	     
	     <odin:textEdit property="akb079"   label="住院人次"  readonly="true" size="12"/>
	     <odin:textEdit property="ekb021"   label="规定病人次"  readonly="true" size="12"/>
	     <odin:textEdit property="ekb022"   label="家庭病床人次"  readonly="true" size="12"/>
         <odin:textEdit property="akb065"   label="总费用"    readonly="true" size="12"/>
	 
	   </tr>
	   <tr>
	       <odin:textEdit property="ekb014" label="当年账户"    readonly="true" size="12"/>
	     <odin:textEdit property="ekb015" label="历年账户"  readonly="true" size="12"/>
	
	     <odin:textEdit property="akb068" label="统筹基金"  readonly="true" size="12"/> 
	     <odin:textEdit property="ekb002" label="公务员补助"  readonly="true" size="12"/>
	       
	  
	   </tr>
	   <tr>
	     <odin:textEdit property="ekb005" label="单位补助"  readonly="true" size="12"/>
	     <odin:textEdit property="ekb017" label="二乙基金"  readonly="true" size="12"/>
	 
	      <odin:textEdit property="ekb004" label="劳模基金"  readonly="true" size="12"/>
	      <odin:textEdit property="ekb003" label="离休基金"  readonly="true" size="12"/> 
	   
	   
	   </tr>
	   <tr>
	       <odin:textEdit property="akb094" label="社保支付"  readonly="true" size="12"/>
	      <odin:textEdit property="ekb001" label="补充支付"  readonly="true" size="12"/>
	 
	   <odin:textEdit property="akb069" label="审核扣款(明细)"  readonly="true" size="12"/>
	   <odin:numberEdit property="ekb020" label="审核扣款"  decimalPrecision="2"   style="color:#FF0000;"  onchange="ekb020Change(this)" size="12"/>
	 
	    </tr> 
	      <odin:numberEdit property="ekb028" label="扣除定金"  decimalPrecision="2"   style="color:#FF0000;"  onchange="ekb028Change(this)" size="12"/>
	     <odin:numberEdit property="ekb011" label="暂缓拨付"   style="color:#FF0000;"  decimalPrecision="2"  onchange="ekb011Change(this)" size="12"/>
	
	      <odin:numberEdit property="ekb029" label="支付暂缓拨付款"   style="color:#FF0000;"  decimalPrecision="2"  onchange="ekb029Change(this)" size="12"/>
	      <odin:numberEdit property="ekb027" label="调整金额"   style="color:#FF0000;"  decimalPrecision="2"  onchange="ekb027Change(this)" size="12"/>
	
	 	   <tr>   
         <odin:textEdit property="akb082" label="预留比例"  readonly="true" size="12"/>
	    <odin:textEdit property="akb090" label="预留金额"  readonly="true" size="12"/>
	    <odin:textEdit property="akc264" label="社保实付总额"     readonly="true" size="12"/>
     
	    
	   </tr>
	   <odin:textEdit property="aae013"  label="备注"  size="95" colspan="8" ></odin:textEdit>
	 </table> 
</odin:groupBox>
-->
 </odin:form>  
	<script>
 
</script>
</odin:base>
</body>
</html>

