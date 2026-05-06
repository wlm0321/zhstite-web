<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>补充医疗分割计算</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="SupplementaryMedCompute.js"></script>
<script type="text/javascript" src="computeStub.js"></script>
</odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询" handler="doQuery" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="计算" handler="doCompute" iconCls="iconToolBarBtnSave" isLast="true" />	
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/supplementarymedcompute/SaveAuditAction.do?method=saveAudit" method="post">
<odin:hidden property="flag" />
<odin:groupBox title="输入查询条件">
	<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>  
			<odin:hidden property="aaz107" />
			<odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" onblur="oncle(this)"
     	 			url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
     	 			editor="true" tpl="odin.showSelCodeFtl" size="32" label="定点机构"/>
		 	<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
			<td colspan="3">
				<table id="div1" style="display:block" >
					<tr>			       
						<odin:dateEdit property="ake010bg" label="结算时间" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
		              	<td nowrap>—</td>
		              	<odin:dateEdit property="ake010ed" onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
		           	</tr>			
				</table>
			</td>
			<tags:BasicPeopleInfoSimple  inputWidth="130" />
			<odin:hidden property="aae036bg" />
			<odin:hidden property="aae036ed" />
		</tr>
	   	<tr>
	   		<odin:select property="aka018" label="结算状态" codeType="AKA018" filter="aaa102!='1'" editor="false" size="18" value="0" />
			<odin:select property="ywlx" label="业务类型" editor="true" data="['0','全部'],['1','门诊'],['2','住院'],['3','门诊规定病'],['4','家庭病床']" value="0" editor="false" size="12" />
			<odin:select property="eae020" label="&nbsp;险种" data="['0','全部'],['20','统帐二'],['24','统帐一'],['27','老办法'],['29','单统'],['31','离休'],['22','统账'],['33','统账(离休)'],['42','基保'],['43','基保(离休)']" value="0" editor="false" size="12"  />
			<odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" editor="false" filter="aaa102!='4'" size="8" value="2"/>
	   	</tr>
</table> 
</odin:groupBox>

<odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo" isLast="true" ></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridSelectColJs name="aka018" codeType="AKA018"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="AKA077"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false" title="补充医疗结算信息" topBarId="myToolBar1"
			url="/common/pageQueryAction.do?method=query" sm="row" bbarId="pagetoolbar"
            pageSize="200" width="768" height="320" >
	<odin:gridJsonDataModel>
  	<odin:gridDataCol name="eke035" />
  	<odin:gridDataCol name="aaz217" />
  	<odin:gridDataCol name="aaz216" />
   	<odin:gridDataCol name="aae283" />
   	<odin:gridDataCol name="aka018" />
   	<odin:gridDataCol name="aka077" />
  	<odin:gridDataCol name="aac001" /> 
  	<odin:gridDataCol name="aac003" /> 
  	<odin:gridDataCol name="eac001" />
  	<odin:gridDataCol name="aaz107" /> 
  	<odin:gridDataCol name="aae044" /> 
   	<odin:gridDataCol name="aka130" /> 
  	<odin:gridDataCol name="ake010" />
  	<odin:gridDataCol name="eke130" />
   	<odin:gridDataCol name="eke131" />
   	<odin:gridDataCol name="aae036" />
   	<odin:gridDataCol name="akc264" /> 
   	<odin:gridDataCol name="akb067" /> 
   	<odin:gridDataCol name="ekb066" /> 
   	<odin:gridDataCol name="ekb065" /> 
   	<odin:gridDataCol name="ake029" />
   	<odin:gridDataCol name="eke027" />
   	<odin:gridDataCol name="eke036" />
   	<odin:gridDataCol name="eke037" />
  	<odin:gridDataCol name="ake034" />
  	<odin:gridDataCol name="ake036" />
  	<odin:gridDataCol name="ake039" />
  	<odin:gridDataCol name="ake035" />
  	<odin:gridDataCol name="ake026" />
  	<odin:gridDataCol name="ake032" />
  	<odin:gridDataCol name="eke024" />
	<odin:gridDataCol name="ake043" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
  	<odin:gridColumn  header="补充计算事件ID" dataIndex="eke035" hidden="true" />
  	<odin:gridColumn  header="就诊事件ID" dataIndex="aaz217" hidden="true" />
  	<odin:gridColumn  header="结算事件ID" dataIndex="aaz216" hidden="true" />
  	<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" />
 	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="AKA018" editor="select" edited="false"  width="60" />
 	<odin:gridColumn  header="退费标志" dataIndex="aka077" codeType="AKA077" editor="select" edited="false"  width="60" />
  	<odin:gridColumn  header="人员ID" dataIndex="aac001" width="50" hidden="true" />
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" />
  	<odin:gridColumn  header="社保编号" dataIndex="eac001" edited="true" editor="text" width="80" />
  	<odin:gridColumn  header="医院编号" dataIndex="aaz107" hidden="true"  />
  	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="120" />
   	<odin:gridColumn  header="报销类型" dataIndex="aka130" codeType="aka130" editor="select" edited="false" width="60" />
    <odin:gridColumn  header="结算时间" dataIndex="ake010" width="75" />
   	<odin:gridColumn  header="开始时间" dataIndex="eke130" width="75" />
    <odin:gridColumn  header="结束时间" dataIndex="eke131" width="75" />
    <odin:gridColumn  header="经办时间" dataIndex="aae036" width="75" />
    <odin:gridColumn  header="总费用" dataIndex="akc264" width="90" />
    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
    <odin:gridColumn  header="自费现金" dataIndex="ekb066" width="70" />
    <odin:gridColumn  header="自负现金" dataIndex="ekb065" width="70" />
    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="90" />
    <odin:gridColumn  header="补充医疗限额" dataIndex="eke027" width="90" />
    <odin:gridColumn  header="补充支付1" dataIndex="eke036" width="70" />
    <odin:gridColumn  header="补充支付2" dataIndex="eke037" width="70" />
    <odin:gridColumn  header="当年账户" dataIndex="ake034" width="70" />
    <odin:gridColumn  header="历年账户" dataIndex="ake036" width="70" />
    <odin:gridColumn  header="统筹基金" dataIndex="ake039" width="90" />
    <odin:gridColumn  header="公务员补助" dataIndex="ake035" width="70" />
    <odin:gridColumn  header="单位补助" dataIndex="ake026" width="70" />
    <odin:gridColumn  header="二乙基金" dataIndex="ake032" width="70" />
    <odin:gridColumn  header="劳模补助" dataIndex="eke024" width="70" />
    <odin:gridColumn  header="离休基金" dataIndex="ake043" width="70" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>
</odin:editgrid>

</odin:form>
<script>
	Ext.onReady(function(){
		var date=SysParam.sysdate;
		var year=date.getYear();
		var month=date.getMonth();
		var day=date.getDate();
		var lastdate=new Date();
		lastdate.setTime(date.getTime()-1000*60*60*24*day);
		year = (month==0)?year-1:year;
		month = (month==0)?12:month;
		month = month<10 ? '0'+month:month;
		document.all.ake010bg.value=year+'-'+month+'-'+'01';
		document.all.ake010ed.value=lastdate.format('Y-m-d');
	});
</script>
</body>
</html>
<tags:SysParam />

