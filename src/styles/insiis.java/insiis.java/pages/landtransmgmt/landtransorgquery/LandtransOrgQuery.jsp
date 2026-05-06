<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土保单位综合查询</title>
<odin:head/>

<script type="text/javascript" src="LandtransOrgQuery.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="getOrgBasicStub.js"></script>
<script type="text/javascript" src="getNumStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:hidden property="aaz001_all"/><!-- 组织ID -->	

<odin:tab id="tab" width="100%" height="550" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="单位信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="在保人员" id="tab2"></odin:tabItem>
       <odin:tabItem title="支付人员" id="tab3" isLast="true"></odin:tabItem>	
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1" className="tab1">
   	   <table width="98%" align="center" >      
		<tr>
			<td>
			   <odin:groupBox title="基本信息" >
				   <table width="100%"  cellpadding="0" cellspacing="0" >
				   <odin:tabLayOut/>
						<tr>
							<odin:select property="eab009" label="镇街" codeType="EAB009" onchange="queryOrg"/>
							<odin:select property="aaz001" label="单位" size="72" colspan="4" onchange="queryBasic"/>
						</tr>
						<tr> 
				    		<odin:textEdit property="eab001" label="单位编码" readonly="true" />
							<odin:textEdit property="aae044" label="单位名称" readonly="true" size="72" colspan="4" />
							
				    	</tr>	
				   		<tr> 
				    		<odin:hidden property="aae045"/>
				    		<odin:textEdit property="aae041" label="参保时间" readonly="true"/>
							<odin:textEdit property="aae004" label="联系人" readonly="true" />
							<odin:textEdit property="aae005" label="联系电话" readonly="true" />
						</tr>
				   </table>
				</odin:groupBox>
			</td>
		</tr>
		   
		<tr>
			<td>
				<odin:groupBox title="人数统计" >
				   <table width="100%"  cellpadding="0" cellspacing="0" >
				   <odin:tabLayOut/>
						<tr> 
				    		<odin:textEdit property="num1" label="在保人数" readonly="true" />
							<odin:textEdit property="num2" label="退休人数" readonly="true" />
				    		<odin:textEdit property="num3" label="总人数" readonly="true" />
				    	</tr>	
				   		<tr> 
				    		<odin:textEdit property="num4" label="在保终止" readonly="true"/>
							<odin:textEdit property="num5" label="退休暂停" readonly="true" />
							<odin:textEdit property="num6" label="退休终止" readonly="true" />
						</tr>
				   </table>
				</odin:groupBox>
			</td>
		</tr>
	</table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2" className="">		
   		<table width="98%" align="center" >      
			<tr>
				<td>
					   	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
						
						<odin:toolBar property="myToolBar1">
 							<odin:fill></odin:fill>
 							<odin:buttonForToolBar text="全部导出" handler="expPersonInsuInfo" isLast="true"></odin:buttonForToolBar> 	
						</odin:toolBar>
						
						<odin:gridWithPagingTool property="grid1" title="在保人员" topToolBar="myToolBar1" isFirstLoadData="false" autoFill="false" forceNoScroll="false" pageSize="50"
							width="782" height="400" url="/com/insigma/siis/local/module/landtransmgmt/landtransorgquery/SearchInsInfoAction.do?method=searchInsInfo">
						<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
							<odin:gridDataCol name="aac001"></odin:gridDataCol>
							<odin:gridDataCol name="eac001"></odin:gridDataCol>
							<odin:gridDataCol name="aae135"></odin:gridDataCol>
							<odin:gridDataCol name="aac003"></odin:gridDataCol>
							<odin:gridDataCol name="aac004"></odin:gridDataCol>
							<odin:gridDataCol name="aac006"></odin:gridDataCol>
							<odin:gridDataCol name="aae041"></odin:gridDataCol>
							<odin:gridDataCol name="aaz289" isLast="true"></odin:gridDataCol>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
							<odin:gridRowNumColumn></odin:gridRowNumColumn>
							<odin:gridColumn id="yes" dataIndex="aac001" hidden="true"></odin:gridColumn>
							<odin:gridColumn dataIndex="eac001" header="社保编码" width="80"></odin:gridColumn>
							<odin:gridColumn dataIndex="aae135" header="身份证" width="150"></odin:gridColumn>
							<odin:gridColumn dataIndex="aac003" header="姓名" width="60"></odin:gridColumn>
							<odin:gridColumn dataIndex="aac004" header="性别" width="40" editor="select"></odin:gridColumn>
							<odin:gridColumn dataIndex="aac006" header="出生日期" width="60" hidden="true"></odin:gridColumn>
							<odin:gridColumn dataIndex="aae041" header="参保时间" width="60"></odin:gridColumn>
							<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="100" editor="select" isLast="true"></odin:gridColumn>
						</odin:gridColumnModel>
						<odin:gridJsonData>
							{
								'totalCount':0,
			 					'data':[]	
							}
						</odin:gridJsonData>
						</odin:gridWithPagingTool>
				</td>
			</tr>	   			
   		</table>
   </odin:tabCont>	
		
		
   <odin:tabCont itemIndex="tab3" className="">
   		<table width="98%" align="center">
			<tr>
				<td>
						<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="eac070" codeType="EAC070"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
						
						<odin:toolBar property="myToolBar2">
 							<odin:fill></odin:fill>
 							<odin:buttonForToolBar text="全部导出" handler="expPersonRetireInfo" isLast="true"></odin:buttonForToolBar> 	
						</odin:toolBar>
						
						<odin:gridWithPagingTool property="grid2" title="退休人员" topToolBar="myToolBar2" isFirstLoadData="false" autoFill="false" forceNoScroll="false" pageSize="50"
							width="782" height="400" url="/com/insigma/siis/local/module/landtransmgmt/landtransorgquery/SearchRetireInfoAction.do?method=searchRetireInfo">
						<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
							<odin:gridDataCol name="aac001"></odin:gridDataCol>
							<odin:gridDataCol name="eac001"></odin:gridDataCol>
							<odin:gridDataCol name="aae135"></odin:gridDataCol>
							<odin:gridDataCol name="aac003"></odin:gridDataCol>
							<odin:gridDataCol name="aac004"></odin:gridDataCol>
							<odin:gridDataCol name="aac006"></odin:gridDataCol>
							<odin:gridDataCol name="aae041"></odin:gridDataCol>
							<odin:gridDataCol name="aaz289"></odin:gridDataCol>
							<odin:gridDataCol name="eae007"></odin:gridDataCol>
							<odin:gridDataCol name="aae010" isLast="true"></odin:gridDataCol>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
							<odin:gridRowNumColumn></odin:gridRowNumColumn>
							<odin:gridColumn id="yes" dataIndex="aac001" hidden="true"></odin:gridColumn>
							<odin:gridColumn dataIndex="eac001" header="社保编码" width="80"></odin:gridColumn>
							<odin:gridColumn dataIndex="aae135" header="身份证" width="150"></odin:gridColumn>
							<odin:gridColumn dataIndex="aac003" header="姓名" width="60"></odin:gridColumn>
							<odin:gridColumn dataIndex="aac004" header="性别" width="40" editor="select"></odin:gridColumn>
							<odin:gridColumn dataIndex="aac006" header="出生日期" width="60" hidden="true"></odin:gridColumn>
							<odin:gridColumn dataIndex="aae041" header="参保时间" width="60"></odin:gridColumn>
							<odin:gridColumn dataIndex="aaz289" header="缴费档次" width="100" editor="select"></odin:gridColumn>
							<odin:gridColumn dataIndex="eae007" header="待遇开始" width="60"></odin:gridColumn>
							<odin:gridColumn dataIndex="aae010" header="银行账户" width="200"  isLast="true"></odin:gridColumn>
						</odin:gridColumnModel>
						<odin:gridJsonData>
							{
								'totalCount':0,
			 					'data':[]	
							}
						</odin:gridJsonData>
						</odin:gridWithPagingTool>
				</td>
			</tr>
		</table>
   </odin:tabCont>
   
   
   
</odin:tab>    
   
</odin:base>
</body>
</html>

