<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
</head>
<body>
<script type="text/javascript" src="OrgArchiveQuery.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getAb02InfoStub.js"></script>
<script type="text/javascript" src="getInsureTypeStub.js"></script>
<script type="text/javascript" src="getOrgFundAb10InfoStub.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="getRetireInfoStub.js"></script>
<odin:base>
<tags:BasicExcelReadAndExp/>
	<odin:tab id="tab" width="100%" height="600" tabchange="beforeTabChange">
		<odin:tabModel>
			<odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
			<odin:tabItem title="险种信息" id="tab2"></odin:tabItem>
			<odin:tabItem title="在职职工" id="tab3"></odin:tabItem>
			<odin:tabItem title="退休职工" id="tab4"></odin:tabItem>
			<odin:tabItem title="缴费信息" id="tab5" isLast="true"></odin:tabItem>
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
							label="&nbsp;&nbsp;&nbsp;&nbsp;单位住所" readonly="true" />
						<odin:select property="aaa149" label="行业风险类别" codeType="AAA149"
							readonly="true" />
						<odin:textEdit property="aab030" readonly="true"
							label="&nbsp;&nbsp;&nbsp;&nbsp;税号" />
					</tr>
					<tr>
						<odin:select property="aab019" label="单位类型" readonly="true"
							codeType="AAB019" />
						<odin:select property="aab020" label="&nbsp;&nbsp;&nbsp;经济类型"
							codeType="AAB020" readonly="true" />
						<odin:select property="aab023" label="主管部门" codeType="AAB023"
							readonly="true" />
					</tr>
					<tr>
						<odin:textEdit property="aae007" label="邮编" readonly="true" />
						<odin:textEdit property="aae053" label="组织机构代码" readonly="true" />
						<odin:select property="aab021" label="隶属关系" codeType="AAB021"
							readonly="true" />
					</tr>
					<tr>
						<odin:select property="eab014" label="单位属性" codeType="EAB014"
							value="0" readonly="true" />
						<odin:select property="aab022" label="所属行业" codeType="AAB022"
							readonly="true" />
						<odin:select property="aaa148" label="特殊企业类别" codeType="AAA148"
							readonly="true" />
					</tr>
					<tr>
					  	<odin:select property="eab009" label="&nbsp;&nbsp;&nbsp;所属乡镇" codeType="EAB009" readonly="true" />
					  	<odin:select property="aab454" label="&nbsp;&nbsp;&nbsp;&nbsp;征收标记" readonly="true" codeType="AAB454"/>
					  	<odin:textEdit property="aae013" readonly="true" label="&nbsp;&nbsp;&nbsp;&nbsp;备注" />
					</tr>
				</table>
			</odin:groupBox>
			<odin:groupBox title="工商登记执照信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:select property="aab006" label="&nbsp;执照种类"
							codeType="AAB006" width="130" readonly="true" />
						<odin:textEdit property="aab007" label="&nbsp;执照号码" width="130"
							readonly="true" />
						<odin:dateEdit property="aab008" label="&nbsp;发照日期" width="130"
							readonly="true" />
						<odin:textEdit property="aab009" label="&nbsp;有效期限" width="130"
							maxlength="3" value="10" readonly="true" />
					</tr>
				</table>
			</odin:groupBox>
			<odin:groupBox title="批准成立信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:select codeType="AAE048" property="aae048" label="&nbsp;批准部门"
							width="130" readonly="true" />
						<odin:dateEdit property="aae049" label="&nbsp;批准日期" width="130"
							readonly="true" />
						<odin:textEdit property="aae051" label="&nbsp;批准文号" width="130"
							readonly="true" />
						<odin:dateEdit property="aae047" label="&nbsp;成立日期"
							width="130" readonly="true" />
					</tr>
				</table>
			</odin:groupBox>
			<odin:groupBox title="法人信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:textEdit property="aae045" label="&nbsp;&nbsp;&nbsp;姓名"
							readonly="true" width="200" />
						<odin:textEdit property="aae046" label="身份证号" width="200"
							readonly="true" />
						<odin:textEdit property="aae005_faren" label="&nbsp;&nbsp;电话"
							width="200" readonly="true" />
					</tr>
				</table>
			</odin:groupBox>
			<odin:groupBox title="缴费专管员信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<tr>
						<odin:textEdit property="aae004_zhuan"
							label="&nbsp;&nbsp;&nbsp;姓名" width="200" readonly="true" />
						<odin:textEdit property="eaz072" label="所在部门" width="200"
							readonly="true" />
						<odin:textEdit property="aae005_zhuan" label="&nbsp;&nbsp;电话"
							width="200" readonly="true" />
					</tr>
				</table>
				</odin:groupBox>
			<odin:groupBox title="主从单位信息">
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
		</odin:tabCont>
		<odin:tabCont itemIndex="tab2" className="">
			<table>
				<tr>
					<td>
					<div id="gridDiv_grid1"></div>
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
	              <td> <odin:select property="aae116" label="待遇发放状态" codeType="AAE116" value="0"/></td>
	              <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
	               <td><odin:button text="查询"  handler="searchRetireInfo"/></td>           
	           </tr>
            </table>
		    <table>
				<tr>
					<td>
					<div id="gridDiv_grid2"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>
		<odin:tabCont itemIndex="tab5" className="">
           <odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140two" label="险种"  size="13" codeType="AAE140"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae002start" label="费款所属期" format="Ym"  size="10"/>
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
		<table>
				<tr>
					<td>
					<div id="gridDiv_grid3"></div>
					</td>
				</tr>
			</table>
		</odin:tabCont>
</odin:tab>
	<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="aab033"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab453" codeType="aab453"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab051" codeType="AAB051"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac031" codeType="AAC031"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aic161" codeType="AIC161"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>

	<odin:editgrid property="grid1" applyTo="gridDiv_grid1" title="险种信息"
		width="782" height="240" autoFill="false">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aab051" />
			<odin:gridDataCol name="aab453" />
			<odin:gridDataCol name="eab023" />
			<odin:gridDataCol name="eab015" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="险种类型" width="120" dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
			<odin:gridColumn header="征收方式" width="100" dataIndex="aab033" codeType="AAB033" editor="select" edited="false" />
			<odin:gridColumn header="征收费率" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
			<odin:gridColumn header="参保状态" width="140" dataIndex="aab051" codeType="AAB051" editor="select" edited="false" />
			<odin:gridColumn header="缴费周期" width="80" dataIndex="aab453" codeType="AAB453" editor="select" edited="false" />
			<odin:gridColumn header="核定人数" width="80" dataIndex="eab023" edited="false" />
			<odin:gridColumn header="工伤浮动费率" width="80" dataIndex="eab015" editor="number" isLast="true" edited="false" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:toolBar property="grid2ToolBar">
	  <odin:separator />
	  <odin:fill></odin:fill>  
	  <odin:separator />
	  <odin:buttonForToolBar text="导出EXCEL" handler="excelOrgRetireEmployee" isLast="true"></odin:buttonForToolBar>  
	</odin:toolBar>    

<odin:editgrid property="grid2" applyTo="gridDiv_grid2" counting="true" grouping="true" groupCol="aae140"  title="退休职工信息" topBarId="grid5ToolBar"
		width="784" height="458" autoFill="false">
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
		<odin:gridColumn id="yes" header="序号" width="50"
				dataIndex="id" edited="false"  />
			<odin:gridColumn  header="社保编号" width="80"
				dataIndex="eac001" edited="false" />
			<odin:gridColumn header="人员ID" width="80" dataIndex="aac001"
				edited="false" hidden="true"/>
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003"
				edited="false" />
			<odin:gridColumn header="身份证号码" width="130" dataIndex="aae135"
				edited="false"/>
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
			<odin:gridColumn header="退休工资" width="100" dataIndex="aae019"
				edited="false" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
<odin:editgrid property="grid3" applyTo="gridDiv_grid3" title="单位缴费信息" 
		width="784" height="458" autoFill="false">
	<odin:gridJsonDataModel>
		    <odin:gridDataCol name="year"/>
		    <odin:gridDataCol name="aae002"/>
		    <odin:gridDataCol name="aaa121"/>
		    <odin:gridDataCol name="aae140"/>
		    <odin:gridDataCol name="aae078"/>
		    <odin:gridDataCol name="eaz058"/>
			<odin:gridDataCol name="aab033"/>
			<odin:gridDataCol name="aab084"/>
			<odin:gridDataCol name="aab119"/>
			<odin:gridDataCol name="aae020"/>
			<odin:gridDataCol name="aae022"/>
			<odin:gridDataCol name="aae024" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn id="yes" header="年度" width="100" hidden="true"
				dataIndex="year" edited="false"/>	
			<odin:gridColumn header="缴费时间" width="100" dataIndex="aae002"
				edited="false"/>
            <odin:gridColumn header="业务类型" width="100" dataIndex="aaa121"  codeType="AAA121" editor="select"
				edited="false"/>	
		    <odin:gridColumn  header="险种类型" width="100" editor="select" codeType="AAE140"
				dataIndex="aae140" edited="false"/>	
			<odin:gridColumn header="足额到账标志" width="150" dataIndex="aae078"  codeType="AAE078" editor="select"
				edited="false"/>
			<odin:gridColumn id="yes" header="缴费结算单ID" width="100" hidden="true"
				dataIndex="eaz058" edited="false"/>									
			<odin:gridColumn  header="征收方式" width="100" editor="select" codeType="AAB033"
				dataIndex="aab033" edited="false"/>
			<odin:gridColumn header="职工工资总额" width="100" countType="sum" summaryRenderer="odin.defaultSumRender" dataIndex="aab084"
				edited="false" />
			<odin:gridColumn header="应征人数" width="100" dataIndex="aab119" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false" />
			<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" 
				edited="false"  isLast="true"/>

		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

