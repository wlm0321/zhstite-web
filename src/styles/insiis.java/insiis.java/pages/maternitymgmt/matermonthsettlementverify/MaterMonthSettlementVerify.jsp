<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算审核</title>
<odin:head />
</head>

<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MaterMonthSettlementVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar"  applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar    text="审核通过(<U>S</U>)"    handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)"  handler="saveNoPass" iconCls="iconToolBarBtnSave"/>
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
	     <odin:dateEdit property="aae0311" label="月结算结束日期" size="20"  onkeydown="doTab(this)" onblur="doAae031(this)" />		
		 <odin:select property="aae0441" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>	
		     <odin:hidden property="aaz1071" />
		 	 <odin:hidden property="akc2641" />
	   </tr>
	   <tr>	
	   	 <odin:select property="aka0281" label="结算类型"    codeType="aka028"      size="20" />  
       <odin:select property="aka0181" codeType="aka018" label="月结算状态"  filter="aaa102 in (1,2,3)"  size="20"/> 			    					
          <td width="40"></td>
		 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	   </tr>
	</table>
</odin:groupBox>  
<odin:gridSelectColJs name="aka028" codeType="aka028"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aka018" codeType="aka018"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz002" codeType="eaz002"></odin:gridSelectColJs>
<odin:grid property="grid1" autoFill="false" title="月结算信息" width="768" height="200" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  
  <odin:gridDataCol name="aka018" />
  <odin:gridDataCol name="aka028" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="eaz002" />
  <odin:gridDataCol name="aae016" />
  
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
  <odin:gridDataCol name="ekb018" type="float"/>
  <odin:gridDataCol name="ekb019" type="float"/>
  <odin:gridDataCol name="akb094" type="float"/>
  <odin:gridDataCol name="akb082" type="float"/>
  <odin:gridDataCol name="akb090" type="float"/>
  <odin:gridDataCol name="akb069" type="float"/>
  <odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
   
  <odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="定点机构" dataIndex="aae044" width="80"/>
    <odin:gridColumn  header=" " dataIndex="eaz002" hidden="true" width="70"/>
      <odin:gridColumn  header=" " dataIndex="aae016" hidden="true" width="70"/>
    <odin:gridColumn  header="结算开始日期" dataIndex="aae030" width="70"/>
    <odin:gridColumn  header="结算开始日期" dataIndex="aae031" width="70"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="门诊人次" dataIndex="ekb009" width="80"/>
    <odin:gridColumn  header="住院人次" dataIndex="akb079" width="80"/>  
    <odin:gridColumn  hidden="true" header="门诊个帐支付总额" dataIndex="ekb014" width="80"/>
    <odin:gridColumn  hidden="true" header="住院个帐支付总额" dataIndex="ekb015" width="80"/>
    <odin:gridColumn  hidden="true" header="统筹总额" dataIndex="akb068" width="60"/>
    <odin:gridColumn  hidden="true" header="补充支付总额" dataIndex="ekb001" width="100"/>
    <odin:gridColumn  hidden="true" header="公补支付总额" dataIndex="ekb002" width="80"/> 
    <odin:gridColumn  hidden="true" header="单补支付总额" dataIndex="ekb005" width="80"/>
    <odin:gridColumn  hidden="true" header="离休基金支付总额" dataIndex="ekb003" width="80"/>
    <odin:gridColumn  hidden="true" header="二乙基金支付总额" dataIndex="ekb017" width="80"/>
    <odin:gridColumn  hidden="true" header="劳模基金支付总额" dataIndex="ekb004" width="80"/>
    <odin:gridColumn  hidden="true" header="工伤基金支付总额" dataIndex="ekb018" width="80"/>
    <odin:gridColumn  header="生育基金支付总额" dataIndex="ekb019" width="80"/>
    <odin:gridColumn  header="应付总额" dataIndex="akb094" width="80"/>
    <odin:gridColumn  header="预留比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
    <odin:gridColumn  header="审核扣款总额" dataIndex="akb069" editor="text" width="100"  />
        <odin:gridColumn  header="实付总额" dataIndex="akc264" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/matermonthsettlementverify/SaveAction.do?method=save" method="post">
<odin:groupBox title="费用明细信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:hidden property="ekb014" />
	   <odin:hidden property="ekb015" />
	   <odin:hidden property="akb068" />
	   <odin:hidden property="ekb002" />
	   <odin:hidden property="ekb005" />
	   <odin:hidden property="ekb001" />
	   <odin:hidden property="ekb003" />
	   <odin:hidden property="ekb004" />
	   <odin:hidden property="ekb017" />
	   <odin:hidden property="ekb003" />
	   <odin:hidden property="ekb018" />
	   <tr>
	     <odin:textEdit property="aae044" label="医疗机构名称" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="aae030" label="结算开始时间" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="aae031" label="结算结束时间" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb009" label="门诊人次" style="color:#FF0000;" readonly="true" size="12"/> 
	   </tr>
	   <tr>
	     <odin:textEdit property="akb079"   label="住院人次" style="color:#FF0000;" readonly="true" size="12"/>
<!-- 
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
	     
	     <odin:textEdit property="ekb018" label="工伤基金支付总额" style="color:#FF0000;" readonly="true" size="12" />
	   -->
	     <odin:textEdit property="ekb019" label="生育基金支付总额" style="color:#FF0000;" readonly="true" size="12" />
	     <odin:textEdit property="akb065" label="总费用"   style="color:#FF0000;" readonly="true" size="12"/>
	   <odin:textEdit property="akb082" label="拨付比例" style="color:#FF0000;" readonly="true" size="12"/>
	   </tr>
	   <tr>
	     <odin:textEdit property="akb094" label="应付总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="akb090" label="预留金额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="akb069" label="审核扣款总额" style="color:#FF0000;" readonly="true" size="12"/>
	     <odin:textEdit property="ekb011" label="调整金额" style="color:#FF0000;" onchange="ekb011change(this)" size="12"/>
	   </tr> 
	    <odin:textEdit property="akc264" label="实付总额" style="color:#FF0000;" readonly="true" size="12"/>
	   <tr>   
	     <odin:hidden property="aaz107" />
	     <odin:hidden property="aaz272" />
	     <odin:hidden property="eka024" />
	     <odin:hidden property="eaz002" />
	     <odin:hidden property="flag"/>
	   </tr>
	 </table> 
</odin:groupBox>
</odin:form>
</td>
</tr>
</table>
</odin:base>

</body>
</html>

