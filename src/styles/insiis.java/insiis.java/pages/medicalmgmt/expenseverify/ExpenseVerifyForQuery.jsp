<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>月结算费用审核查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script>
	var obj = window.dialogArguments;	
	function doInitWin(){
		document.all.aaz107.value = obj.aaz107;
		document.all.aae030.value = obj.aae030;
		document.all.aae031.value = obj.aae031; 
		document.all.eka024.value = obj.eka024; 
		onQuery();
	}
	
	function onQuery(){
		var querySQL="select 'false' \"check\",a.aaz217,a.aaz216,a.aaz208,a.aac001,a.aac003,a.akb081,a.ake034,a.ake039,c.aae030,c.aae031,b.aae044,a.aaz107,a.ake021,a.ake023,a.ekc004,a.akc021,a.ake035,a.ake029,nvl(a.eke024,0),a.ake043 from Kc24 a, Kb01 b,Kc29 c ";
		querySQL=querySQL+" where a.aaz107 = b.aaz107 and a.aka030 = '2' and a.aaz217=c.aaz217 and a.ekz025='1' "; 
		querySQL=querySQL+" and a.akb081 "+document.all.akb081.value;
		querySQL=querySQL+" and a.aaz107="+document.all.aaz107.value;
		querySQL=querySQL+" and a.ake010>="+document.all.aae030.value;
		querySQL=querySQL+" and a.ake010<="+document.all.aae031.value;
		if(document.all.eka024.value == "2"){
			querySQL=querySQL+" and a.eae020 in('25','26')";
		}
		if(document.all.eka024.value == "1"){
			querySQL=querySQL+" and a.eae020 = '20'";	
		}
		if(document.all.aka078.value == "1"){
			querySQL=querySQL+" and a.aka078 = '1'";
		}
		if(document.all.aka078.value == "2"){
			querySQL=querySQL+" and a.aka078 = '2'";	
		}
		querySQL=querySQL+" order by a.akb081 desc"
		odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});	
	}
</script>

<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
	 <table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>     
  		 	 <odin:select property="aka078" label="报销类型" codeType="aka078" size="20" /> 
  		 	 <odin:textEdit property="akb081" label="总金额(如'>=30000')" value = '>=0' size="20"  />	   
             <td colspan="1"><odin:button text="查询(<U>S</U>)" handler ="onQuery" /></td> 
        </tr>	
  		<odin:hidden property="aaz107"/> 
  		<odin:hidden property="aae030"/> 
  		<odin:hidden property="aae031"/> 
  		<odin:hidden property="eka024"/> 
	</table>
	</odin:groupBox>
  </td>
</tr>	
</table>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/expenseverify/SaveAction.do?method=save" method="post"> 
<odin:hidden property="flag"/>
<odin:hidden property="grid1Data" />	
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>  
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs> 
<odin:gridSelectColJs name="aka078" codeType="aka078"></odin:gridSelectColJs> 
<odin:gridWithPagingTool property="grid1" autoFill="false" title="结算信息" url="/common/pageQueryAction.do?method=query"  pageSize="100"  height="450" width="768" >
<odin:gridJsonDataModel id="aaz216" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="akc021" />
  <odin:gridDataCol name="aka078" /> 
  <odin:gridDataCol name="      " /> 
  <odin:gridDataCol name="akb081" type="float"/>
  <odin:gridDataCol name="ekb009"      />
  <odin:gridDataCol name="akb079"      />
  <odin:gridDataCol name="ekb014" type="float"/>
  <odin:gridDataCol name="ekb015" type="float"/>
  <odin:gridDataCol name="akb068" type="float"/>
  <odin:gridDataCol name="ekb001" type="float"/>
  <odin:gridDataCol name="ekb002"/>
  <odin:gridDataCol name="ekb005"/>
  <odin:gridDataCol name="ekb003" />
  <odin:gridDataCol name="ekb017" />
  <odin:gridDataCol name="ekb004" isLast="true"   />

</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />	
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox" width="25" edited="true"/>

  <odin:gridColumn  header="结算流水号"  dataIndex="aaz216" width="80"/>
  <odin:gridColumn  header="费用明细流水号"  dataIndex="aaz217" hidden="true"/>
  <odin:gridColumn  header="险种"  dataIndex="eae020"  editor="select" edited="false" width="60"/>
  <odin:gridColumn  header="人员待遇类别" codeType="akc021" editor="select" edited="false" dataIndex="akc021" width="80"/>
  <odin:gridColumn  header="业务类型" codeType="aka078" editor="select" edited="false" dataIndex="aka078" width="80"/>
    <odin:gridColumn  header="单位性质" dataIndex=" " width="80"/>
  <odin:gridColumn  header="总费用" dataIndex="akb081" width="80"/>
  <odin:gridColumn  header="门诊人次" dataIndex="ekb009" width="80"/>
  <odin:gridColumn  header="住院人次" dataIndex="akb079" width="80"/>
  <odin:gridColumn  header="门诊个帐支付总额" dataIndex="ekb014" width="80"/>
    <odin:gridColumn  header="住院个帐支付总额" dataIndex="ekb015" width="80"/>
    <odin:gridColumn  header="统筹支付总额" dataIndex="akb068" width="60"/>
    <odin:gridColumn  header="补充支付总额" dataIndex="ekb001" width="100"/>
    <odin:gridColumn  header="公补支付总额" dataIndex="ekb002" width="80"/>
    <odin:gridColumn  header="单补支付总额" dataIndex="ekb005" width="80"/>
    <odin:gridColumn  header="离休基金支付总额" dataIndex="ekb003" width="80"/>
    <odin:gridColumn  header="二乙基金支付总额" dataIndex="ekb017" width="80"/>
    <odin:gridColumn  header="劳模基金支付总额" dataIndex="ekb004" isLast="true"  width="80"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:form>
<script>   
	Ext.onReady(function(){
		doInitWin();
	});
</script>
</odin:base>
</body>
</html>

