<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保人员综合查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/medinfoquery/MedInfoQuery.js"></script>
<script type="text/javascript" src="getBasicInfoStub.js"></script>
<script type="text/javascript" src="getTotalExpenseStub.js"></script>
</head>
<body>
<odin:base>
<table width="98%" algin="center">
<tr><td>
	<odin:groupBox title="医保人员基础信息">	
		<table border="0" cellpadding="0" cellspacing="0" align="center" width="100%" >
		<odin:tabLayOut/>
			<tr>
				<odin:textIconEdit property="eac001" label="社保编码" size="12" onchange="javascript:getMedInfo();"></odin:textIconEdit>
				<odin:textEdit property="aac003" label="姓名" readonly="true" size="12"></odin:textEdit>
				<odin:textEdit property="aac004" label="性别" readonly="true" size="12"/>
				<odin:textEdit property="aab004" label="单位名称" readonly="true" size="30"></odin:textEdit>			
			</tr>
			<tr>
				<odin:textEdit property="akc021" label="医保人员类别" readonly="true" size="12"/>
				<odin:textEdit property="aac006" label="出生日期" readonly="true" size="12"/>
				<odin:textEdit property="aab050" label="参保日期" readonly="true" size="12"/>
				<odin:textEdit property="aac002" label="身份证号码" readonly="true" size="30"/>
			</tr>
			<tr>
			   <odin:textEdit property="aaa154" label="荣誉类别" readonly="true" size="12"/>
			   <odin:textEdit property="akc087" label="当年帐户余额" readonly="true" size="12" ></odin:textEdit>
			   <odin:textEdit property="ekc001" label="历年帐户余额" readonly="true" size="12"></odin:textEdit>
			   <odin:textEdit property="eke012" label="现账户余额" readonly="true" size="12"></odin:textEdit>
			</tr>
		</table>
	</odin:groupBox>
</td></tr>
</table>
<odin:tab id="tab" width="98%" height='300'>
   <odin:tabModel>
       <odin:tabItem title="年度累计信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="登记信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="待遇控制信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="报销信息" id="tab4" isLast="true"></odin:tabItem>
   </odin:tabModel>
  <odin:tabCont itemIndex="tab1" >
  	
        <odin:groupBox title="门诊累计信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="ekc006" label="门诊医保费用" size="12"/> 
			     <odin:textEdit property="ekc012"  label="门诊自付累计" size="12"/>
			     <odin:textEdit property="ekc013"  label="门诊卡付累计" size="12"/>
			     <odin:textEdit property="ekc143" label="门诊次数" size="12"/>
			   </tr>
			 </table> 
		</odin:groupBox>
		<odin:groupBox title="住院累计信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="akc291" label="住院医保费用" size="12"/> 
			     <odin:textEdit property="EKC148"  label="住院起付累计" size="12"/>
			     <odin:textEdit property="akc228" label="住院自付累计" size="12"/>
			     <odin:textEdit property="akb062" label="住院次数" size="12"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="akb068"  label="统筹支付累计" size="12"/>
			     <odin:textEdit property="TSBZZF" label="大病支付累计" size="12"/>
			     <odin:textEdit property="bz" label="补助支付累计" size="12"/>
			     <odin:textEdit property="lm" label="劳模支付累计" size="12"/> 
			   </tr>
			   
		</table> 
		</odin:groupBox>
		<odin:groupBox title="特殊病累计信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="EKC009" label="医保费用" size="12"/> 
			     <odin:textEdit property="akb068"  label="统筹支付累计" size="12"/>
			     <odin:textEdit property="E2" label="大病支付累计" size="12"/>
			     <odin:textEdit property="T3" label="特殊病次数" size="12"/>
			   </tr>		   
		</table> 
		</odin:groupBox>	 
   </odin:tabCont> 
    
   <odin:tabCont itemIndex="tab2">
     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab3">
     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab4" >
   	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr>
     			<odin:textEdit property="Aae002" label="医保年度" size="15" />   
	 			<td>
			        <table>
			           <tr>			       
			              <odin:textEdit property="AAE002B" label="交易时间" size="10" />
			              <td nowrap>--</td>
			              <odin:textEdit property="AAE002E" size="10"/>
			           </tr>
			        </table>
			     </td>
	 			<odin:select property="Akb023"  data="['1','门诊报销'],['2','住院报销'],['3','基本特殊病报销'],['4','补充特殊病报销']"  label="业务类型" size="13"></odin:select>	
	 			<td  width="50"></td>
				<td align="left"><odin:button text="查询" handler ="doSave" /></td>
				<td  width="40"></td>
   			</tr>
		</table>
	</odin:groupBox> 
		<table><tr><td valign="top"><div id="gridDiv_grid3"></div></td></tr></table>       
   </odin:tabCont>      
</odin:tab>
<br>	
<table border="0" id="myform" align="center" width="780"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"><odin:button text="操作日志" handler ="doSave"/></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="读卡" handler ="doSave" /></td>
   </tr>
</table>  
		
	  <odin:grid property="grid2" title="登记信息" width="780" height="150" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="LSH1" />
		  <odin:gridDataCol name="EKC030" />
		  <odin:gridDataCol name="AAE036" /> 
		  <odin:gridDataCol name="AA02" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="流水号" dataIndex="ead150" width="100"/>
		  <odin:gridColumn  header="登记类型" dataIndex="aaa084" width="100"/>
		  <odin:gridColumn  header="登记日期" dataIndex="aae220" width="100"/>
		  <odin:gridColumn  header="登记信息" dataIndex="aac135" isLast="true" width="200"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['',,,,'']
		</odin:griddata>		
	  </odin:grid>
	  
	  <odin:grid property="grid3" autoFill="false" forceNoScroll="false" title="待遇控制信息" width="780" height="150" applyTo="gridDiv_grid2">
		<odin:gridDataModel>
		  <odin:gridDataCol name="LSH2"/>
		  <odin:gridDataCol name="LX"/>
		  <odin:gridDataCol name="KSSJ"/> 
		  <odin:gridDataCol name="JSSJ"/>
		  <odin:gridDataCol name="ZT" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="流水号" dataIndex="ead150" width="100"/>
		  <odin:gridColumn  header="待遇类别" dataIndex="eae003" width="100"/>
		  <odin:gridColumn  header="开始时间" dataIndex="aae210" width="100"/>
		  <odin:gridColumn  header="结束时间" dataIndex="aic301" width="100"/>
		  <odin:gridColumn  header="待遇享受状态" dataIndex="eac070" isLast="true" width="200"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['',,,,'']
		</odin:griddata>		
	  </odin:grid>
	  
	  <odin:grid property="grid4" autoFill="false" title="待遇控制信息" width="780" height="150" applyTo="gridDiv_grid3">
		<odin:gridDataModel>
		  <odin:gridDataCol name="EKD057"/>
		  <odin:gridDataCol name="EKD001"/>
		  <odin:gridDataCol name="AKB021"/> 
		  <odin:gridDataCol name="EKE043"/>
		  <odin:gridDataCol name="AKA130"/>
		  <odin:gridDataCol name="AKC192"/>
		  <odin:gridDataCol name="AKC194"/> 
		  <odin:gridDataCol name="AKA121"/>
		  <odin:gridDataCol name="EKC053"/>
		  <odin:gridDataCol name="EKC109" type="float" />
		  <odin:gridDataCol name="AKC228" type="float" />
          <odin:gridDataCol name="EKC058" type="float" /> 
          <odin:gridDataCol name="EKC060" type="float" /> 
          <odin:gridDataCol name="EKC054" type="float" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="交易号" dataIndex="EKD057" width="60"/>
		  <odin:gridColumn  header="交易时间" dataIndex="EKD001" width="60"/>
		  <odin:gridColumn  header="医疗机构" dataIndex="aaz269" width="60"/>
		  <odin:gridColumn  header="交易类型" dataIndex="EKE043" width="60"/>
		  <odin:gridColumn  header="业务类型" dataIndex="AKA130" width="60"/>
		  <odin:gridColumn  header="入院日期" dataIndex="elc002" width="60"/>
		  <odin:gridColumn  header="出院时间" dataIndex="elc003" width="60"/>
		  <odin:gridColumn  header="疾病名称" dataIndex="aka121" width="60"/>
		  <odin:gridColumn  header="总费用" dataIndex="aae198" width="60"/>
		  <odin:gridColumn  header="自费金额" dataIndex="ake051" width="60"/>
		  <odin:gridColumn  header="自理费用"  dataIndex="EKC109" width="60"/>
		  <odin:gridColumn  header="医保费用"  dataIndex="EKC058" width="60"/>
          <odin:gridColumn  header="个人自负"  dataIndex="EKC060" width="60"/>
          <odin:gridColumn  header="报销金额" dataIndex="elc007" isLast="true" width="60"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['','','','','','','','',,,,,,]
		</odin:griddata>		
	  </odin:grid>

</odin:base>
</body>
</html>

