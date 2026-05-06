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
<title>年结算明细</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
 <script type="text/javascript" src="allocateYearlyListStub.js"></script>
<odin:gridSelectColJs name="aka028" codeType="aka028"/>
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:hidden property="aae044" />
<odin:grid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" width="885" height="380">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="yearstate" />
  <odin:gridDataCol name="aaz272" />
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
  <odin:gridDataCol name="akb094" type="float"/>
  <odin:gridDataCol name="akb082" type="float"/>
  <odin:gridDataCol name="akb090" type="float"/>
  <odin:gridDataCol name="ekb011" type="float"/>
  <odin:gridDataCol name="akb069" type="float"/>
  <odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
   	<odin:gridColumn  header="年结算状态" dataIndex="yearstate" edited="false" width="80"/>
   	<odin:gridColumn  header="月结算ID" dataIndex="aaz272" edited="false" hidden="true" width="80"/>
  	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false"  width="60"/>
  	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="80"/>
    <odin:gridColumn  header="月结算经办开始日期" dataIndex="aae030" width="70"/>
    <odin:gridColumn  header="月结算经办结束日期" dataIndex="aae031" width="70"/>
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
    <odin:gridColumn  header="预留比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
    <odin:gridColumn  header="调整金额" dataIndex="ekb011" hidden="true" width="80"/>
    <odin:gridColumn  header="审核扣款总额" dataIndex="akb069" editor="text" hidden="true" width="100" />
    <odin:gridColumn  header="实付总额" dataIndex="akc264" width="80" />
   	<odin:gridColumn  header="月结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
<script>
	var obj = window.dialogArguments;
	
	Ext.onReady(function(){
		document.all.aae044.value=obj.aae044;
		allocateYearlyList(obj,succ,null);
	});
	function succ(response){
		var grid1Store=Ext.getCmp("grid1").store;
		var grid1Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			grid1Data[i]=new Ext.data.Record({});
			if( (response.data[i]).ekz002>0){
				grid1Data[i].data.yearstate='已结算';
			}
			else{
				grid1Data[i].data.yearstate='未结算';
			}
			grid1Data[i].data.aaz272=(response.data[i]).aaz272;//预留比例
			grid1Data[i].data.akb082=(response.data[i]).akb082;//预留比例
			grid1Data[i].data.ekb010=(response.data[i]).ekb010;
			if((response.data[i]).aka018 == ""){
				grid1Data[i].data.aka018 = "0";
			}else{
				grid1Data[i].data.aka018=(response.data[i]).aka018;
			}	
			grid1Data[i].data.aka028=(response.data[i]).aka028;//结算类型
		    grid1Data[i].data.aae044=document.all.aae044.value;
			grid1Data[i].data.aaz107=(response.data[i]).aaz107;
			grid1Data[i].data.aae030=(response.data[i]).aae030;
			grid1Data[i].data.aae031=(response.data[i]).aae031;
			grid1Data[i].data.akb065=(response.data[i]).akb065;
			grid1Data[i].data.ekb009=(response.data[i]).ekb009;//门诊人数
			grid1Data[i].data.ekb006=(response.data[i]).ekb006;
			grid1Data[i].data.akb068=(response.data[i]).akb068;
			grid1Data[i].data.ekb012=(response.data[i]).ekb012;
			grid1Data[i].data.ekb013=(response.data[i]).ekb013;
			grid1Data[i].data.akb090=(response.data[i]).akb090;
			grid1Data[i].data.ekb001=(response.data[i]).ekb001;
			grid1Data[i].data.ekb002=(response.data[i]).ekb002;
			grid1Data[i].data.ekb005=(response.data[i]).ekb005;
			grid1Data[i].data.ekb004=(response.data[i]).ekb004;
			grid1Data[i].data.ekb003=(response.data[i]).ekb003;
			grid1Data[i].data.akb079=(response.data[i]).akb079;
			grid1Data[i].data.ekb014=(response.data[i]).ekb014;
			grid1Data[i].data.ekb015=(response.data[i]).ekb015;
			grid1Data[i].data.akb094=(response.data[i]).akb094-(response.data[i]).ekb011-((response.data[i]).akb069+(response.data[i]).ekb020)+(response.data[i]).ekb027-(response.data[i]).ekb028+(response.data[i]).ekb029;
			grid1Data[i].data.akb069=(response.data[i]).akb069;
			grid1Data[i].data.ekb017=(response.data[i]).ekb017;
			grid1Data[i].data.akc264=(response.data[i]).akc264;
			grid1Data[i].data.eae020=(response.data[i]).eae020;
		} 		
		grid1Store.removeAll();
		grid1Store.add(grid1Data);
	}
</script>

</odin:base>
</body>
</html>
 

