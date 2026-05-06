<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>交易核对</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="transactionCheck.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
 
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="交易核对"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	

</odin:toolBar>

<br>
<br>

<table width="98%" align="center">                                                                                                                                                                                                                                                         
<tr>                                                                                                                                                                                                                                                                                       
  <td>                                                                                                                                                                                                                                                                                     
  	<div id="test1">                                                                                                                                                                                                                                                                       
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">                                                                                                                                                                                           
		   <tr>    	                                                                                                                                                                                                                                                                           
					                                                                                                                                                                                                                                                                   
		              <odin:dateEdit property="ake010beg" onkeydown="doTab(this)" onblur="doTime(this)" label="对账日期" required="true" size="10"  />                                                                                                                                          
		              <td nowrap>—</td>                                                                                                                                                                                                                                                       
		              <odin:dateEdit property="ake010end" onkeydown="doTab(this)" onblur="doAae031(this)" required="true" size="10" />                                                                                                                                                          
		                  <odin:select property="aae044" hideTrigger="true" displayField="value"   minChars="2" onchange="getInfo"   onblur="oncle(this)"
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="60" label="医疗机构">		   
  		 	     </odin:select>	
  		 	     <td><a href=javascript:openQuery();><font size="2">高级</font></a></td> 
  		 	  		     	                                                                                                                                                                                                                                                                   
		   </tr>  
		   <tr>
		   <odin:select  property="eke048" label="确认标志"  codeType="EKE048" size="10"> </odin:select> 
		    <odin:select property="aab302" label ="就医地" codeType ="AAB301" filter="aaa102 in('330400','330421','330424','330481','330482','330483')" size="10" ></odin:select>                                                                                   
					<td><odin:button text="查询"  handler="query"/>	
				</td></tr>  
			<!-- <tr>
				<odin:textEdit property="aaa123" label=""></odin:textEdit>
				</tr>	 -->	                                                                                                                                                                                                                                                                           
		</table> 
		
	</div>                                                                                                                                                                                                                                                                                   
	<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="核对条件" ></odin:groupBoxNew>                                                                                                                                                                      
	                                                                                                                                                                                                                                                                                         
</td>                                                                                                                                                                                                                                                                                      
</tr>                                                                                                                                                                                                                                                                                      
</table>                                                                                                                                                                                                                                                                                   
                                                                                                                                                                                                                                                                              


<odin:form action="/com/insigma/siis/local/module/medicalmgmt/transactioncheck/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>	 
<odin:hidden property="aaz107"/>	 
<odin:hidden property="aaa123"/> 

<odin:hidden property="filePath"/>	
<odin:tab id="tab" width="98%" height='400' tabchange="beforeTabChange">
   <odin:tabModel>
   	   <odin:tabItem title="对账交易" id="tab1"></odin:tabItem>	
       <odin:tabItem title="平台多余数据" id="tab2"></odin:tabItem>
       <odin:tabItem title="社保多余数据" id="tab3"  isLast="true"></odin:tabItem>
      
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1" >  	
    <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont> 
    
   <odin:tabCont itemIndex="tab2">
     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>
   
    <odin:tabCont itemIndex="tab3">
     <table><tr><td valign="top"><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>
  
</odin:tab>

<odin:hidden property="grid1Data"/>
 <odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true"  handler="expMyExcel1" tooltip="导出EXCEL"></odin:buttonForToolBar>
  </odin:toolBar>	                 
<odin:gridSelectColJs name="aka078" codeType="AKA078" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="ekz015" codeType="EKZ015" ></odin:gridSelectColJs>                                
<odin:gridSelectColJs name="eke008" codeType="EKE008" ></odin:gridSelectColJs>                                
<odin:gridSelectColJs name="eka006" codeType="EKA006" ></odin:gridSelectColJs>                                
<odin:gridWithPagingTool property="grid1" width="760"  pageSize="200" topToolBar="myToolBar1"  url="/common/pageQueryAction.do?method=query"  autoFill="false"   height="360"  isFirstLoadData="true" forceNoScroll="false" applyTo="gridDiv_grid1">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>	  	   
		<odin:gridDataCol name="eke058" /> 
		<odin:gridDataCol name="aab302" /> 
		<odin:gridDataCol name="akb020" /> 
		<odin:gridDataCol name="aka078" /> 
		<odin:gridDataCol name="ekz014" /> 
		<odin:gridDataCol name="ekz015" /> 
		<odin:gridDataCol name="akc264" /> 
		<odin:gridDataCol name="eke060" /> 
		<odin:gridDataCol name="akc253" />  
		<odin:gridDataCol name="akb081" /> 
		<odin:gridDataCol name="ake039" /> 
		<odin:gridDataCol name="ake034" /> 
		<odin:gridDataCol name="ake036" /> 
		<odin:gridDataCol name="ake035" /> 
		<odin:gridDataCol name="ake026" /> 
		<odin:gridDataCol name="ake029" /> 
		<odin:gridDataCol name="eke024" /> 
		<odin:gridDataCol name="ake043" /> 
		<odin:gridDataCol name="ake032" /> 
		<odin:gridDataCol name="elc007" /> 
		<odin:gridDataCol name="akb067" /> 
		<odin:gridDataCol name="eke006" /> 
		<odin:gridDataCol name="eka006" /> 
		<odin:gridDataCol name="eke008" isLast="true"/>      

			</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
	  	    <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" hidden="true" editor="checkbox"  edited="true"/>
		<odin:gridColumn  header="对帐id" dataIndex="eke058" width="100"/>                                                                                                                            
		<odin:gridColumn  header="就医地行政代码" dataIndex="aab302"  hidden="true" width="100" />   
	                                                                 
		<odin:gridColumn  header="定点医疗机构编码" dataIndex="akb020" hidden="true" width="100" />                                                                           
		<odin:gridColumn  header="报销类型" dataIndex="aka078" width="100" codeType="AKA078" editor="select" edited="false"/>                                                                                                                              
		<odin:gridColumn  header="对帐日期" dataIndex="ekz014"  width="100" />                                                                      
		<odin:gridColumn  header="对帐结果" dataIndex="ekz015" codeType="EKZ015" editor="select"  edited="false" width="100"/>                                                                                                                     
		<odin:gridColumn  header="费用总额"    dataIndex="akc264" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="自理费用" dataIndex="eke060" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="自费金额" dataIndex="akc253" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="医保费用"  dataIndex="akb081" hidden="true"  countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="统筹基金支出" dataIndex="ake039" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="当年个人账户支出" dataIndex="ake034" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                                      
		<odin:gridColumn  header="历年个人账户支出" dataIndex="ake036" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                                     
		<odin:gridColumn  header="公务员补助基金支出" dataIndex="ake035" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                                      
		<odin:gridColumn  header="企事业补助基金支出" dataIndex="ake026" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                                      
		<odin:gridColumn  header="大病医疗基金支出" dataIndex="ake029" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                 
		<odin:gridColumn  header="劳模补助支出" dataIndex="eke024" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                 
		<odin:gridColumn  header="离休专项基金" dataIndex="ake043" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                 
		<odin:gridColumn  header="二乙专项基金" dataIndex="ake032" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                 
		<odin:gridColumn  header="民政救助基金支出" dataIndex="eke006" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                                                                

		<odin:gridColumn  header="实际报销费用" dataIndex="elc007" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                 
		<odin:gridColumn  header="个人现金支付" dataIndex="akb067" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                                                                 
		<odin:gridColumn  header="数据类型" dataIndex="eke008"  codeType="EKE008" editor="select"  edited="false"  width="60" />                                                                                                                 
		<odin:gridColumn  header="对帐类型" dataIndex="eka006"  codeType="EKA006" editor="select"  edited="false" width="60" isLast="true"/>                                                                                                                                                                
	</odin:gridColumnModel> 
	<odin:gridJsonData>
	        {data:[]}
	</odin:gridJsonData>		
  </odin:gridWithPagingTool>
	
  <odin:hidden property="grid2Data"/>		
  <odin:toolBar property="myToolBar2">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true"  handler="expMyExcel2" tooltip="导出EXCEL"></odin:buttonForToolBar>
  </odin:toolBar>
		  <odin:gridSelectColJs name="aab302" codeType="AAB301" ></odin:gridSelectColJs>                  
		<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>                  
		<odin:gridSelectColJs name="akc021" codeType="AKC021" ></odin:gridSelectColJs>    		   
		<odin:gridSelectColJs name="eke048" codeType="EKE048" ></odin:gridSelectColJs>    		   
		  <odin:gridWithPagingTool autoFill="true" topToolBar="myToolBar2" property="grid2" pageSize="200" url="/common/pageQueryAction.do?method=query" width="760" height="310"   collapsible="false" isFirstLoadData="false" applyTo="gridDiv_grid2">	
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>	  	   
		  <odin:gridDataCol name="aaz216" />                         
		 <odin:gridDataCol name="aaz107" />                         
		  <odin:gridDataCol name="aaz217" />                        
		  <odin:gridDataCol name="aac001" />                        
		  <odin:gridDataCol name="aae044" />    
		 <odin:gridDataCol name="aab302" />                         
		 <odin:gridDataCol name="aka030" />                         
		 <odin:gridDataCol name="ake010" />                         
		   <odin:gridDataCol name="akc021" />                       
		   <odin:gridDataCol name="akc194" />                       
		   <odin:gridDataCol name="akc264" />                       
		 <odin:gridDataCol name="eke060" />                         
		 <odin:gridDataCol name="akc253" />                         
		 <odin:gridDataCol name="akb081" />                         
		 <odin:gridDataCol name="aka151" />                         
		 <odin:gridDataCol name="eke020" />                         
		 <odin:gridDataCol name="elc007" />                         
		 <odin:gridDataCol name="akb067" />                         
		 <odin:gridDataCol name="ake038" />                         
		 <odin:gridDataCol name="ake034" />                         
		 <odin:gridDataCol name="ake036" />                         
		 <odin:gridDataCol name="ake039" />                         
		 <odin:gridDataCol name="ake029" />                         
		 <odin:gridDataCol name="ake035" />                         
		 <odin:gridDataCol name="ake026" />                         
		 <odin:gridDataCol name="eke024" />                         
		 <odin:gridDataCol name="ake043" />                         
		 <odin:gridDataCol name="ake032" />  
		 <odin:gridDataCol name="eke048" />                         		                        
		 <odin:gridDataCol name="aaz308" />                         
		 <odin:gridDataCol name="eke006" isLast="true" />    
		</odin:gridJsonDataModel>
	  <odin:gridColumnModel>  
	  <odin:gridRowNumColumn />
	    <odin:gridColumn  header="selectall" dataIndex="check"   gridName="grid2"  editor="checkbox"  edited="true" />
		 <odin:gridColumn  header="" dataIndex="aaz308" width="100" hidden="true" />  
		 <odin:gridColumn  header="审核状态" dataIndex="eke048" width="50" codeType="EKE48" editor="select" edited="false" />  		                                                                                                 
	  	<odin:gridColumn  header="交易号" dataIndex="aaz216" width="100"  />       
	   <odin:gridColumn  header="定点医疗名称" dataIndex="aae044"  width="100" />                                                                                              
	    <odin:gridColumn  header="医疗机构ID" dataIndex="aaz107"  hidden="true"/>                                                                                                                        
	    <odin:gridColumn  header="就诊流水号" dataIndex="aaz217" hidden="true" width="100"/>                                                                                                                          
	    <odin:gridColumn  header="人员编码"   dataIndex="aac001"  hidden="true"  width="100"/>                                                                                                                            
	  	<odin:gridColumn  header="就医地行政代码" dataIndex="aab302" width="100" codeType="AAB301" editor="select" edited="false" />                                                                    
	  	<odin:gridColumn  header="结算类型" dataIndex="aka030" width="100"   hidden="true"  codeType="AKA030" editor="select" edited="false"/>                                                                           
	 	<odin:gridColumn  header="就诊结算日期" dataIndex="ake010" width="100"/>                                                                                                                              
	  	<odin:gridColumn  header="医疗人员类别" dataIndex="akc021"  width="100" codeType="AKC021" hidden="true" editor="select" edited="false"/>                                                                      
        <odin:gridColumn  header="结算时间" dataIndex="akc194"  width="100" hidden="true"  />                                                                                                                     
        <odin:gridColumn  header="费用总额" dataIndex="akc264" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="自理费用" dataIndex="eke060" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="自费金额" dataIndex="akc253" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="医保费用" dataIndex="akb081" hidden="true"  countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="起付标准" dataIndex="aka151" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="转院个人自费" dataIndex="eke020" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="合计报销金额" dataIndex="elc007" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="个人现金支付" dataIndex="akb067" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="个人账户支出" dataIndex="ake038"  hidden="true"  countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="当年个人账户支出" dataIndex="ake034" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                              
		<odin:gridColumn  header="历年个人账户支出" dataIndex="ake036" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                              
		<odin:gridColumn  header="统筹基金支出" dataIndex="ake039" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="补充医疗基金支出" dataIndex="ake029" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                              
		<odin:gridColumn  header="公务员补助基金支出" dataIndex="ake035" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                            
		<odin:gridColumn  header="企事业补助基金支出" dataIndex="ake026" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                            
		<odin:gridColumn  header="劳模补助支出" dataIndex="eke024" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="离休专项基金" dataIndex="ake043" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="二乙专项基金" dataIndex="ake032" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
	     <odin:gridColumn  hidden="true" header="民主救助基金" dataIndex="eke006" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"  isLast="true"/>                                  
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {data:[]}
	</odin:gridJsonData>		
  </odin:gridWithPagingTool>


<odin:hidden property="grid3Data"/>
<odin:toolBar property="myToolBar3">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true" handler="expMyExcel3" tooltip="导出EXCEL"></odin:buttonForToolBar>
</odin:toolBar>		
<odin:gridSelectColJs name="aab302" codeType="AAB301" ></odin:gridSelectColJs>                  
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>                  
<odin:gridSelectColJs name="akc021" codeType="AKC021" ></odin:gridSelectColJs>                  
<odin:gridSelectColJs name="eke048" codeType="EKE048" ></odin:gridSelectColJs>    		   

		  <odin:gridWithPagingTool property="grid3" width="760" topToolBar="myToolBar3" pageSize="200" autoFill="false"  url="/common/pageQueryAction.do?method=query"    height="310"   collapsible="false" isFirstLoadData="false" applyTo="gridDiv_grid3">
			<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" /> 
			   <odin:gridDataCol name="aaz216" />                         
		 <odin:gridDataCol name="aaz107" />     
		  <odin:gridDataCol name="aae044" />                     
		  <odin:gridDataCol name="aaz217" />                        
		  <odin:gridDataCol name="aac001" />                        
		 <odin:gridDataCol name="aab302" />                         
		 <odin:gridDataCol name="aka030" />                         
		 <odin:gridDataCol name="ake010" />                         
		   <odin:gridDataCol name="akc021" />                       
		   <odin:gridDataCol name="akc194" />                       
		   <odin:gridDataCol name="akc264" />                       
		 <odin:gridDataCol name="eke060" />                         
		 <odin:gridDataCol name="akc253" />                         
		 <odin:gridDataCol name="akb081" />                         
		 <odin:gridDataCol name="aka151" />                         
		 <odin:gridDataCol name="eke020" />                         
		 <odin:gridDataCol name="elc007" />                         
		 <odin:gridDataCol name="akb067" />                         
		 <odin:gridDataCol name="ake038" />                         
		 <odin:gridDataCol name="ake034" />                         
		 <odin:gridDataCol name="ake036" />                         
		 <odin:gridDataCol name="ake039" />                         
		 <odin:gridDataCol name="ake029" />                         
		 <odin:gridDataCol name="ake035" />                         
		 <odin:gridDataCol name="ake026" />                         
		 <odin:gridDataCol name="eke024" />                         
		 <odin:gridDataCol name="ake043" />                         
		 <odin:gridDataCol name="ake032" />  
		 <odin:gridDataCol name="aaz308" />  
		 <odin:gridDataCol name="eke048" />                                                		                                               
		 <odin:gridDataCol name="eke006" isLast="true"/>    

	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  	 <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid3"  editor="checkbox"  edited="true"/>
		 <odin:gridColumn  header="" dataIndex="aaz308" width="100" hidden="true" />
		 <odin:gridColumn  header="审核状态" dataIndex="eke048" width="50" codeType="EKE48" editor="select" edited="false" />  		                                                                                                 
		<odin:gridColumn  header="交易号" dataIndex="aaz216" width="100"  />                                                                                                  
	    <odin:gridColumn  header="医疗机构ID" dataIndex="aaz107" hidden="true"/> 
	    	<odin:gridColumn  header="定点医疗名称" dataIndex="aae044"  width="100" />                                                                                                                          
	    <odin:gridColumn  header="就诊流水号" dataIndex="aaz217"  hidden="true"  width="100"/>                                                                                                                          
	    <odin:gridColumn  header="人员编码" dataIndex="aac001" hidden="true"  width="100"/>                                                                                                                            
	  	<odin:gridColumn  header="就医地行政代码" dataIndex="aab302" width="100" codeType="AAB301" editor="select" edited="false" />                                                                    
	  	<odin:gridColumn  header="结算类型" hidden="true"  dataIndex="aka030" width="100" codeType="AKA030" editor="select" edited="false"/>                                                                           
	 	<odin:gridColumn  header="就诊结算日期" dataIndex="ake010" width="100"/>                                                                                                                              
	  	<odin:gridColumn  header="医疗人员类别" hidden="true"  dataIndex="akc021"  width="100" codeType="AKC021" editor="select" edited="false"/>                                                                      
        <odin:gridColumn  header="结算时间" dataIndex="akc194" hidden="true"  width="100"/>                                                                                                                     
        <odin:gridColumn  header="费用总额" dataIndex="akc264" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="自理费用" dataIndex="eke060" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="自费金额" dataIndex="akc253" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="医保费用" dataIndex="akb081" hidden="true"  countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="起付标准" dataIndex="aka151" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                      
		<odin:gridColumn  header="转院个人自费" dataIndex="eke020" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="合计报销金额" dataIndex="elc007" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="个人现金支付" dataIndex="akb067" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="个人账户支出" dataIndex="ake038" hidden="true"  countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="当年个人账户支出" dataIndex="ake034" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                              
		<odin:gridColumn  header="历年个人账户支出" dataIndex="ake036" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                              
		<odin:gridColumn  header="统筹基金支出" dataIndex="ake039" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="补充医疗基金支出" dataIndex="ake029" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                              
		<odin:gridColumn  header="公务员补助基金支出" dataIndex="ake035" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                            
		<odin:gridColumn  header="企事业补助基金支出" dataIndex="ake026" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                            
		<odin:gridColumn  header="劳模补助支出" dataIndex="eke024" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="离休专项基金" dataIndex="ake043" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
		<odin:gridColumn  header="二乙专项基金" dataIndex="ake032" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" />                                                                  
	     <odin:gridColumn    header="民主救助基金" dataIndex="eke006" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" isLast="true" />                                  
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {data:[]}
	</odin:gridJsonData>		
  </odin:gridWithPagingTool>
   
  </odin:form>	
 <!-- 
	<div id="test3">
		<table border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
		    <odin:textEdit property="yykfze" label="医院卡付总额" style="color:#FF0000;" readonly="true"/>
		    <odin:textEdit property="ybkfze" label="医保卡付总额" style="color:#FF0000;" readonly="true"/>
		    <odin:textEdit property="ce" label="差额" style="color:#FF0000;" readonly="true"/>	    		   
		</table>	     
	</div>
	<odin:groupBoxNew contentEl="test3" property="mygroupBox3" collapsible="true" title="统计金额" ></odin:groupBoxNew>  
 --> 
 
 <script type="text/javascript">

Ext.onReady(function(){
	    var date =SysParam.sysdate	;
	     document.all.ake010beg.value=date.format('Y-m-d')	; 
	     document.all.ake010end.value=date.format('Y-m-d')	; 
	     document.all.flag.value=1;
	});






</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

