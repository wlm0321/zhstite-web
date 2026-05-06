<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>特药特检登记</title>
<odin:head/>
</head>  
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">     
	<odin:fill/>
		<odin:buttonForToolBar  text="审核通过(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>
	  
	<odin:separator />
	
	<odin:buttonForToolBar  text="审核不通过(<U>S</U>)" handler="doStop"  iconCls="iconToolBarBtnRemove" />
	
 	 
 
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br></br>
 

<script type="text/javascript" src="EspecialListReg2.js"></script>  
    
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			      <odin:select property="aae044" hideTrigger="true" displayField="value"   minChars="2" onchange="getInfo" 
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="21" label="定点机构">		   
  		 	     </odin:select>	
  		 	    
  		 	     <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
			  
				 <td colspan="2">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="aae030bg" label="入院时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae030ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
			     </td>
			     <td>
			     <tags:BasicPeopleInfoSimple  inputWidth="120"/>
			 	 <td colspan="2" align="right"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
			
			   </tr>
			   <tr>
 
			     
			   </tr>
               <odin:hidden property="aaz107" />
                 <odin:hidden property="ake006" />
               <odin:hidden property="aaz216" />
               <odin:hidden property="aac003" />
               <odin:hidden property="aae135" />
			   <odin:hidden property="akb020"/> 
			   <odin:hidden property="aaz217" />
			   <odin:hidden property="ake010" />		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grihd1" autoFill="false" title="在院就诊信息" url="/common/pageQueryAction.do?method=query"  
                         pageSize="20" width="768" height="250" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" /> 
  <odin:gridDataCol name="akc021" />
   <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="akb020"/>
   <odin:gridDataCol name="aae044"/>
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="ake023" />
  <odin:gridDataCol name="ake024" />
  <odin:gridDataCol name="ekc004" />
  <odin:gridDataCol name="eke130"/>
  <odin:gridDataCol name="ake020" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
  <odin:gridColumn  header="就诊结算日期"  dataIndex="ake010" hidden="true"/>
  <odin:gridColumn  header="就诊事件ID"  dataIndex="aaz217" hidden="true"/>
  <odin:gridColumn  header="结算事件ID"  dataIndex="aaz216"  hidden="true" />
   <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  <odin:gridColumn  id="yes5" header="社保编号"  dataIndex="eac001" width="90"/>
   <odin:gridColumn  header="险种类型"  dataIndex="eae020" editor="select"  width="80"/>
  <odin:gridColumn  header="待遇类别"  codeType="akc021" editor="select" edited="false"  dataIndex="akc021" width="100"/>
  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="100"/>
  <odin:gridColumn  header="入院时间"  dataIndex="eke130" width="80"/>
  <odin:gridColumn  header="住院号" dataIndex="akc190" width="80"/>
  <odin:gridColumn  header="在院科室"  dataIndex="ake023" width="80"/>
  <odin:gridColumn  header="病案号"  dataIndex="ekz024" width="80"/>
  <odin:gridColumn  header="诊断疾病" dataIndex="ekc004" width="80"/>
 
  <odin:gridColumn  header="床位号"  dataIndex="ake020" width="80" isLast="true"/>  
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
 
	 
	   
	   <odin:tabCont itemIndex="tab1" className="tab">
	     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
	   </odin:tabCont>
	   
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especiallistreg/DoSaveAction.do?method=doSave" method="post">
	   <odin:hidden property="flag" />
 
 	 <odin:gridSelectColJs name="ake003" codeType="ake003"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aka075" codeType="aka075"></odin:gridSelectColJs>
		<odin:editgrid property="grid2"  title="目录信息"    bbarId="pagetoolbar"      width="768" height="210" applyTo="gridDiv_grid1" autoFill="false"  pageSize="50" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	     <odin:gridDataCol name="check"/>
     <odin:gridDataCol name="aac001" />
      <odin:gridDataCol name="shzt" />
      <odin:gridDataCol name="ake003" />

      <odin:gridDataCol name="eke130" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz267" />
	   <odin:gridDataCol name="aaz213" />
      <odin:gridDataCol name="aaz107" />
      <odin:gridDataCol name="ake006" />
	  <odin:gridDataCol name="ake005" />
	  <odin:gridDataCol name="ake002" />
	  <odin:gridDataCol name="ake001" />
	  <odin:gridDataCol name="akc226" type="float" />
	  <odin:gridDataCol name="eke097" />
	  <odin:gridDataCol name="aka057" type="float"/>
	  
	   <odin:gridDataCol name="aka068" />
	    <odin:gridDataCol name="aka067" />
	   <odin:gridDataCol name="aka070" />
	   <odin:gridDataCol name="aka074" />
	   <odin:gridDataCol name="eke022" />
	  
	   <odin:gridDataCol name="eke066" />
	      <odin:gridDataCol name="aae019" />
	  
	  <odin:gridDataCol name="akc030" />
      <odin:gridDataCol name="aaz217" />
	  <odin:gridDataCol name="eke072" />
	   <odin:gridDataCol name="ekc004" />
	  <odin:gridDataCol name="akc193" />	 
	  <odin:gridDataCol name="aae127" isLast="true" />

		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
	    <odin:gridRowNumColumn />
		<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid2" editor="checkbox"  edited="true"/>
		 <odin:gridColumn  header="审核状态" dataIndex="shzt" edited="false"   width="60"  />
        <odin:gridColumn  header="目录类别" dataIndex="ake003" edited="false"  codeType="ake003" editor="select" width="60"  />
        <odin:gridColumn  header="中心编码" dataIndex="ake001" width="100"/>
        <odin:gridColumn  header="中心名称" dataIndex="ake002" width="140"/> 
       
         <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true" width="100"/>
         <odin:gridColumn  header="aaz217" dataIndex="aaz217" edited="number"  hidden="true"   width="100"/>
        <odin:gridColumn  header="人员id" dataIndex="aac001" width="100" hidden="true"/>
       <odin:gridColumn  header="医院编码" dataIndex="ake005" width="100"/>
        <odin:gridColumn  header="医院名称" dataIndex="ake006" width="150"/> 
         <odin:gridColumn  header="申请医院" dataIndex="aae044" width="100"/>
          <odin:gridColumn  header="剂型" dataIndex="aka070" hidden="true" width="70"/>
          <odin:gridColumn  header="规格" dataIndex="aka074"  width="70"/>
          <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
	     
	    <odin:gridColumn  header="数量" dataIndex="akc226"  editor="number"   width="70"/>
	    <odin:gridColumn  header="核准数量" dataIndex="eke097"  width="70"/>
	    
	      <odin:gridColumn  header="单价" dataIndex="aka068"  width="70"/>
	      <odin:gridColumn  header="金额" dataIndex="aae019"  width="70"/>
	     
	    
	   
	      
	     <odin:gridColumn  header="审批后自付比例" dataIndex="aka057" editor="number"  edited="false"   width="100"/>
	     <odin:gridColumn  header="自付金额" dataIndex="eke022"  width="70"/>
	     
	    <odin:gridColumn  header="核准数量" dataIndex="aaz107" hidden="true"  width="70"/>
	    <odin:gridColumn  header="aaz267" hidden="true"  dataIndex="aaz267" width="100"/>
	  
	    <odin:gridColumn  header="申请原因" dataIndex="akc030" editor="text"  hidden="true"  edited="true"  width="100"/>
	    <odin:gridColumn  header="主治医生" dataIndex="eke072" hidden="true" editor="text" edited="true"  width="100"/>
	    <odin:gridColumn  header="就诊疾病" dataIndex="ekc004" hidden="true"  width="100"/>
	    <odin:gridColumn  header="疾病编码" dataIndex="akc193" hidden="true"  width="100"/>  
	    <odin:gridColumn  header="申请日期" dataIndex="aae127"  hidden="true"  isLast="true" width="100"/>
		 
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{   
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:editgrid> 
</odin:form>
	 <script>
	Ext.onReady(function(){		
	 var date=SysParam.sysdate;
	// date.setDate(date.getDate()-30);
	document.all.aae030bg.value=SysParam.sysdate.format('Y-m'+'-01');	
	
	 document.all.aaz107.value=33040032002;
		 setTimeout(Ext.getCmp('grid2').hide(),100);
	});
	
	 
</script>	
		 


 </odin:base> 
</body>
</html>
<tags:SysParam/>

