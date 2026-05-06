<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>非常规中心录入</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="unconPersonInput.js"></script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存非常规信息"  handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>

<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
	 <table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:textEdit property="aaz216" label="结算号" size="24"/>
		    <td colspan="2">
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake010bg" label="结算日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
		           </tr>			
		        </table>
			 </td>
		     <odin:select property="aae044" hideTrigger="true" displayField="value" required="true" minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
		</tr>
		<tr>     
  		 	 <odin:textEdit property="aac003" label="姓名"   size="20" />   
             <td colspan="1"><odin:button text="查询(<U>S</U>)" handler ="onQuery" /></td> 
        </tr>	
        <odin:hidden property="aaz107"/> 
  		<odin:hidden property="akb020"/> 
	</table>
	</odin:groupBox>
  </td>
</tr>	
</table>

<odin:window id="window" width="750" height="350" title="费用明细" src="/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp"></odin:window>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/unconpersoninput/DoSaveAction.do?method=doSave" method="post"> 
<odin:hidden property="grid1Data" />	  
<odin:gridWithPagingTool property="grid1" autoFill="false" title="结算信息" url="/common/pageQueryAction.do?method=query"  pageSize="100"  height="400" width="768" rowDbClick="doDbClick">
<odin:gridJsonDataModel id="aaz216" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="aaz208" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003" /> 
  <odin:gridDataCol name="akb081" type="float"/>
  <odin:gridDataCol name="ake034" type="float"/>
  <odin:gridDataCol name="ake039" type="float"/>
  <odin:gridDataCol name="aae030"/>
  <odin:gridDataCol name="aae031"/>
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="ake021" />
  <odin:gridDataCol name="ake023" />
  <odin:gridDataCol name="ekc004"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />	
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox" width="25" edited="true"/>
  <odin:gridColumn  header="就诊事件ID"  dataIndex="aaz217" hidden="true"/>
  <odin:gridColumn  header="结算号"  dataIndex="aaz216" width="80"/>
  <odin:gridColumn  header="人员医疗保险待遇支付台账ID"  dataIndex="aaz208" hidden="true"/>
  <odin:gridColumn  header="社保编号"  dataIndex="aac001" width="60"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="费用总额" dataIndex="akb081" width="80"/>
  <odin:gridColumn  header="卡付金额" dataIndex="ake034" width="80"/>
  <odin:gridColumn  header="统筹支付" dataIndex="ake039" width="80"/>
  <odin:gridColumn  header="入院日期"  dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="出院日期"  dataIndex="aae031" width="80"/>
  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="100"/>
  <odin:gridColumn  header="就诊医院ID"  dataIndex="aaz107" hidden="true"/>
  <odin:gridColumn  header="诊断医生"  dataIndex="ake021" width="80"/>
  <odin:gridColumn  header="在院科室"  dataIndex="ake023" width="80"/>
  <odin:gridColumn header="诊断疾病"  dataIndex="ekc004" width="80" isLast="true"/>  
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:form>

</odin:base>
</body>
</html>

