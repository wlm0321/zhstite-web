<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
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
<script type="text/javascript" src="MatermonthSettlement.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="生成月结算数据(<U>C</U>)"  handler="onSave" iconCls="iconToolBarBtnCompute"/>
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
     <odin:dateEdit property="aae030" label="月结算开始日期" size="20" required="true" onkeydown="doTab(this)" onblur="doTime(this)" />
     <odin:dateEdit property="aae031" label="月结算结束日期" size="20"  required="true" onkeydown="doTab(this)" onblur="doAae031(this)" />		
	 <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	 <odin:hidden property="aaz107" />
	 <odin:hidden property="akb020" />       
   </tr>
   <tr>	
    <odin:select property="aka028" label="结算类型"  value="0" codeType="aka028"   size="20" />  
     <td width="40">
   	 <td width="40">
 
 <td width="20">
	 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/matermonthsettlement/SaveAction.do?method=save" method="post">
<odin:hidden property="grid1Data" />
<odin:hidden property="flag" />
<odin:gridSelectColJs name="aka028" codeType="aka028"/>
<odin:hidden property="eae020" />
<odin:gridSelectColJs name="aka018" codeType="aka018"/>

<odin:grid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" width="778" height="380">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aka018" />
  <odin:gridDataCol name="aka028" />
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
  <odin:gridDataCol name="ekb018" type="float"/>  
  <odin:gridDataCol name="ekb019" type="float"/>  
  <odin:gridDataCol name="akb094" type="float"/>
  <odin:gridDataCol name="akb082" type="float"/>
  <odin:gridDataCol name="akb090" type="float"/>
  <odin:gridDataCol name="ekb011" type="float"/>
  <odin:gridDataCol name="akb069" type="float"/>
  <odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="定点机构" dataIndex="aae044" width="80"/>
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
    <odin:gridColumn  header="拨付比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
     <odin:gridColumn  header="调整金额" dataIndex="ekb011" width="80"/>
    <odin:gridColumn  header="审核扣款总额" dataIndex="akb069" editor="text" width="100"  />
        <odin:gridColumn  header="实付总额" dataIndex="akc264" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
</odin:form>
	<script>
Ext.onReady(function(){	
		document.all.aae030.value=SysParam.sysdate.format('Y-m-d');
		var date=SysParam.sysdate;
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		document.all.aae031.value=date.getFullYear()+"-"+mm+"-"+dd;	
	 
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

