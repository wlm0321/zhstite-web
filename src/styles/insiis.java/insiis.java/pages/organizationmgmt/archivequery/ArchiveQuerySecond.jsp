<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<script type="text/javascript" src="ArchiveQuerySecond.js"></script>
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
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<!--<odin:window src="/pages/organizationmgmt/archivequery/personadd.jsp" title="人员增加信息" id="addPerson"  width="510" height="410"></odin:window>-->
<tags:BasicExcelReadAndExp/>
	<odin:tab id="tab" width="100%" height="650" tabchange="beforeTabChange">
		<odin:tabModel>
			<odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
			<odin:tabItem title="参保信息" id="tab2"></odin:tabItem>
			<odin:tabItem title="在职职工" id="tab3"></odin:tabItem>
			<odin:tabItem title="双缴双保职工" id="tab4"></odin:tabItem>
			<odin:tabItem title="退休职工" id="tab5"></odin:tabItem>
			<odin:tabItem title="单位缴费(财务)信息" id="tab6" isLast="true"></odin:tabItem>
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
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab3" className="">
			<table>
				<tr>
					<td>
					<iframe frameborder='0' id="iframe" width='784' height='600'></iframe>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab4" className="">
			<table>
				<tr>
					<td>
					<iframe frameborder='0' id="iframe2" width='784' height='600'></iframe>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab5" className="">
			<table>
				<tr>
					<td>
					<iframe frameborder='0' id="iframe1" width='784' height='600'></iframe>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab6" className="">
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
		width="782" height="250" autoFill="false" sm="row" rowDbClick="getChangeInfo">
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

<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead136" codeType="EAD136"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>	
<odin:editgrid property="grid4" applyTo="gridDiv_grid4" title="单位缴费(财务)信息" sm="row" 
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

<odin:editgrid  property="account" applyTo="gridDiv_grid1_2" rowDbClick="getChangeInfo"
 autoFill="false" title="单位历史参保信息" width="784" height="250" sm="row">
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

