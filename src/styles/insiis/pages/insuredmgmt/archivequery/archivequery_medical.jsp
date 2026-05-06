<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<odin:head/>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
</head>
<script type="text/javascript" src="archivequery_medical.js"></script>
<script type="text/javascript" src="getMedicalAccumulativeInfoStub.js"></script>
<script type="text/javascript" src="getMedicalYearParaStub.js"></script>
<script type="text/javascript" src="getMedicalAccountListInfoStub.js"></script>
<script type="text/javascript" src="getMedicalTreatmentInfoStub.js"></script>
<tags:BasicExcelReadAndExp></tags:BasicExcelReadAndExp>

<body>
<odin:base>
<tags:ShortcutKey/>
<odin:tab id="medical_tab" width="102%" height="450" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员年度医疗累计信息" id="medical_tab1" ></odin:tabItem>
       <odin:tabItem title="人员医保账户明细信息" id="medical_tab2" ></odin:tabItem>
       <odin:tabItem title="人员待遇享受明细" id="medical_tab3" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="medical_tab1" className="medical_tab1">
	  <odin:groupBox title="年度选择">
			<table border="0" id="myform1"  width="50%"  cellpadding="0" cellspacing="0">
			   <tr>
                  <odin:textEdit property="year" label="年度" maxlength="4" onchange="getMedicalAccumulativeInfos()"></odin:textEdit>
                  <odin:hidden property="aac001" value='<%=request.getParameter("aac001") %>'/>
                  <odin:hidden property="tab" value='<%=request.getParameter("tab") %>'/>
				</tr>
			</table>
      </odin:groupBox>
	  <odin:groupBox title="人员年度医疗累计信息">
		    <table border="0" id="myform3" align="center" width="100%"  cellpadding="0" cellspacing="0">		  
			   <tr>
			     <odin:textEdit property="k097"  label="转院不合法次数(次)" size="10"  readonly="true"/>
                 <odin:textEdit property="k098"  label="医保费用累计(元)" size="10" readonly="true"/>
                 <odin:textEdit property="k099"  label="累计缴费月数(月)" size="10" readonly="true"/>                                
			   </tr>
			   <tr>	
		    	 <odin:textEdit property="k100"  label="普通门诊次数(次)" size="10" readonly="true"/> 
			     <odin:textEdit property="k200"  label="住院次数(次)" size="10"  readonly="true"/>	
			     <odin:textEdit property="k305"  label="基本特殊病劳模支付累计(元)" size="10" readonly="true"/>    		     
			   </tr>
			   <tr>
			     <odin:textEdit property="k300"  label="基本特殊病门诊次数(次)" size="10" readonly="true"/> 
                 <odin:textEdit property="k201"  label="住院医保费用累计(元)" size="10" readonly="true"/> 			   
			     <odin:textEdit property="k301"  label="基本特殊病医保费用累计(元)" size="10" readonly="true"/>
			   </tr>
			   <tr>	 
			     <odin:textEdit property="k101"  label="门诊医保费用累计(元)" size="10" readonly="true"/>  
			     <odin:textEdit property="k202"  label="住院起付费用累计(元)" size="10" readonly="true"/> 
			     <odin:textEdit property="k302"  label="基本特殊病自负费用累计(元)" size="10" readonly="true"/>			   
			   </tr>
			   <tr>
			     <odin:textEdit property="k102"  label="门诊专项基金支付累计(元)" size="10" readonly="true"/>
			     <odin:textEdit property="k203"  label="住院自负费用累计(元)" size="10" readonly="true"/> 
			     <odin:textEdit property="k303"  label="基本特殊病统筹支付累计(元)" size="10" readonly="true"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="k400"  label="补充特殊病门诊次数(次)" size="10" readonly="true"/>	
			   	 <odin:textEdit property="k204"  label="统筹支付累计(包括特殊病)(元)" size="10" readonly="true"/>
			   	 <odin:textEdit property="k304"  label="基本特殊病大额支付累计(元)" size="10" readonly="true"/>
			   </tr>  
			   <tr>
			     <odin:textEdit property="k401"  label="补充特殊病医保费用累计(元)" size="10" readonly="true"/>
				 <odin:textEdit property="k205"  label="大额支付累计(包括特殊病)(元)" size="10" readonly="true"/>    
				 <odin:textEdit property="k209"  label="专项基金支付累计(元)" size="10" readonly="true"/>		   
			   </tr>	
			   <tr>
			     <odin:textEdit property="k403"  label="补充特殊病补助支付累计(元)" size="10" readonly="true"/>	  
				 <odin:textEdit property="k206"  label="城镇职工补助支付累计(元)" size="10" readonly="true"/>
				 <odin:textEdit property="k502"  label="历年个帐支付累计(元)" size="10" readonly="true"/>		     		     	   
			   </tr>
			   <tr>  
				 <odin:textEdit property="k404"  label="补充特殊病劳模支付累计(元)" size="10" readonly="true"/>	
			     <odin:textEdit property="k207"  label="公务员补助支付累计(元)" size="10" readonly="true"/> 	
			     <odin:textEdit property="k501"  label="当年个帐支付累计(元)" size="10" readonly="true"/>     	   
			   </tr>
			   <tr>  
			     <odin:textEdit property="k402"  label="补充特殊病自负费用累计(元)" size="10" readonly="true"/>
			     <odin:textEdit property="k208"  label="劳模补助支付累计(元)" size="10" readonly="true"/>			         				     		   
			   </tr>			   			   			   	   
		    </table>
	  </odin:groupBox> 	  	   
   </odin:tabCont>
   <odin:tabCont itemIndex="medical_tab2" className="">
   <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
   <odin:gridSelectColJs name="aaa097" codeType="AAA097" ></odin:gridSelectColJs>
   <odin:groupBox title="年度选择">
			<table border="0" id="myform2"  width="100%"  cellpadding="0" cellspacing="0">              
				   <tr>
				     <odin:textEdit property="aae001" label="年度" maxlength="4" onchange="getMedicalAccountInfos()" ></odin:textEdit>
				     <td>
				        <table align="left">
				           <tr>
				              <odin:dateEdit property="aae036beg" label="经办时间" onchange="changeAae036beg(this)"  size="13"/>
				              <td>----</td>
				              <odin:dateEdit property="aae036end" size="13" onchange="changeAae036end(this)"/>
				           </tr>
				        </table>
				     </td>                 
				     <td align="right"><odin:button text="查询(alt+Q)"  handler="getMedicalAccountInfos"/></td>  
				   </tr>	  		   
			</table>
   </odin:groupBox>
	<odin:toolBar property="myToolBar">
		 <odin:separator />
		 <odin:fill></odin:fill> 
		 <odin:separator />
		 <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>  		  
		 <odin:separator />
		 <odin:buttonForToolBar text="打印明细信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
	</odin:toolBar>   
	<odin:editgrid property="ac59" title="明细信息" topBarId="myToolBar" autoFill="false" width="780" height="290" >
		<odin:gridJsonDataModel >
			<odin:gridDataCol name="aac001" />
		  	<odin:gridDataCol name="aae001"/>
		  	<odin:gridDataCol name="aae140"/>
		  	<odin:gridDataCol name="aaa097"/>
		  	<odin:gridDataCol name="aae036"/>
		  	<odin:gridDataCol name="eke078"/>
		  	<odin:gridDataCol name="aae019"/>
		  	<odin:gridDataCol name="heji"/>
		  	<odin:gridDataCol name="eke011"/>
		  	<odin:gridDataCol name="eke012"/>
		  	<odin:gridDataCol name="eke076"/>
		  	<odin:gridDataCol name="eke077"/>
		  	<odin:gridDataCol name="eac004"/>
		  	<odin:gridDataCol name="eac003"/>
		  	<odin:gridDataCol name="aae011"/>	
		  	<odin:gridDataCol name="aae013" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		    <odin:gridRowNumColumn />
		    <odin:gridColumn  id="yes" header="人员ID" dataIndex="aac001" hidden="true" width="60"/>
			<odin:gridColumn  header="社保年度" dataIndex="aae001" width="80"/>
			<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="100"/>
			<odin:gridColumn  header="账户收支类型" dataIndex="aaa097" editor="select" codeType="AAA097" edited="false" width="100"/>
			<odin:gridColumn  header="经办时间" dataIndex="aae036"  width="120"/>
			<odin:gridColumn  header="历年金额" dataIndex="eke078"  countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
		  	<odin:gridColumn  header="当年金额" dataIndex="aae019"  countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
		  	<odin:gridColumn  header="合计金额" dataIndex="heji"  countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
		  	<odin:gridColumn  header="前账户余额" dataIndex="eke011" hidden="true" width="80"/>
		  	<odin:gridColumn  header="现账户余额" dataIndex="eke012" hidden="true" width="80"/>
		  	<odin:gridColumn  header="前历年帐户金额" dataIndex="eke076" hidden="true"  width="100"/>
		  	<odin:gridColumn  header="现历年帐户余额" dataIndex="eke077" hidden="true" width="100"/>		  	
	  	    <odin:gridColumn  header="计息积数" dataIndex="eac004"  width="60"/>
		  	<odin:gridColumn  header="缴费月数" dataIndex="eac003" width="60"/>
		  	<odin:gridColumn  header="经办人" dataIndex="aae011" width="80"/>
		  	<odin:gridColumn  header="备注" dataIndex="aae013" width="300" isLast="true"/>
		</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			 		data:[]	
				}
			</odin:gridJsonData>
	</odin:editgrid>
   </odin:tabCont>
   <odin:tabCont itemIndex="medical_tab3" className="">	
    <odin:gridSelectColJs name="akc021" codeType="AKC021" ></odin:gridSelectColJs>	
    <odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>	
	<odin:editgrid property="kc51" title="明细信息" topBarId="myToolBar" autoFill="false" width="780" height="360" >
		<odin:gridJsonDataModel >
		  	<odin:gridDataCol name="akc021"/>
		  	<odin:gridDataCol name="aae030"/>
		  	<odin:gridDataCol name="aae031"/>
		  	<odin:gridDataCol name="aae100"/>
		  	<odin:gridDataCol name="aae011"/>
		  	<odin:gridDataCol name="aae036" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		    <odin:gridRowNumColumn />
			<odin:gridColumn  header="医疗人员类别" dataIndex="akc021" editor="select" codeType="AKC021" edited="false" width="140"/>
			<odin:gridColumn  header="开始日期" dataIndex="aae030"  width="100"/>
			<odin:gridColumn  header="终止日期" dataIndex="aae031"  width="100"/>
			<odin:gridColumn  header="当前有效标志" dataIndex="aae100" editor="select" codeType="AKC021" width="100" />
			<odin:gridColumn  header="经办人" dataIndex="aae011" width="80"/>
			<odin:gridColumn  header="经办时间" dataIndex="aae036"  width="140" isLast="true"/>
		</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			 		data:[]	
				}
			</odin:gridJsonData>
	</odin:editgrid>   
   </odin:tabCont>
</odin:tab>
</odin:base>
<script>
	Ext.onReady(function(){
	    getMedicalYearPara(getMedicalYearParaSuccess,getMedicalYearParaFail);
		getMedicalAccumulativeInfos();	
	});
</script>
</body>
</html>

