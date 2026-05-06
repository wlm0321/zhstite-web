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
<script type="text/javascript" src="medsettlement.js"></script>
<script type="text/javascript" src="settlementFKStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
 
	<odin:buttonForToolBar  text="结算数据拨付(<U>C</U>)"  handler="doChange"  />
	<odin:separator />
	<odin:buttonForToolBar  text="结算数据拨付反馈(<U>X</U>)"  handler="doChange1"  />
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
   <td colspan="3">       
    <table>
    <tr>
       <odin:dateEdit property="aae030" label="月结算日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
     <odin:dateEdit property="aae031" label="-" size="20"      onkeydown="doTab(this)" onblur="doAae031(this)" />		
	</tr>
	</table>
  
	 </td>   
	 
	      <odin:dateEdit property="ake056" label="结算日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
	  <odin:textEdit property="aaz272" label="月结算流水号"   size="14"></odin:textEdit>  
	 
	 			 	 
  		 	 
	
 
	 <tr>
  <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="47" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>  
   	 <odin:select property="ead102" label="审核状态"   codeType="EAZ002"  filter=" aaa102 in ('0','1')"  size="20" />    
  
  <td  align="right" colspan="5"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
 	 <odin:hidden property="aaz107" />
 </tr>  
</table>
</odin:groupBox> 
<odin:form  styleId="thisForm"  action="/com/insigma/siis/local/module/medicalmgmt/medsettlement/SaveAction.do?method=save" method="post">
<odin:hidden property="grid1Data" />
<odin:gridSelectColJs name="ead102" codeType="EAZ002"></odin:gridSelectColJs>

<odin:grid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" width="778"   url="/common/pageQueryAction.do?method=query" isFirstLoadData="true" forceNoScroll="false" autoFill="false" height="380">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>         
   <odin:gridDataCol name="aaf001" />                 
 <odin:gridDataCol name="aaz272" />                    
 <odin:gridDataCol name="aae044" />                        
 <odin:gridDataCol name="aaz107" />                      
 <odin:gridDataCol name="aae030" />                    
 <odin:gridDataCol name="aae031" />                    
 <odin:gridDataCol name="ake056" />                    
 <odin:gridDataCol name="aaf003" type="float"/>        
 <odin:gridDataCol name="aaf004" type="float"/>        
 <odin:gridDataCol name="aaf005" type="float"/>        
 <odin:gridDataCol name="aaf006" type="float"/>        
 <odin:gridDataCol name="aaf007" type="float"/>  
  <odin:gridDataCol name="ead102"  />       
 <odin:gridDataCol name="aaf008" type="float"  isLast="true"  />        


 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
    <odin:gridColumn  header="月结算流水号"   dataIndex="aaz272"  edited="false"  width="60"/>
  <odin:gridColumn  header="月结算状态"      dataIndex="ead102"   codeType="EAZ002"  editor="select"  width="160"/>
  
    <odin:gridColumn  header="定点机构"      dataIndex="aae044" width="160"/>
    <odin:gridColumn  header="定点机构"      dataIndex="aaz107" hidden="true" width="160"/>
    <odin:gridColumn  header="月结算开始日期" dataIndex="aae030" width="90"/>
    <odin:gridColumn  header="月结算结束日期" dataIndex="aae031" width="90"/>
    <odin:gridColumn  header="结算日期"      dataIndex="ake056" width="90"/>
    <odin:gridColumn  header="平湖费用"      dataIndex="aaf003" width="90"/>
    <odin:gridColumn  header="桐乡费用"      dataIndex="aaf004" width="90"/>
    <odin:gridColumn  header="海宁费用"      dataIndex="aaf005" width="90"/>
    <odin:gridColumn  header="嘉善费用"      dataIndex="aaf006" width="90"/>
    <odin:gridColumn  header="海盐费用"      dataIndex="aaf007" width="90"/>
    <odin:gridColumn  header="应付合计"      dataIndex="aaf008" width="90"/>
     <odin:gridColumn  header="aaf001"      dataIndex="aaf001" hidden="true" width="160"/>
  
 
   
     <odin:gridColumn  header="备注" dataIndex="aae013" width="120" hidden="true" isLast="true"/>
 
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
</odin:form>

</odin:base>
</body>
</html>

