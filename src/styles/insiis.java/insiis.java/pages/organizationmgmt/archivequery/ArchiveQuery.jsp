<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<%@page import="com.insigma.odin.framework.sys.SysfunctionManager"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<script type="text/javascript" src="ArchiveQuery.js"></script>
<script type="text/javascript" src="getInsureTypeStub.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getAb02InfoStub.js"></script>
<script type="text/javascript" src="getOrgArchiveQueryStub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="getOrgFundInfoStub.js"></script>
<script type="text/javascript" src="getOrgFundInfoOfYearStub.js"></script>
<script type="text/javascript" src="getOrgAccInfoStub.js"></script>
<script type="text/javascript" src="getRetireInfoStub.js"></script>
<script type="text/javascript" src="getInspectRegInfoStub.js"></script>
<script type="text/javascript" src="getReadyToRetireInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="getOrgPersonChangeInfoStub.js"></script>
<script type="text/javascript" src="getCollectAmountAlterInfoStub.js"></script>
<script type="text/javascript" src="getOrgFundAb10InfoStub.js"></script>
<script type="text/javascript" src="getHangAccountInfoStub.js"></script>
<script type="text/javascript" src="SendYgzwStub.js"></script>
<script type="text/javascript" src="getAea001Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/Qmcb/cxlh/SaveAction.do?method=save"> 
<odin:hidden property="aaz001_1" />
<odin:hidden property="describe"/>
<odin:hidden property="biaozhi"/>
<odin:hidden property="functionid" value="<%=SysfunctionManager.getModuleSysfunction().getFunctionid()%>"/>
<odin:hidden property="modName" value="<%=SysfunctionManager.getModuleSysfunction().getTitle()%>"/>
</odin:form>
<!--<odin:window src="/pages/organizationmgmt/archivequery/personadd.jsp" title="人员增加信息" id="addPerson"  width="510" height="410"></odin:window>-->
<tags:BasicExcelReadAndExp/>
	<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
		<odin:tabModel>
			<odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
			<odin:tabItem title="参保信息" id="tab2"></odin:tabItem>
			<odin:tabItem title="帐号信息" id="tab3"></odin:tabItem>
			<odin:tabItem title="变动信息" id="tab4"></odin:tabItem>
			<odin:tabItem title="在职职工" id="tab5"></odin:tabItem>
			<odin:tabItem title="双缴双保职工" id="tab6"></odin:tabItem>
			<odin:tabItem title="退休职工" id="tab11"></odin:tabItem>
			<odin:tabItem title="单位缴费(财务)信息" id="tab7"></odin:tabItem>
			<odin:tabItem title="单位缴费信息" id="tab8"></odin:tabItem>
			<odin:tabItem title="登记证信息" id="tab9"></odin:tabItem>
			<odin:tabItem title="符合退休人员" id="tab10" isLast="true"></odin:tabItem>
		</odin:tabModel>
		<odin:tabCont itemIndex="tab1" className="tab1">
		    <odin:groupBox title="单位信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="554" selectFailure="orgSearch" />
					</tr>
			    </table>		       
		    </odin:groupBox>
		  
			<odin:groupBox title="单位基本信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<odin:textEdit property="aae006"
							label="&nbsp;&nbsp;&nbsp;&nbsp;单位地址" readonly="true" />
						<odin:textEdit property="aab030" readonly="true"
							label="&nbsp;&nbsp;&nbsp;&nbsp;税号" />
						<odin:select property="eab029" label="单位规模" codeType="EAB029"
							readonly="true" />
					</tr>
					<tr>
						<odin:select property="aab023" label="主管部门" codeType="AAB023"
							readonly="true" />
						<odin:select property="aab021" label="隶属关系" codeType="AAB021"
							readonly="true" />
						<odin:textEdit property="aab003" label="组织机构代码" readonly="true" />
					</tr>
					<tr>
							<odin:select property="eab026" label="单位状态" 
							codeType="EAB026" readonly="true" />
							<odin:select property="eab014" label="单位属性" codeType="EAB014"
							 readonly="true" />
							<odin:textEdit property="aae007" label="邮编" readonly="true" />
					</tr>
					<tr>
						<odin:select property="aab019" label="单位类型" readonly="true"
							codeType="AAB019" />
						<odin:select property="aab020" label="&nbsp;&nbsp;&nbsp;经济类型"
							codeType="AAB020" readonly="true" />
						<odin:select property="aaa148" label="特殊企业类别" codeType="AAA148"
							readonly="true" />
					</tr>
					<tr>
						<odin:select property="eab025" label="所属行业(大类)" codeType="EAB025"
							readonly="true" />
						<odin:select property="aab022" label="所属行业(小类)" codeType="AAB022"
							readonly="true" />
						<odin:select property="aaa149" label="行业风险类别" codeType="AAA149"
							readonly="true" />
					</tr>
					<tr>
						<odin:select property="aab301" label="&nbsp;&nbsp;&nbsp;所属行政区代码" codeType="AAB301" readonly="true"/>
					  	<odin:select property="eab009" label="&nbsp;&nbsp;&nbsp;所属镇/街道" codeType="EAB009" readonly="true" />
					  	<odin:select property="eab030" label="&nbsp;&nbsp;&nbsp;&nbsp;所属社区" readonly="true" codeType="EAB030"/>
					</tr>
					<tr>
						<odin:textEdit property="eae001" colspan="8" label="单位通讯地址" width="650" ></odin:textEdit>
					</tr>
					<tr>
					    <odin:textEdit property="djsj" label="一日办登记时间" />
					    <odin:textEdit property="clsj" label="一日办处理时间" />
					    <odin:textEdit property="cljg" label="一日办处理结果" />
					</tr>
					<tr>
					    <odin:textEdit property="jsrq" label="登记时间" />
					    <odin:textEdit property="clrq" label="处理时间" />
					    <odin:textEdit property="clj" label="处理结果" />
					</tr>
					
				</table>	
				
			</odin:groupBox>				
	      <div id="test1">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:select property="aab006" label="&nbsp;执照种类"
							codeType="AAB006" width="200" readonly="true" />
						<odin:textEdit property="aab007" label="&nbsp;执照号码" width="200"
							readonly="true" />
					</tr>
					<tr>
					<odin:dateEdit property="aab008"  label="&nbsp;发照日期" width="200"
							readonly="true" format="Ymd" />
					<td colspan="2">
					<table>
					<tr>
					<odin:dateEdit property="eab034" label="工商登记证有效期"
						               size="10" readonly="true" maxlength="10"/>
						<td nowrap>--</td>
						<odin:dateEdit property="eab035" readonly="true" maxlength="10" size="10"/>
					</tr>
					</table>
					</td>
					</tr>
				</table>
			</div>
			<odin:groupBoxNew contentEl="test1" property="mygroupBox1" title="工商登记执照信息" collapsible="true"></odin:groupBoxNew>
			<div id="test3">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:textEdit  property="aae048" label="&nbsp;批准部门"
							width="130" readonly="true" />
						<odin:dateEdit property="aae049" label="&nbsp;批准日期" width="130"
							readonly="true" format="Ymd" />
						<odin:textEdit property="aae051" label="&nbsp;批准文号" width="130"
							readonly="true" />
						<odin:dateEdit property="aae047" label="&nbsp;成立日期" width="130"
							readonly="true" format="Ymd" />
					</tr>
				</table>
			</div>
			<odin:groupBoxNew contentEl="test3" property="mygroupBox3" title="批准成立信息" collapsible="true"></odin:groupBoxNew>
			<div id="test4">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:textEdit property="aae045" label="&nbsp;&nbsp;&nbsp;法定代表人"
							readonly="true" width="200" />
						<odin:textEdit property="aae046" label="法定代表人公民身份号码" width="200"
							readonly="true" />
					</tr>
					<tr>
						<odin:textEdit property="eac153" label="&nbsp;&nbsp;&nbsp;法定代表人固定电话"
							readonly="true" width="200" />
						<odin:textEdit property="eac154" label="&nbsp;&nbsp;&nbsp;法定代表人手机"
							readonly="true" width="200" />
					</tr>
				</table>
			</div>
			<odin:groupBoxNew contentEl="test4" property="mygroupBox4" title="法定代表人信息" collapsible="true"></odin:groupBoxNew>
			<div id="test5">		
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:textEdit property="aae004" label="&nbsp;&nbsp;&nbsp;专管员姓名"
							readonly="true" width="200" />
						<odin:textEdit property="aae005" label="&nbsp;&nbsp;&nbsp;专管员固定电话"
							readonly="true" width="200" />
					</tr>
					<tr>
						<odin:textEdit property="eac101" label="&nbsp;&nbsp;&nbsp;专管员手机号码"
							readonly="true" width="200" />
						<odin:textEdit property="eac150" label="&nbsp;&nbsp;&nbsp;专管员传真号码"
							readonly="true" width="200" />
					</tr>
					<tr>
					<odin:textEdit property="eac155" label="&nbsp;&nbsp;&nbsp;专管员所在部门"
							readonly="true" width="200" />
					</tr>
				</table>
				</div>
			<odin:groupBoxNew contentEl="test5" property="mygroupBox5" title="缴费单位专管员信息" collapsible="true"></odin:groupBoxNew>
			<div id="test6">		
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:select property="eab031" label="&nbsp;&nbsp;&nbsp;双低标识"
							readonly="true" codeType="EAB031" />
					<odin:select property="tcq001" label="预算内外" codeType="TCQ001" editor="false" />
						<odin:textEdit property="aae013" label="&nbsp;&nbsp;&nbsp;备注"
							readonly="true" />
					</tr>
				</table>
				</div>
			<odin:groupBoxNew contentEl="test6" property="mygroupBox6" title="备注信息" collapsible="true"></odin:groupBoxNew>		
			<!--<odin:groupBox title="主从单位信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:select property="eab010" label="子单位"
							codeType="EAB010"  readonly="true" />
						<odin:textEdit property="eab001_zu" label="主单位编码" width="200"
							readonly="true" />
						<odin:textEdit property="aae044_zu" label="主单位名称"
							width="200" readonly="true"/>
					</tr>
				</table>
				</odin:groupBox>
				<div id="test2">
					  <form name="clearForm">		
					<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:select property="eab028" label="接管标记"
							codeType="EAB028"  readonly="true" />
						<odin:textEdit property="aae041" label="接管时间" 
							readonly="true" />
						<odin:textEdit property="eab023" label="接管人数"
							 readonly="true"/>
					</tr>
					<tr>
					<odin:textarea property="aae013" label="备注" colspan="6" 
							 readonly="true"/>
					</tr>
				</table>		
				</form>	
				</div>
				<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="社保接管信息" collapsible="true"></odin:groupBoxNew>-->
		</odin:tabCont>
		<odin:tabCont itemIndex="tab2" className="">
			<table border="0" id="myformab02" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140ab02" label="险种"  size="13" codeType="AAE140"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae030beg" label="开始时间" format="Ymd"  size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="aae031end"  label="结束时间" size="10" format="Ymd"/>
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aab051ab02" editor="true" codeType="AAB051" value="1" label="参保状态"  size="18"></odin:select>   
			     <td><odin:button text="查询"  handler="getAb02InfoChange"/></td>              
			   </tr> 	  		   
			</table>
			<table>
				<tr>
					<td>
					<div id="gridDiv_grid1"></div>
					</td>
				</tr>
				<tr>
					<td>
					<div id="gridDiv_grid1_2"></div>
					</td>
				</tr>
				
				<tr>
					<td>
					<div id="gridDiv_grid7"></div>
					</td>
				</tr>	
				
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab3" className="">
			<table>
				<tr>
					<td>
					<div id="gridDiv_grid6"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>		
		<odin:tabCont itemIndex="tab4" className="">
			<odin:groupBox title="单位人员变动信息">
				<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				      <odin:textEdit property="addAllPerson" label="截止到本月初变动增加的人员数" readonly="true" />   
				      <odin:textEdit property="addPerson" label="当月增加的人员数" readonly="true" />   
				      <td><a href="javascript:openAddPersonWindow();" ><font size="3">详细信息</font></a></td>
				   </tr> 	
				   <tr> 
				      <odin:textEdit property="reduceAllPerson" label="截止到本月初变动减少的人员数" readonly="true" />  
				      <odin:textEdit property="reducePerson" label="当月减少的人员数" readonly="true" /> 
				      <td><a href="javascript:openReducePersonWindow();" ><font size="3">详细信息</font></a></td>    
				   </tr> 	
				   <tr> 
				      <td/><td/>
				      <odin:textEdit property="switchPerson" label="当月转退休人员数" readonly="true"/> 
				      <td><a href="javascript:openSwitchPersonWindow();" ><font size="3">详细信息</font></a></td>    
				   </tr> 
				   <tr> 
				   		<td/><td/>
				   		<odin:textEdit property="addInjury" label="单独参保工伤增加人数" readonly="true" />   
				   		 <td><a href="javascript:openAddInjuryWindow();" ><font size="3">详细信息</font></a></td> 
				   	</tr>
				   	<tr> 
				   		<td/><td/>
				   		<odin:textEdit property="reduceInjury" label="单独参保工伤减少人数" readonly="true" />   
				   		 <td><a href="javascript:openReduceInjuryWindow();" ><font size="3">详细信息</font></a></td> 
				   	</tr>				     		   
				</table>
			</odin:groupBox>   				
			<table>
				<tr>
					<td>
					<div id="gridDiv_grid2"></div>
					</td>					
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab5" className="">
			<table>
				<tr>
					<td>
					<iframe frameborder='0' id="iframe" width='784' height='600'></iframe>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab6" className="">
			<table>
				<tr>
					<td>
					<iframe frameborder='0' id="iframe2" width='784' height='600'></iframe>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab11" className="">
			<table>
				<tr>
					<td>
					<iframe frameborder='0' id="iframe1" width='784' height='600'></iframe>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab6" className="">
         <table>
           <tr>
              <td> <odin:select property="aae116" label="待遇发放状态" codeType="AAE116" value="0"/></td>
              <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
               <td><odin:button text="查询"  handler="searchRetireInfo"/></td>           
           </tr>
         </table>
		<table>
				<tr>
					<td>
					<div id="gridDiv_grid5"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab7" className="">
		<div id="tab">
		<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140s" label="险种"  size="15" codeType="AAE140"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae002beg" label="业务期" format="Ym"  size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="aae002end" size="10" format="Ym"/>
			              <odin:hidden property="aac001" />
			           </tr>
			        </table>
			     </td>
			     <odin:select property="ead136" editor="true" codeType="EAD136" label="到帐标志"  size="15"></odin:select>   
			     <td><odin:button text="查询"  handler="getOrgCollectInfo"/></td>              
			   </tr> 	  		   
			</table>
		</odin:groupBox>  
		</div>    
		<table>
				<tr>
					<td>
					<div id="gridDiv_grid4"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab8" className="">
		<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140two" label="险种" size="15" codeType="AAE140"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae002start" label="业务期" format="Ym"  size="10"/>
			              <td>----</td>
			              <odin:dateEdit property="aae002finish" size="10" format="Ym"/>
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aae078" editor="true" codeType="AAE078" label="到帐标志"  size="13"></odin:select>   
			     <td><odin:button text="查询"  handler="getOrgFundCollectInfo"/></td>              
			   </tr> 	  		   
			</table>
		</odin:groupBox>  
			<div id="gridDiv_grid101"></div>
  				<odin:groupBoxNew contentEl="gridDiv_grid101" property="mygrid1" collapsible="false"></odin:groupBoxNew>
			<div id="gridDiv_grid10"></div>
  				<odin:groupBoxNew contentEl="gridDiv_grid10" property="mygrid2" collapsible="false"></odin:groupBoxNew>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab9" className="">
		<table>
				<tr>
					<td>
					<div id="gridDiv_grid8"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>		
		<odin:tabCont itemIndex="tab10" className="">
		<table>
				<tr>
					<td>
					<div id="gridDiv_grid9"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>		
	</odin:tab>

	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab051" codeType="AAB051"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac086" codeType="EAC086"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aic161" codeType="AIC161"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" applyTo="gridDiv_grid1" title="单位当前参保信息"
		width="782" height="220" autoFill="false" sm="row" rowDbClick="getChangeInfo">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aab050" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aab051" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="eac086" />
			<odin:gridDataCol name="aae011" />
			<odin:gridDataCol name="aae036" />
			<odin:gridDataCol name="opseno" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="事件ID" width="70" dataIndex="aaz308" hidden="true" editor="number" edited="false" />
			<odin:gridColumn header="业务类型" width="130" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false" />
			<odin:gridColumn header="险种类型" width="80" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
			<odin:gridColumn header="征收费率" width="180" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
			<odin:gridColumn header="征收方式" width="80" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" />
			<odin:gridColumn header="参保日期" width="70" dataIndex="aab050"   edited="false" />
			<odin:gridColumn header="开始时间" width="70" dataIndex="aae030"   edited="false" />
			<odin:gridColumn header="特殊标志" width="60" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
			<odin:gridColumn header="参保状态" width="70" dataIndex="aab051" codeType="AAB051" editor="select" edited="false" />
			<odin:gridColumn header="是否建账" width="70" dataIndex="eac086" codeType="EAC086" hidden="true" editor="select" edited="false" />
			<odin:gridColumn header="经办人" width="80" dataIndex="aae011"  hidden="true" edited="false" />
			<odin:gridColumn header="经办时间" width="90" dataIndex="aae036" hidden="true" editor="date" format="Y-m-d H:i:s"  edited="false" />
			<odin:gridColumn header="操作日志ID" width="100" hidden="true"
				 isLast="true" dataIndex="opseno" edited="false" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:editgrid property="grid2" applyTo="gridDiv_grid2" width="784"
		height="450" autoFill="false" title="变动业务信息" rowDbClick="getChangeInfo">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae002" />
			<odin:gridDataCol name="aae284" />
			<odin:gridDataCol name="aae217" />
			<odin:gridDataCol name="aae218" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="change" />
			<odin:gridDataCol name="changeFlag" />
			<odin:gridDataCol name="archiveFlag" />
			<odin:gridDataCol name="aae011" />
			<odin:gridDataCol name="opseno" />
			<odin:gridDataCol name="aaz002" />
			<odin:gridDataCol name="aae014" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="业务年月" width="80" edited="false"
				dataIndex="aae002" />
			<odin:gridColumn header="业务所属时间" width="80" dataIndex="aae284"
				edited="false" />
			<odin:gridColumn header="开始时间" width="80" dataIndex="aae217"
				edited="false" />
			<odin:gridColumn header="审核时间" width="80" dataIndex="aae218"
				edited="false" />
			<odin:gridColumn header="业务类型" width="120" dataIndex="aaa121"
				codeType="AAA121" editor="select" edited="false" />
			<odin:gridColumn header="变动信息" width="100" dataIndex="change"
				renderer="changeToUrl" />
			<odin:gridColumn header="参保信息变动标志" hidden="true" width="100"
				dataIndex="changeFlag" editor="checkbox" />
			<odin:gridColumn header="基本信息变动标志" hidden="true" width="100"
				dataIndex="archiveFlag" editor="checkbox" />
			<odin:gridColumn header="经办人" width="100" dataIndex="aae011"
				edited="false" />
			<odin:gridColumn header="操作日志ID" width="100" hidden="true"
				dataIndex="opseno" edited="false" />
			<odin:gridColumn header="业务ID" width="100" hidden="true"
				dataIndex="aaz002" edited="false" />
			<odin:gridColumn header="复核人" width="100" dataIndex="aae014"
				edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead136" codeType="EAD136"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>	
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:toolBar property="myToolBar">
		<odin:fill></odin:fill>		
		<odin:separator />
		<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
</odin:toolBar>	
<odin:editgrid property="grid4" applyTo="gridDiv_grid4" title="单位缴费(财务)信息" sm="row" topBarId="myToolBar"
		width="784" height="388" autoFill="false" counting="true" rowDbClick="getOrgFundInfoByClick">
		<odin:gridJsonDataModel>
		    <odin:gridDataCol name="ead001"/>
		    <odin:gridDataCol name="aae002"/>
		    <odin:gridDataCol name="aaa121"/>
			<odin:gridDataCol name="aab033"/>
			<odin:gridDataCol name="aae140"/>
			<odin:gridDataCol name="ezd001"/>
		    <odin:gridDataCol name="aab084"/>
			<odin:gridDataCol name="eab024"/>
			<odin:gridDataCol name="aae020"/>
			<odin:gridDataCol name="aae022"/>
			<odin:gridDataCol name="aae024"/>
			<odin:gridDataCol name="aae026"/>
			<odin:gridDataCol name="aae028"/>
			<odin:gridDataCol name="aae058"/>
		    <odin:gridDataCol name="ead136"/>
		    <odin:gridDataCol name="aae017"  isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="财务应征应付ID" width="100" dataIndex="ead001"
				edited="false" hidden="true" />
			<odin:gridColumn header="业务期" width="100" dataIndex="aae002"
				edited="false" />
            <odin:gridColumn header="业务类型" width="100" dataIndex="aaa121"  codeType="AAA121" editor="select"
				edited="false" />									
			<odin:gridColumn  header="征收方式" width="100" editor="select" codeType="AAB033"
				dataIndex="aab033" edited="false" />
		    <odin:gridColumn  header="险种类型" width="100" editor="select" codeType="AAE140"
				dataIndex="aae140" edited="false" />
			 <odin:gridColumn  header="特殊标志" width="100" editor="select" codeType="EZD001"
				dataIndex="ezd001" edited="false" />
			<odin:gridColumn header="个人缴费基数总额" width="100" dataIndex="aab084" editor="number" decimalPrecision="2" 
				countType="sum" renderer="odin.defaultSumRender" hidden="true" edited="false"/>
			<odin:gridColumn header="单位缴费基数总额" width="100" dataIndex="eab024" editor="number" decimalPrecision="2" 
				countType="sum" renderer="odin.defaultSumRender" hidden="true" edited="false"/>
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020" editor="number" decimalPrecision="2" 
				 countType="sum" renderer="odin.defaultSumRender" edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022" editor="number" decimalPrecision="2" 
				 countType="sum" renderer="odin.defaultSumRender" edited="false" />
			<odin:gridColumn header="财政拨款金额" width="100" dataIndex="aae024" editor="number" decimalPrecision="2" 
				 countType="sum" renderer="odin.defaultSumRender" edited="false" />
			<odin:gridColumn header="个人账户应缴统筹金额" width="100" dataIndex="aae026" editor="number" decimalPrecision="2" 
				 countType="sum" renderer="odin.defaultSumRender" edited="false" />
			<odin:gridColumn header="其他缴纳金额" width="100" hidden="true" dataIndex="aae028" editor="number" decimalPrecision="2" 
				 countType="sum" renderer="odin.defaultSumRender" edited="false" />
			<odin:gridColumn header="应缴总金额" width="100"  dataIndex="aae058" editor="number" decimalPrecision="2" 
				 countType="sum" renderer="odin.defaultSumRender" edited="false" />
			<odin:gridColumn header="足额到账标志" width="100" dataIndex="ead136"  codeType="EAD136" editor="select"
				edited="false" />
			<odin:gridColumn header="核销标志" width="50" dataIndex="aae017"  codeType="AAE017" editor="select"
				edited="false" isLast="true"/>

		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>


<odin:toolBar property="grid5ToolBar">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <odin:separator />
	  <odin:buttonForToolBar text="导出EXCEL" handler="excelOrgRetireEmployee" isLast="true"></odin:buttonForToolBar>  
	</odin:toolBar>    

<odin:editgrid property="grid5" applyTo="gridDiv_grid5" counting="true" grouping="true" groupCol="aae140"  title="退休职工信息" topBarId="grid5ToolBar"
		width="784" height="480" autoFill="false" bbarId="pagetoolbar" sm="row"
		forceNoScroll="false" pageSize="50" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
		<odin:gridDataCol name="id" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aae140"/>
			<odin:gridDataCol name="aac007"/>
			<odin:gridDataCol name="aic161"/>
			<odin:gridDataCol name="aic162"/>
			<odin:gridDataCol name="aae200"/>
			<odin:gridDataCol name="aae201"/>
			<odin:gridDataCol name="jfnx"/>
			<odin:gridDataCol name="aae019" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		<odin:gridColumn id="yes" header="序号" width="50"
				dataIndex="id" hidden="true" edited="false"  />
			<odin:gridColumn  header="社保编号" width="80"
				dataIndex="eac001" edited="false" />
			<odin:gridColumn header="人员ID" width="80" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135"
				edited="false" renderer="changeToRetire"/>
			<odin:gridColumn header="险种类型" width="100" dataIndex="aae140" editor="select"
				edited="false" codeType="AAE140"/>
			<odin:gridColumn header="参加工作时间" width="100" dataIndex="aac007"
				edited="false"/>
			<odin:gridColumn header="离退休类别" width="100" dataIndex="aic161"
				edited="false" editor="select"/>
			<odin:gridColumn header="离退休日期" width="100" dataIndex="aic162"
				edited="false" editor="date"/>
			<odin:gridColumn header="视同缴费月数" width="100" dataIndex="aae200"
				 edited="false"/>
			<odin:gridColumn header="实际缴费月数" width="100" dataIndex="aae201"
				 edited="false"/>
			<odin:gridColumn header="缴费年限" width="100" dataIndex="jfnx"
				 edited="false"/>
			<odin:gridColumn header="退休工资" countType="sum" renderer="odin.defaultSumRender" width="100" dataIndex="aae019"
				edited="false" editor="number" decimalPrecision="2" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:gridSelectColJs name="aaa082" codeType="AAA082"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab341" codeType="AAB341"></odin:gridSelectColJs>
<odin:editgrid property="grid6" applyTo="gridDiv_grid6" title="单位帐号信息" width="784" height="480" sm="row" autoFill="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaa082" />
			<odin:gridDataCol name="aae009" />
			<odin:gridDataCol name="aae008" />
			<odin:gridDataCol name="aae010" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn id="yes" header="帐号用途" width="150"
				dataIndex="aaa082" codeType="AAA082" editor="select" edited="false"/>
			<odin:gridColumn header="开户名" width="200" dataIndex="aae009"
				edited="false" editor="text" />
			<odin:gridColumn header="开户银行" width="200" dataIndex="aae008"
				codeType="AAE008" editor="select" edited="false" />
			<odin:gridColumn header="银行帐号" width="160" dataIndex="aae010"
				edited="false" editor="text" isLast="true" maxLength="19"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
           </odin:gridJsonData>
</odin:editgrid>

<odin:editgrid property="grid7" applyTo="gridDiv_grid7" title="浮动费率" width="784" height="180" sm="row" autoFill="false" >
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="eab042" />
			<odin:gridDataCol name="eab045" />
			<odin:gridDataCol name="eab015" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae031" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn  header="工伤保险支缴率" width="130"
				dataIndex="eab042" codeType="AAA082" editor="text" edited="false"/>
			<odin:gridColumn header="单位工伤发生率" width="180" dataIndex="eab045"
				edited="false" editor="text" />
			<odin:gridColumn header="工伤浮动率" width="180" dataIndex="eab015"
				editor="text" edited="false" />
			<odin:gridColumn header="开始时间" width="140" dataIndex="aae030"
				edited="false" editor="date" maxLength="19" format="Y-m-d"/>
				<odin:gridColumn header="结束时间" width="140" dataIndex="aae031"
				edited="false" editor="date" format="Y-m-d" isLast="true" maxLength="19"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
           </odin:gridJsonData>
</odin:editgrid>









<odin:editgrid property="grid8" applyTo="gridDiv_grid8" sm="row" width="784" height="480" autoFill="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae001" />
			<odin:gridDataCol name="aaz306" />
			<odin:gridDataCol name="aab341" />
			<odin:gridDataCol name="aae011" />
			<odin:gridDataCol name="aae036" />
			<odin:gridDataCol name="aae013" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
			<odin:gridColumn id="yes" header="年度" width="80"
				dataIndex="aae001" edited="false"/>
			<odin:gridColumn header="社保登记证ID" width="100" dataIndex="aaz306"
				edited="false" />
			<odin:gridColumn header="年检情况" width="100" dataIndex="aab341"
				codeType="AAB341" editor="select" edited="false" />
				
			<odin:gridColumn header="经办人" width="100" dataIndex="aae011"
				edited="false"  />
			<odin:gridColumn header="经办时间" width="100" dataIndex="aae036"
				edited="false"  />
			<odin:gridColumn header="备注" width="160" dataIndex="aae013"
				edited="false"  isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
           </odin:gridJsonData>
</odin:editgrid>

<odin:editgrid property="grid9" applyTo="gridDiv_grid9" title="符合退休人员信息"
		width="784" height="480" autoFill="true" bbarId="pagetoolbar" sm="row"
		forceNoScroll="false" pageSize="50" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac007"/>
			<odin:gridDataCol name="aac031" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="社保编号" width="80"
				dataIndex="eac001" edited="false" />
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="人员ID" width="80" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135"
				edited="false" renderer="turnToPersonQuery"/>
			<odin:gridColumn header="参加工作时间" width="100" dataIndex="aac007"
				edited="false"/>
			<odin:gridColumn header="缴费状态" width="100" dataIndex="aac031"
				editor="select" codeType="AAC031" edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
		</odin:gridJsonData>
</odin:editgrid>


	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:editgrid property="grid101" applyTo="gridDiv_grid101" title="单位年度缴费信息( ★:征收到账　○:征收未到账　 —:未产生应征数 )"
			width="784" height="300" grouping="true" groupCol="year" sm="row" >
		<odin:gridJsonDataModel>
			    <odin:gridDataCol name="year"/>
			    <odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aae078"isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
				<odin:gridColumn header="年度" width="80" dataIndex="year" edited="false"/>
			    <odin:gridColumn header="险种类型" width="100" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>	
				<odin:gridColumn header="足额到账标志" width="240" dataIndex="aae078" edited="false" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>
	</odin:editgrid>

	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
<odin:editgrid property="grid11" applyTo="gridDiv_grid10" title="单位年度缴费明细" rowDbClick="getOrgFundInfoByClick2"
		width="784" height="450" grouping="true" groupCol="year" counting="true" sm="row" autoFill="false">
	<odin:gridJsonDataModel>
		    <odin:gridDataCol name="year"/>
		    <odin:gridDataCol name="eaz058"/>
		    <odin:gridDataCol name="eaz035"/>
		    <odin:gridDataCol name="aaa121"/>
		    <odin:gridDataCol name="aaz001"/>
		    <odin:gridDataCol name="aae140"/>
		    <odin:gridDataCol name="aae002"/>
			<odin:gridDataCol name="aab033"/>
			<odin:gridDataCol name="aab119"/>
			<odin:gridDataCol name="aae020"/>
			<odin:gridDataCol name="aae021"/>
			<odin:gridDataCol name="aab121"/>
			<odin:gridDataCol name="aae022"/>
			<odin:gridDataCol name="aae023"/>
			<odin:gridDataCol name="aab120"/>
			<odin:gridDataCol name="aae024"/>
			<odin:gridDataCol name="aae025"/>
			<odin:gridDataCol name="aae026"/>
			<odin:gridDataCol name="aae027"/>
			<odin:gridDataCol name="aae028"/>
			<odin:gridDataCol name="aae029"/>
			<odin:gridDataCol name="aae058"/>
		    <odin:gridDataCol name="aae078"/>
		    <odin:gridDataCol name="aae079"/>
		    <odin:gridDataCol name="aae017"/>
			<odin:gridDataCol name="ezd001"/> 
			<odin:gridDataCol name="ead001"/> 
			<odin:gridDataCol name="aae011"/>
			<odin:gridDataCol name="aae036"isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="年度" width="50" dataIndex="year" hidden="true" edited="false"/>	
			<odin:gridColumn header="缴费结算单ID" width="100" dataIndex="eaz058" hidden="true" edited="false"/>
			<odin:gridColumn header="结算凭证号" width="100" dataIndex="eaz035" hidden="true" edited="false"/>
            <odin:gridColumn header="业务类型" width="100" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false"/>	
			<odin:gridColumn header="组织ID" width="100" dataIndex="aaz001" hidden="true" edited="false"/>
		    <odin:gridColumn header="险种类型" width="100" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>	
			<odin:gridColumn header="业务期" width="80" dataIndex="aae002" edited="false"/>
			<odin:gridColumn header="征收方式" width="80" dataIndex="aab033" codeType="AAB033" editor="select" edited="false"/>
			<odin:gridColumn header="应征人数" width="80" dataIndex="aab119" countType="sum"  edited="false" hidden="false"/>
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020" countType="sum" 
							renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false"/>
			<odin:gridColumn header="单位应缴划账金额" width="100" dataIndex="aae021" countType="sum" 
							renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
			<odin:gridColumn header="单位缴费基数总额" width="100" dataIndex="aab121" countType="sum" 
							renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022" countType="sum" 
							renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" />
			<odin:gridColumn header="个人应缴划账金额" width="100" dataIndex="aae023" countType="sum" 
							renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
			<odin:gridColumn header="个人缴费基数总额" width="100" dataIndex="aab120" countType="sum" 
							renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
		    <odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024" countType="sum" 
		    				renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" />
		    <odin:gridColumn header="财政应拨款划账金额" width="100" dataIndex="aae025" countType="sum" 
		    				renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
		    <odin:gridColumn header="个账应缴统筹金额" width="100" dataIndex="aae026" countType="sum" 
		    				renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" />
		    <odin:gridColumn header="个账应缴统筹划账金额" width="100" dataIndex="aae027" countType="sum" 
		    				renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
		    <odin:gridColumn header="其他来源二应缴金额" width="100" dataIndex="aae028" countType="sum" 
		    				renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true" />
		    <odin:gridColumn header="其他来源二应缴划账金额" width="100" dataIndex="aae029" countType="sum" 
		    				renderer="odin.defaultSumRender" editor="number" decimalPrecision="2" edited="false" hidden="true"/>
		     <odin:gridColumn header="应缴总金额" width="100" dataIndex="aae058" countType="sum" 
		    				renderer="odin.defaultSumRender" edited="false"/>
			
			<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001" codeType="EZD001" editor="select"  edited="false" />
			<odin:gridColumn header="财务应征应付ID" width="100" dataIndex="ead001" edited="false" hidden="true"/>
			<odin:gridColumn header="足额到账标志" width="150" dataIndex="aae078" codeType="AAE078" 
							editor="select" edited="false"/>
			<odin:gridColumn header="足额到账年月" width="150" dataIndex="aae079"hidden="true" edited="false"/>
			<odin:gridColumn header="核销标志" width="150" dataIndex="aae017" codeType="AAE017" 
							editor="select" hidden="true" edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>

<odin:editgrid  property="account" applyTo="gridDiv_grid1_2" rowDbClick="getChangeInfo"
 autoFill="false" title="单位历史参保信息" width="784" height="220" sm="row">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aab050" />
			<odin:gridDataCol name="aae030" />
			<odin:gridDataCol name="aae031" />
			<odin:gridDataCol name="aab051" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="eac086" />
			<odin:gridDataCol name="aae011" />
			<odin:gridDataCol name="aae036" />
			<odin:gridDataCol name="opseno" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="事件ID" width="70" dataIndex="aaz308" hidden="true" editor="number" edited="false" />
			<odin:gridColumn header="业务类型" width="130" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false" />
			<odin:gridColumn header="险种类型" width="80" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
			<odin:gridColumn header="征收费率" width="180" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
			<odin:gridColumn header="征收方式" width="80" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" />
			<odin:gridColumn header="参保日期" width="70" dataIndex="aab050"   edited="false" />
			<odin:gridColumn header="开始时间" width="70" dataIndex="aae030"   edited="false" />
			<odin:gridColumn header="特殊标志" width="60" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
			<odin:gridColumn header="结束时间" width="70" dataIndex="aae031"   edited="false" />
			<odin:gridColumn header="参保状态" width="70" dataIndex="aab051" codeType="AAB051" editor="select" edited="false" />
			<odin:gridColumn header="是否建账" width="70" dataIndex="eac086" codeType="EAC086" hidden="true" editor="select" edited="false" />
			<odin:gridColumn header="经办人" width="80" dataIndex="aae011"  hidden="true" edited="false" />
			<odin:gridColumn header="经办时间" width="90" dataIndex="aae036" hidden="true" editor="date" format="Y-m-d H:i:s"  edited="false" />
			<odin:gridColumn header="操作日志ID" width="100" hidden="true"
				 isLast="true" dataIndex="opseno" edited="false" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="在职职工导出" id="simpleExpWin" height="160"></odin:window>

<odin:hidden property="aab001_other" />
</odin:base>
</body>
<script>
	Ext.onReady(function(){
	 	Ext.getCmp('mygroupBox1').collapse();
	    Ext.getCmp('mygroupBox6').collapse();
	    Ext.getCmp('mygroupBox3').collapse();
	    Ext.getCmp('mygroupBox4').show();
	    Ext.getCmp('mygroupBox5').show();
	    document.all.aab001_other.value='<%=request.getParameter("orgid")%>';
		var aab001=document.all.aab001_other.value;	
		if(aab001!="null"&&aab001!=""){
		    document.all.aab001.value=aab001;
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetCorpInfoByCodeAction.do?method=getCorpInfoByCode",
							{'aab001':aab001},getCorpInfoSuccess,getCorpInfoFailure);
		}
	});
</script>
</html>
<tags:SysCalControl/>
<tags:SysParam />

