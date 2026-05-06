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
<script type="text/javascript" src=getAccountSumStub.js></script>
<script type="text/javascript" src=getAae140KeyAndValueStub.js></script>
<script type="text/javascript" src="getPersonArchiveQueryStub.js"></script>
<script type="text/javascript" src=getAaa005Stub.js></script>
<script type="text/javascript" src=getAc02Ac20InfoStub.js></script>
<script type="text/javascript" src="getIca5InfoStub.js"></script>
<script type="text/javascript" src="getInsureCollectInfonosStub.js"></script>
<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
<script type="text/javascript" src="getOldAgeAccountInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelBasicInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
<script type="text/javascript" src="jfarchivequery.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<form name="clearForm">
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="操作日志" id="tab2"></odin:tabItem>
       <odin:tabItem title="参保信息" id="tab9"></odin:tabItem>
       <odin:tabItem title="缴费信息" id="tab3"></odin:tabItem>
        <odin:tabItem title="医保账户明细" id="tab4" ></odin:tabItem>
       <odin:tabItem title="养老账户" id="tab5" isLast="true"></odin:tabItem>
   </odin:tabModel>
    
   
   <odin:tabCont itemIndex="tab1" className="tab1">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <div id="basicinfo">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:hidden property="aac001" />
					<odin:textEdit property="aae135" label="证件号码" maxlength="18" readonly="true"
						 />
					<odin:textEdit property="aac003" label="姓名" maxlength="50" readonly="true"
						 />
					<odin:select property="aaa029" label="证件类型"  readonly="true"
						 codeType="AAA029" />
				</tr>
				<tr>
					<odin:select property="aac004" label="性别"  readonly="true"
						codeType="AAC004" />
					<odin:dateEdit property="aac006_str" label="出生日期"  readonly="true"/>
					<odin:select property="aac005" label="民族"  readonly="true"
						 codeType="AAC005" />
				</tr>
				<tr>
					<odin:select property="aac009" label="户口性质" readonly="true"
						 codeType="AAC009" />
					<odin:textEdit property="aac010" label="户口所在地" maxlength="100" readonly="true"/>
					<odin:select property="aac011" label="文化程度" codeType="AAC011" readonly="true"/>
				</tr>
				<tr>
					<odin:dateEdit property="aac007_str" label="参加工作日期"  readonly="true"/>
						<odin:select property="aae147" label="本人定居生活地" codeType="AAE147" readonly="true"
						/>
					<odin:select property="aac012" label="个人身份"  readonly="true"
						 codeType="AAC012" />
				</tr>
				<tr>
				<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true"
						 />
					<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" readonly="true"/>
					<odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"/>
				
				</tr>
				<tr>
					<odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"/>
					<odin:select property="aac015" label="国家职业资格等级" codeType="AAC015" readonly="true"/>
					<odin:select property="aac020" label="行政职务(级别)" codeType="AAC020" readonly="true"/>
				</tr>
				<tr>
					<odin:select property="aac017" label="婚姻状况" codeType="AAC017" readonly="true"/>
					<odin:textEdit property="aab401" label="户籍证明编号" maxlength="20" readonly="true"/>
					<td colspan="2" align="center">
						<table>
							<tr>
								<odin:textEdit property="aae005_1" label="联系电话(固话)"
								               size="6" maxlength="4" value="0573" onchange="checkPhone_gu1()"/>
								<td nowrap>-</td>
								<odin:numberEdit property="aae005_2" maxlength="8" size="14"  onchange="checkPhone_gu2()"/>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
				<odin:select property="eac068" label="居保人员类别" codeType="EAC068" readonly="true"/>
					<odin:numberEdit property="eac101" label="手机" maxlength="11" readonly="true"/>
					<odin:textEdit property="aae007" label="邮政编码" maxlength="6" readonly="true"/>
				</tr>
				<tr>
					<odin:textEdit property="aae159" label="联系电子邮箱" readonly="true"/>
					<odin:textEdit property="aae006" label="地址" maxlength="100" size="" readonly="true"
						colspan="4" />
				</tr>
				<tr>
					<odin:textarea property="aae013" label="备注" rows="4" colspan="8" readonly="true"/>
				</tr>
			</table>
		</div>
        <div id="specificinfo">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
					<odin:select property="eac145" label="双缴双保标识" codeType="EAC145"
						readonly="true"  />
					<odin:select property="eac125" label="农婚知青标识" codeType="EAC125"
						readonly="true"  />
					<odin:select property="eac146" label="协议参保标识" codeType="EAC146"
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac147" label="征地人员标识" codeType="EAC147"
						readonly="true"  />
					<odin:select property="aaa154" label="荣誉级别" codeType="AAA154"
						readonly="true"  />
					<odin:textEdit property="aac054_str" label="荣誉年月" 
						readonly="true"  />
				</tr>
				<tr>
					<odin:select property="eac148" label="居保标识" codeType="EAC148"
						readonly="true"  />
					<odin:select property="aac019" label="特殊工种" codeType="AAC019"
						readonly="true"  />
					<odin:textEdit property="eac065" label="特殊工种月数" maxlength="2"
						readonly="true"  />
				</tr>
				<tr>
						<odin:select property="akc021_str" label="医疗人员类别" codeType="AKC021"
						readonly="true" />
					<odin:select property="aaa152" label="军转级别" codeType="AAA152"
						readonly="true" />
					<odin:textEdit property="aac022" label="军龄" readonly="true"
						 />
				</tr>
				<tr>
					<odin:select property="eac144" label="减免人员标识" codeType="EAC144"
						readonly="true"  />
					<odin:select property="eac075" label="公务员标记" codeType="EAC075"
						readonly="true"  />
					<odin:select property="eac089" label="从业状态" codeType="EAC089"
						readonly="true" />
				</tr>
				<tr>

					<odin:select property="eac077" label="二乙" codeType="EAC077"
						readonly="true"  />
					<odin:select property="eac078" label="建国前老工人" codeType="EAC078"
						readonly="true" />
					<odin:select property="aac085" label="原工商业者" codeType="AAC085"
						readonly="true"  />
				</tr>	
				<tr>
					<odin:select property="eac200" label="二分二换标识" codeType="EAC200" readonly="true" />
					<odin:select property="eac122" label="延时退休标志" codeType="EAC122"  readonly="true" />
						  	   <odin:textEdit property="eac151" label="自谋职业临时征收号"  />
				</tr>		   			   			   		      		   
			</table>
		</div>
		
		
		
		<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="人员基本信息" collapsible="true"></odin:groupBoxNew>
		<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox2" title="人员特殊属性信息" collapsible="true"></odin:groupBoxNew>
		
		
		
		
        <table><tr><td><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab2" className="">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab9" className="">
			<table border="0" id="myformab02" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140ac02" label="险种"  size="10" codeType="AAE140"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae030beg" label="开始时间" format="Ym"  size="10"/>
			              <td>---</td>
			              <odin:dateEdit property="aae031end"   size="10" format="Ym"/>
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aac008" label="参保状态" codeType="AAC008" size="10" /> 
			     <odin:select property="aac031" label="缴费状态"  codeType="AAC031" size="10" />
			     <td><odin:button text="查询"  handler="getAc02Ac20InfoChange"/></td>              
			   </tr> 	  		   
			</table>
			<table>
				<tr>
					<td>
					<div id="gridDiv_grid9"></div>
					</td>
				</tr>
				<!-- <tr>
					<td>
					<div id="gridDiv_grid9_2"></div>
					</td>
				</tr> -->
				
			</table>
		</odin:tabCont>
    
   <odin:tabCont itemIndex="tab3" className="">
		<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140s" label="险种" codeType="AAE140" size="11"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae003beg" label="应缴年月" format="Ym"  size="9"/>
			              <td>----</td>
			              <odin:dateEdit property="aae003end" size="9" format="Ym"/>
			              <odin:hidden property="aac001" />
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aae017" editor="true" codeType="AAE017" label="核销标志"  value="0" editor="false" size="9"></odin:select> 
			     <odin:select property="aae078" editor="true" codeType="AAE078" label="到帐标志"  size="9"></odin:select> 
			     <td><odin:button text="查询(alt+Q)"  handler="getInsureCollectInfos"/></td>              
			   </tr> 	  		   
			</table>
			<odin:hidden property="bzdzh" value="0"/>
		</odin:groupBox>      
      <table><tr><td><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>
   
    <odin:tabCont itemIndex="tab4" className="">
      <br>
      <odin:groupBox title="账户信息">
			<table>
			   <tr>
			     <td width="24%" align="right">
			       <font size="2" color="red">&nbsp;&nbsp;&nbsp;账户余额:</font><label id="citymoney" ></label>
			     </td>
			   </tr>
			</table>
	  </odin:groupBox> 
      <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	   <odin:gridSelectColJs name="aaa097" codeType="AAA097" ></odin:gridSelectColJs>
	   
	   <iframe frameborder='0' id="iframe" width='100%' height='450'></iframe>
   </odin:tabCont>
   
     
   <odin:tabCont itemIndex="tab5" className="">
   	<odin:groupBox title="查询信息">
			<table border="0" id="myform2" align="left" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aaa" label="险种" codeType="AAE140" size="80" filter="(aaa102 in('10','11','12','13','14','15','16'))"    />             
			   		<td><odin:button text="查询(alt+Q)"  handler="getOldAgeInsureInfos"/></td>              
			   	
			   </tr> 	  		   
			</table>
		</odin:groupBox> 
      <table><tr><td><div id="gridDiv_grid5"></div></td></tr></table>
      <table><tr><td><div id="gridDiv_grid5_2"></div></td></tr></table>
   </odin:tabCont>   
   
   
 
</odin:tab>	

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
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


<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>
  <odin:buttonForToolBar text="打印应征信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:editgrid  property="grid3" topBarId="myToolBar" applyTo="gridDiv_grid3" counting="true" grouping="true" groupCol="year"  autoFill="false"  width="783" height="436" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaz223"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>	    	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae017"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="grje" type="float"/>
	  	<odin:gridDataCol name="bzdje" type="float"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	    <odin:gridDataCol name="aaz289"/>
	    <odin:gridDataCol name="aaa121"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aab001" type="string"/>
        <odin:gridDataCol name="aab004"/>  
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
		<odin:gridColumn id="yes" header="应缴id" dataIndex="aaz223" width="60" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="60"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" edited="false" renderer="changeToUrl3"/>	  	
        <odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" edited="false"/>
		<odin:gridColumn  header="特殊属性" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="60"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" width="50"/>
		<odin:gridColumn  header="人员缴费基数" dataIndex="aic020" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="60" codeType="AAA115" editor="select" edited="false"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="50" codeType="EAC002" editor="select" edited="false" width="80"/>		
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="60" editor="select" codeType="AAE078" edited="false"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" />
	  	<odin:gridColumn  header="核销标志" dataIndex="aae017" width="80" editor="select" codeType="AAE017" edited="false" hidden="true"/>
        <odin:gridColumn  header="应缴总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="个人账户总金额" dataIndex="grje" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="被征地专户金额" dataIndex="bzdje" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	  	<odin:gridColumn  header="财政应拨款划账户金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="140"/>
	  	<odin:gridColumn  header="个人账户应缴统筹金额" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	    <odin:gridColumn  header="缴费档次" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	      <odin:gridColumn  header="业务类型" width="100" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false"/>
	  	<odin:gridColumn  header="个人账户应缴筹划账金额" dataIndex="aae027" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="140" isLast="true"/>
	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>

<odin:editgrid property="grid2" applyTo="gridDiv_grid2"  width="786" height="556" autoFill="false"  rowDbClick="getChangeInfo">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae002"/>
	  <odin:gridDataCol name="aae284"/> 
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aae218"/> 
	  <odin:gridDataCol name="aaa121"/> 
	  <odin:gridDataCol name="change"/>
	  <odin:gridDataCol name="changeFlag"/>
	  <odin:gridDataCol name="archiveFlag"/>
	  <odin:gridDataCol name="aae011"/> 
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="aaz002"/>     
	  <odin:gridDataCol name="aae014" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn  id="yes" header="业务年月" width="80" edited="false" dataIndex="aae002" />
	  <odin:gridColumn  header="业务所属时间" hidden="true" width="80" dataIndex="aae284" edited="false"/>
	  <odin:gridColumn  header="开始时间" width="130" dataIndex="aae217"  edited="false"/>
	  <odin:gridColumn  header="审核时间" width="130" dataIndex="aae218"  edited="false"/>
	  <odin:gridColumn  header="业务类型" width="150" dataIndex="aaa121" codeType="AAA121"  editor="select" edited="false"  edited="false"/>
	  <odin:gridColumn  header="变动信息" width="100" dataIndex="change" renderer="changeToUrl" />
	  <odin:gridColumn  header="参保信息变动标志" hidden="true" width="20"  dataIndex="changeFlag" />
	  <odin:gridColumn  header="基本信息变动标志" hidden="true" width="20"  dataIndex="archiveFlag" />
	  <odin:gridColumn  header="属性变动标志" hidden="true" width="20"  dataIndex="propertyFlag" />
	  <odin:gridColumn  header="经办人" width="90" dataIndex="aae011" edited="false"/>
	  <odin:gridColumn  header="操作日志ID" width="100" hidden="true"  dataIndex="opseno" edited="false"/>
	  <odin:gridColumn  header="业务ID" width="100" hidden="true"   dataIndex="aaz002"  edited="false"/>
	  <odin:gridColumn  header="审核人" width="90" dataIndex="aae014"  edited="false" isLast="true"/>
	  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:toolBar property="myToolBar1">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <odin:separator />
	   <odin:buttonForToolBar text="打印养老账户" handler="billPrintData" isLast="true"></odin:buttonForToolBar> 
	  </odin:toolBar>
<odin:gridWithPagingTool property="grid4" applyTo="gridDiv_grid5" topToolBar="myToolBar1" title="养老保险在职职工个人年度帐户" counting="true" grouping="true" groupCol="aae001" autoFill="false"  width="786" height="330">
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
    <odin:gridDataCol name="eac058" />  
  <odin:gridDataCol name="eic208" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="账户类型" width="110" codeType="AAA119" editor="select" edited="false" dataIndex="aaa119" />
  <odin:gridColumn  header="年度" width="60" dataIndex="aae001" />
  <odin:gridColumn  header="上年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="lastYearMoney" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonMoney" />
  <odin:gridColumn  header="上年末累计储存额利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="150" dataIndex="lastYearAccrual" />
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="lastYearPersonAccrual" />
  <odin:gridColumn  header="本年缴费基数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payBase" />
  <odin:gridColumn  header="本年缴费月数" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" dataIndex="payMonths" />
  <odin:gridColumn  header="本年末累计缴费月数" width="100" dataIndex="eac058" />
  <odin:gridColumn  header="本年本金" countType="sum" summaryRenderer="odin.defaultSumRender"  width="80" dataIndex="thisYearMoney"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonMoney"/>
  <odin:gridColumn  header="本年利息" countType="sum" summaryRenderer="odin.defaultSumRender" width="80" dataIndex="thisYearAccrual"/>
  <odin:gridColumn  header="其中个人部分" width="100" dataIndex="thisYearPersonAccrual"/> 
  <odin:gridColumn  header="年末累计储存额" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" dataIndex="laterYearMoney"/>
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
</odin:gridWithPagingTool>



<odin:editgrid property="grid5" applyTo="gridDiv_grid5_2" title="98年前缴费信息表" counting="true"  grouping="true" groupCol="aae140" autoFill="false" width="786" height="200">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aab001" />
    <odin:gridDataCol name="aab004" />
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aic079" />
  <odin:gridDataCol name="aic020" />
  <odin:gridDataCol name="aic080" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="年度" width="100" dataIndex="aae001" />
  <odin:gridColumn  header="单位编码" width="100" dataIndex="aab001" />
   <odin:gridColumn  header="单位名称" width="100" dataIndex="aab004" />
  <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="250"/>
  <odin:gridColumn  header="年度工资总额" width="80" dataIndex="aic080"/>
  <odin:gridColumn  header="缴费月数" countType="sum" summaryRenderer="odin.defaultSumRender" width="80" dataIndex="aic079" />
  <odin:gridColumn  header="月缴费基数" width="100" dataIndex="aic020" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>




<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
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
<odin:gridSelectColJs name="aaa121_ac02" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121_ac20" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>

	<odin:editgrid property="grid99" applyTo="gridDiv_grid9" title="人员当前参保信息" pageSize="20"  url="/common/pageQueryAction.do?method=query" isFirstLoadData="true" forceNoScroll="false"
		width="782" height="220" autoFill="false" >

		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac070" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aac008" />
			<odin:gridDataCol name="aac031" />
			<odin:gridDataCol name="aac033" />
			<odin:gridDataCol name="aab050" />
			<odin:gridDataCol name="aae041" />
			<odin:gridDataCol name="aae042" />
			<odin:gridDataCol name="aaa121_ac20" />
			<odin:gridDataCol name="aaa121_ac02" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aic079" />
			<odin:gridDataCol name="aic001" />
			<odin:gridDataCol name="aac013" />
			<odin:gridDataCol name="eac066" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="ryzt" />
			<odin:gridDataCol name="tong" />
			<odin:gridDataCol name="opseno_ac02" />
			<odin:gridDataCol name="opseno_ac20" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
	  <odin:gridColumn  id="yes" header="险种" width="80" codeType="AAE140" editor="select" edited="false" dataIndex="aae140" />
	   <odin:gridColumn  header="首次参保时间" width="80" dataIndex="aac033"  edited="true"/>
	  <odin:gridColumn  header="参保单位" width="150" dataIndex="aab004" />
	  <odin:gridColumn   header="组织编码" width="70" dataIndex="aab001" edited="false" hidden="false"/>
	  <odin:gridColumn  header="参保变动期"  width="80" dataIndex="aae041" edited="false" hidden="false"/>
	  <odin:gridColumn  header="缴费基数" width="60" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn  header="特殊标志" width="80" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	  <odin:gridColumn  header="待遇享受状态" width="80" dataIndex="eac070" codeType="EAC070" editor="select" edited="false"/>
	  <odin:gridColumn  header="参保状态" width="80" dataIndex="aac008" codeType="AAC008" editor="select" edited="false"/>
	  <odin:gridColumn  header="缴费状态" width="62" dataIndex="aac031" codeType="AAC031" editor="select" edited="false"/>
	   <odin:gridColumn  header="人员状态" width="100" dataIndex="ryzt" edited="false"/>
	  <odin:gridColumn  header="参保日期"  width="80" dataIndex="aab050" edited="false" hidden="false"/>
	  <odin:gridColumn  header="缴费变动期"  width="80" dataIndex="aae042" edited="false" hidden="false"/>
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aic001" />
	   <odin:gridColumn  header="实际缴费月数" width="80" dataIndex="aic079" />
	   <odin:gridColumn  header="统帐前缴费月数" width="80" dataIndex="tong" />
      <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
	  <odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="true" hidden="true"/>
	  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" hidden="true"/>
	  <odin:gridColumn  header="用工形式" width="80" dataIndex="aac013" codeType="AAC013" editor="select" hidden="true"/>
	  <odin:gridColumn  header="参保身份" width="80" dataIndex="eac066" codeType="EAC066" editor="select" hidden="true"/>
	  <odin:gridColumn header="参保业务类型" width="120" dataIndex="aaa121_ac02" codeType="AAA121" editor="select" edited="false" />
	  <odin:gridColumn header="缴费业务类型" width="120" dataIndex="aaa121_ac20" codeType="AAA121" editor="select" edited="false" />
	  <odin:gridColumn header="操作日志ID" width="100"  dataIndex="opseno_ac02" edited="false" hidden="true" />
	  <odin:gridColumn header="操作日志ID" width="100"  isLast="true" dataIndex="opseno_20" edited="false" hidden="true"/>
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
	    Ext.getCmp('mygroupBox1').show();
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }
		getMedicalYearPara(getMedicalYearParaSuccess,getMedicalYearParaFail);	
	});
</script>
</body>
</html>
<tags:SysCalControl/>

