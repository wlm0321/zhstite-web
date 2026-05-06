<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="PersonArchiveQuery.js"></script>
<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
<script type="text/javascript" src="getPersonnelBasicInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
<script type="text/javascript" src="getMedicalYearParaStub.js"></script>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
<script type="text/javascript" src="getMedicalInsureKeyAndValueStub.js"></script>
<script type="text/javascript" src="getMedicalAccountByAccountStateStub.js"></script>
<script type="text/javascript" src="getMedicalAccountInfoStub.js"></script>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<script type="text/javascript" src="getReceiveCardInfoStub.js"></script>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<form name="clearForm">
<odin:tab id="tab" width="100%" height="590" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="缴费信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="养老账户" id="tab5"></odin:tabItem>
       <odin:tabItem title="城保账户" id="tab6" ></odin:tabItem>
       <odin:tabItem title="农保账户" id="tab6_2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab1">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>		       
				 <odin:select property="aac019"  label="特殊工种"  codeType="AAC019" readonly="true"  />
				 <odin:select property="eac076" label="特殊人员类别"  codeType="EAC076"  readonly="true"   />
				 <odin:textEdit property="eac065" label="特殊工种月数" maxlength="2" readonly="true" />
			   </tr>	
			   <tr>
			     <odin:select property="aac013"  label="用工性质" codeType="AAC013" readonly="true" />
				 <odin:select property="aaa152"  label="军转级别" codeType="AAA152" readonly="true" />
				 <odin:textEdit property="aac022" label="军龄" />
			   </tr>
			   <tr>

				 <odin:select property="aaa154"  label="荣誉级别" codeType="AAA154" readonly="true" />
				 <odin:textEdit property="aaa054"  label="荣誉时间"  readonly="true"/>
				 <odin:select property="eac075"  label="公务员标记" codeType="EAC075"  readonly="true" />
			   </tr>
			   <tr>
                 <odin:select property="eac077" label="二乙"   codeType="EAC077"  readonly="true"/>
				 <odin:select property="eac078" label="建国前老工人" codeType="EAC078"   readonly="true" /> 
                 <odin:select property="aaa179" label="从业状态"   codeType="AAA179"  readonly="true"/>
			   </tr>
			   <tr>
                 <odin:textEdit property="eac114" label="照片编码"   readonly="true"/>
                 <odin:select property="eac113" label="享受财政补贴标志"   codeType="EAC113"  readonly="true"/>
                 <odin:dateEdit property="aic162" label="退休时间" readonly="true" /> 
			   </tr>			   			   			   		      		   
			</table>
		</div>
		<div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="aac012" label="个人身份"   codeType="AAC012" readonly="true" />  
				 <odin:select property="aac020" label="行政职务"  codeType="AAC020" readonly="true" />
				 <odin:textEdit property="aac010" label="户口所在地"  readonly="true"/>
			   </tr>
			   <tr>
			     <odin:select property="aac011" label="文化程度" readonly="true" codeType="AAC011" /> 
			     <odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true" />  
				 <odin:select property="aac015" label="工人技术等级" codeType="AAC015" readonly="true" /> 
			   </tr>		   
			   <tr>
			     <odin:textEdit property="aae005" label="联系电话" readonly="true"/>
			     <odin:textEdit property="eac101" label="手机" readonly="true"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="aae006" label="联系地址" size="" colspan="6" readonly="true"/>
			   </tr>
			   <tr>
			     <odin:textarea property="aae013" label="备注" readonly="true" rows="2" colspan="6" />
			   </tr>
			</table>
		</div>
		<div id="choose">
	        <table align="center">
	           <tr>   
	              <td><input type="checkbox" name="currentInsure" checked='checked' onclick="changeCurrentInsure()"/><font size="2">当前参保缴费情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>    
	              <td><input type="checkbox" name="currentAndHistoryInsure" onclick="changeCurrentAndHistoryInsure()"/><font size="2">参保险种(含多次中断)信息&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="retireInsure" onclick="changeRetireInsure()"/><font size="2"/>退休险种情况&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</font></td>
	              <td><input type="checkbox" name="allInsure"  onclick="changeAllInsure()"/><font size="2">全部(包括终止)</font></td>
	           </tr>
	        </table>			
		</div>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="人员特殊属性信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="choose" property="mygroupBox3" title="险种查询选择信息" collapsible="true"></odin:groupBoxNew>
		
        <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab3" className="">
		<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140s" label="险种"  size="13"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae003beg" label="应缴年月" format="Ym"  size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="aae003end" size="10" format="Ym"/>
			              <odin:hidden property="aac001" />
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aae078" editor="true" codeType="AAE078" label="到帐标志"  size="13"></odin:select>   
			     <td><odin:button text="查询(alt+Q)"  handler="getInsureCollectInfos"/></td>              
			   </tr> 	  		   
			</table>
		</odin:groupBox>      
      <table><tr><td><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab5" className="">
      <table><tr><td><div id="gridDiv_grid5"></div></td></tr></table>
      <table><tr><td><div id="gridDiv_grid5_2"></div></td></tr></table>
   </odin:tabCont>    
   <odin:tabCont itemIndex="tab6" className="">
	<odin:groupBox title="账户信息(选择险种编码查看人员城保不同险种的账户信息)">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140city" label="险种编码" required="true" codeType="AAE140" filter="aaa102 in ('20','22','23')" size="10" onchange="getCityMedicalInsure"/>   
			     <odin:textEdit property="akc087" label="历年账户结余金额"  readonly="true" size="13"/> 
			     <odin:textEdit property="ekc001" label="当前账户结余金额"  readonly="true" size="13"/>  
			     <odin:textEdit property="medicalMoney" label="账户总金额"  readonly="true" size="13"/>          
			   </tr> 
			   <tr>		        
			     <odin:select property="aae100" label="有效标志"  codeType="AAE100"  readonly="true" size="10"/>   
			     <odin:select property="eac054" label="医保卡状态"  codeType="EAC054"  readonly="true" size="10"/> 
			     <odin:select property="akc021" label="医疗人员类别"  codeType="AKC021"  readonly="true" size="10"/>  
			     <odin:textEdit property="eac005" label="累计计息积数"  readonly="true" size="13"/>        
			   </tr> 	   	  		   
			</table>
			<table>
			   <tr>
			     <td width="19%" align="center"><font size="2">社保卡状态：<label id="societystate" ></label></font></td>
			     <td width="19%" align="center"><font size="2">社保卡号：<label id="societycard" ></label></font></td>
			     <td width="19%" align="center"><font size="2">领卡人：<label id="receiveperson" ></label></font></td>	
			     <td width="19%" align="center"><font size="2">领卡时间：<label id="receivetime" ></label></font></td>				     		   
			     <td width="24%" align="right">
			       <font size="2" color="red">&nbsp;&nbsp;&nbsp;城保总账户金额:</font><label id="citymoney" ></label>
			     </td>
			   </tr>
			</table>
	  </odin:groupBox> 
      <iframe frameborder='0' id="iframe" width='100%' height='450'></iframe>
   </odin:tabCont>   
   <odin:tabCont itemIndex="tab6_2" className="">
	<odin:groupBox title="账户信息(选择险种编码查看人员农保不同险种的账户信息)">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140country" label="险种编码" required="true" codeType="AAE140" filter="aaa102 in ('25','26')" size="10" onchange="getCountryMedicalInsure"/>   
			     <odin:textEdit property="akc087country" label="历年账户结余金额"  readonly="true" size="13"/> 
			     <odin:textEdit property="ekc001country" label="当前账户结余金额"  readonly="true" size="13"/>  
			     <odin:textEdit property="medicalMoneycountry" label="账户总金额"  readonly="true" size="13"/>          
			   </tr> 
			   <tr>		        
			     <odin:select property="aae100country" label="有效标志"  codeType="AAE100" readonly="true" size="10"/>   
			     <odin:select property="eac054country" label="医保卡状态"  codeType="EAC054"  readonly="true" size="10"/> 
			     <odin:select property="akc021country" label="医疗人员类别"  codeType="AKC021"  readonly="true" size="10"/>  
			     <odin:textEdit property="eac005country" label="累计计息积数"  readonly="true" size="13"/>        
			   </tr> 	   	  		   
			</table>
			<table>
			   <tr>
			     <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			     &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
			     <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			     &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
			     <td align="right">
			       <font size="2" color="red">&nbsp;&nbsp;农保总账户金额:</font><label id="countrymoney" ></label>
			     </td>
			   </tr>
			</table>			
	  </odin:groupBox> 
      <iframe frameborder='0' id="iframe2" width='100%' height='450'></iframe>
   </odin:tabCont>    
</odin:tab>	

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac050" codeType="AAC050" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae160" codeType="AAE160" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac040" codeType="EAC040" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>

<odin:editgrid property="grid1" applyTo="gridDiv_grid1"  width="784" height="184"   autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="aaz159"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac070"/>
	  <odin:gridDataCol name="aac008"/> 
	  <odin:gridDataCol name="aac031"/>	  
	  <odin:gridDataCol name="aac033" /> 
	  <odin:gridDataCol name="aae030" />  
	  <odin:gridDataCol name="aae041" /> 
	  <odin:gridDataCol name="aae042" />
	  <odin:gridDataCol name="aae031" />  
	  <odin:gridDataCol name="eac114" />
	  <odin:gridDataCol name="aae036" />
	  <odin:gridDataCol name="aae180"/>
	  <odin:gridDataCol name="aaz289"/> 
	  <odin:gridDataCol name="aab033"/>
	  <odin:gridDataCol name="aae200"/>
	  <odin:gridDataCol name="aae003"/>
	  <odin:gridDataCol name="aac013"/>
	  <odin:gridDataCol name="eac066"/>
	  <odin:gridDataCol name="aae044" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
      <odin:gridColumn  header="参保关系ID" width="80" dataIndex="aaz159" edited="false"/>
	  <odin:gridColumn  id="yes" header="险种" width="60" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	  <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="false"/>
	  <odin:gridColumn  header="本次参保时间"  width="80" dataIndex="aae030"  edited="false"/>
	  <odin:gridColumn  header="参保开始年月"  width="80" dataIndex="aae041" edited="false"/>
	  <odin:gridColumn  header="参保终止年月"  width="80" dataIndex="aae042" edited="false"/>
	  <odin:gridColumn  header="缴费终止日期"  width="80" dataIndex="aae031" edited="false"/>
	  <odin:gridColumn  header="工伤参保日期"  width="120" dataIndex="eac114" edited="false"/>
	  <odin:gridColumn  header="经办日期"  width="120" dataIndex="aae036" edited="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aae180" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033" codeType="AAB033" editor="select" edited="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aae200" />
	  <odin:gridColumn  header="最近缴费年月" width="80" dataIndex="aae003" />
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select"/>
	  <odin:gridColumn  header="参保单位" width="200" dataIndex="aae044"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>
  <odin:buttonForToolBar text="打印应征信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:editgrid  property="grid3" topBarId="myToolBar" applyTo="gridDiv_grid3" counting="true" grouping="true" groupCol="year"  autoFill="false"  width="783" height="456" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aae044"/>  	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae180"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="70"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60"/>
		<odin:gridColumn  header="费款所属期" dataIndex="aae002" edited="false" width="90"/>
		<odin:gridColumn  header="单位名称" dataIndex="aae044" width="120" edited="false"/>
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="AAE078" edited="false"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aae180" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	  	<odin:gridColumn  header="财政应拨款划账户金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="140"/>	  	
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="AAA115" editor="select" edited="false"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="120" codeType="EAC002" editor="select" edited="false"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>


<odin:editgrid property="grid4" applyTo="gridDiv_grid5" title="养老保险在职职工个人年度帐户" autoFill="false"  width="786" height="346">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa119" />
  <odin:gridDataCol name="aae001" />   
  <odin:gridDataCol name="lastYearMoney"/>
  <odin:gridDataCol name="lastYearPersonMoney"/>  
  <odin:gridDataCol name="lastYearAccrual"/>  
  <odin:gridDataCol name="lastYearPersonAccrual"/>
  <odin:gridDataCol name="payBase"/>
  <odin:gridDataCol name="payMonths"/>
  <odin:gridDataCol name="thisYearMoney"/>
  <odin:gridDataCol name="thisYearPersonMoney"/>
  <odin:gridDataCol name="thisYearAccrual"/>  
  <odin:gridDataCol name="thisYearPersonAccrual"/>  
  <odin:gridDataCol name="laterYearMoney"/>
  <odin:gridDataCol name="laterYearPersonMoney" />   
  <odin:gridDataCol name="eia001"/> 
  <odin:gridDataCol name="eac038" />  
  <odin:gridDataCol name="eic209" />  
  <odin:gridDataCol name="eic208" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="账户类型" width="110" codeType="AAA119" editor="select" edited="false" dataIndex="aaa119" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="上年末累计储存额" width="120" dataIndex="lastYearMoney" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" width="150" dataIndex="lastYearAccrual" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual" />
  <odin:gridColumn  header="本年缴费基数" width="100" dataIndex="payBase" />
  <odin:gridColumn  header="本年缴费月数" width="100" dataIndex="payMonths" />
  <odin:gridColumn  header="本年本金" width="80" dataIndex="thisYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney"/>
  <odin:gridColumn  header="本年利息" width="80" dataIndex="thisYearAccrual"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual"/> 
  <odin:gridColumn  header="年末累计储存额" width="120" dataIndex="laterYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="laterYearPersonMoney"/>
  <odin:gridColumn  header="记账利率" width="80" dataIndex="eia001"/> 
  <odin:gridColumn  header="结息截至年月" width="90" dataIndex="eac038"/>
  <odin:gridColumn  header="缴费备注" width="220" dataIndex="eic209"/>
  <odin:gridColumn  header="基数备注" width="220" dataIndex="eic208" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="grid5" applyTo="gridDiv_grid5_2" title="养老保险个人实时账户" autoFill="false"  width="786" height="150">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae240" />
  <odin:gridDataCol name="eac047" />
  <odin:gridDataCol name="aae238" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aae206" />
  <odin:gridDataCol name="aae237" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="账户金额" width="100" dataIndex="aae240" />
  <odin:gridColumn  header="累计缴费月数" width="100" dataIndex="eac047" />
  <odin:gridColumn  header="本金" width="100" dataIndex="aae238" />
  <odin:gridColumn  header="当前有效标志" width="80" dataIndex="aae100" codeType="AAE100" editor="select" edited="false"/>
  <odin:gridColumn  header="账户建立年月" width="80" dataIndex="aae206" />
  <odin:gridColumn  header="账户终结日期" width="100" dataIndex="aae237" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</form>
</odin:base>
<script>
	Ext.onReady(function(){
	    Ext.getCmp('mygroupBox2').show();
	    Ext.getCmp('mygroupBox1').collapse();
		getMedicalYearPara(getMedicalYearParaSuccess,getMedicalYearParaFail);	
	});
</script>
</body>
</html>
<tags:SysCalControl/>

