<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算复核</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="allocateMonthlyReexamine.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="复审通过(<U>S</U>)"  handler="doAudit" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar  text="复审不通过(<U>U</U>)"  handler="doUnAudit" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>

<table width="98%" align="center">
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>		       
		     <odin:dateEdit property="aae0301" label="月结算开始日期" onkeydown="doTab(this)" onblur="doTime(this)" size="20" />
		     <odin:dateEdit property="aae0311" label="月结算结束日期"  onkeydown="doTab(this)" onblur="doAae031(this)" size="20" />		
			 <odin:textIconEdit property="aae0441" label="医疗机构" size="20" iconClick="openQuery"/>
			 <odin:hidden property="aaz1071" />
		   </tr>
		   <tr>	
		   	 <odin:select property="aka078" label="结算类型"     size="20" />  
		   	          <td width="20"></td>
	          <td width="40">
	          <td width="40">
			 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
		   </tr>
	   </table>
</odin:groupBox>  

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocatemonthlyreexamine/AuditAction.do?method=audit" method="post">	
<odin:hidden property="flag" />			
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>

<odin:editgrid property="grid1" autoFill="false" title="月结算信息" width="768" height="200" rowDbClick="doDbClick">
<odin:gridDataModel >
	   <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aae030" />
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
  <odin:gridDataCol name="akb069" type="float"/>
  <odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
    <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
    <odin:gridColumn  header="复审状态" dataIndex="aae016" codeType="aae016" editor="select" edited="false"  width="60"/>
    <odin:gridColumn  header="定点机构" dataIndex="aae044" width="80"/>
    <odin:gridColumn  header="结算开始日期" dataIndex="aae030" width="70"/>
    <odin:gridColumn  header="结算开始日期" dataIndex="aae031" width="70"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="门诊人次" dataIndex="ekb009" width="80"/>
    <odin:gridColumn  header="住院人次" dataIndex="akb079" width="80"/>  
    <odin:gridColumn  header="门诊个帐支付总额" dataIndex="ekb014" width="80"/>
    <odin:gridColumn  header="住院个帐支付总额" dataIndex="ekb015" width="80"/>
    <odin:gridColumn  header="统筹总额" dataIndex="akb068" width="60"/>
    <odin:gridColumn  header="补充支付总额" dataIndex="ekb001" width="100"/>
    <odin:gridColumn  header="公补支付总额" dataIndex="ekb002" width="80"/>
    <odin:gridColumn  header="单补支付总额" dataIndex="ekb005" width="80"/>
    <odin:gridColumn  header="离休基金支付总额" dataIndex="ekb003" width="80"/>
    <odin:gridColumn  header="二乙基金支付总额" dataIndex="ekb017" width="80"/>
    <odin:gridColumn  header="劳模基金支付总额" dataIndex="ekb004" width="80"/>
    <odin:gridColumn  header="应付总额" dataIndex="akb094" width="80"/>
    <odin:gridColumn  header="拨付比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
    <odin:gridColumn  header="审核扣款总额" dataIndex="akb069" editor="text" width="100"  />
        <odin:gridColumn  header="实付总额" dataIndex="akc264" width="80" isLast="true" />
 </odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]
			    }
</odin:gridJsonData>		
</odin:editgrid> 
</odin:form>

<odin:groupBox title="费用明细信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	   
	     <odin:textEdit property="aae044" label="医疗机构名称" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="aae030" label="结算开始时间" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="aae031" label="结算结束时间" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb009" label="门诊人次" style="color:#FF0000;" readonly="true" size="12"/> 
	   </tr>
	   <tr>
	     
	     <odin:textEdit property="akb079"   label="住院人次" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb014" label="门诊个帐支付总额"   style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb015" label="住院个帐支付总额" style="color:#FF0000;" readonly="true" size="12"/>
	  <odin:textEdit property="akb068" label="统筹总额" style="color:#FF0000;" readonly="true" size="12"/> 
	   </tr>
	   <tr>
	     
	     <odin:textEdit property="ekb002" label="公补支付总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb005" label="单补支付总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb001" label="补充支付总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb003" label="离休基金支付总额" style="color:#FF0000;" readonly="true" size="12"/> 
	   </tr>
	   <tr>
	   
	     <odin:textEdit property="ekb004" label="劳模补助总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb017" label="二乙基金支付总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="akb065" label="总费用"   style="color:#FF0000;" readonly="true" size="12"/>
	   <odin:textEdit property="akb082" label="拨付比例" style="color:#FF0000;" readonly="true" size="12"/>
	   </tr>
	   <tr>
	    
	     <odin:textEdit property="akb090" label="预留金额" style="color:#FF0000;" readonly="true" size="12"/>
	          
	     <odin:textEdit property="akb094" label="应付总额" style="color:#FF0000;" readonly="true" size="12"/>
	      
	     <odin:textEdit property="akb069" label="审核扣款总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="akc264" label="实付总额" style="color:#FF0000;" readonly="true" size="12"/>
	   </tr> 
	   <tr>
	    
	     <odin:hidden property="aaz107" />
	     <odin:hidden property="aae016" />
	     <odin:hidden property="aaz272" />
	   </tr>
	 </table> 
</odin:groupBox>

</td>
</tr>
</table>


</odin:base>
</body>
</html>

