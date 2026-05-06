<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保单位查询</title>
<odin:head/>

<script type="text/javascript" src="OrganizationQuery.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:hidden property="aaz001"/><!-- 单位ID -->		

<odin:tab id="tab" width="100%" height="550" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="在职人员列表" id="tab2"></odin:tabItem>
       <odin:tabItem title="退休人员列表" id="tab3" isLast="true"></odin:tabItem>	
   </odin:tabModel>
     
   <odin:tabCont itemIndex="tab1" className="tab1">
   	   <table width="98%" align="center" >      
		<tr>
			<td colspan="2">
				<odin:groupBox title="查询条件">
					<table cellpadding="0" cellspacing="0" width="98%">
			   		<odin:tabLayOut/>
			   			<tr>
			   				<odin:select property="eab009n" label="所属乡镇" codeType="EAB009N"/>
			   				<odin:textEdit property="eab001n" label="单位编码" />
			   				<td>
								<odin:button text="查 询" handler="doQuery"/>
							</td>
			   			</tr>
			   		</table>
			   	</odin:groupBox>		
			</td>
		</tr>
		<tr>
			<td width="330" align="left" valign="top">
				<odin:gridWithPagingTool property="queryList" title="单位列表" sm="row" rowClick="doClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
					width="300" height="380" url="/common/pageQueryAction.do?method=query" >
					<odin:gridJsonDataModel root="data" totalProperty="totalCount">
						<odin:gridDataCol name="aaz001"/>
						<odin:gridDataCol name="eab001"/>
	  					<odin:gridDataCol name="aae044" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
						<odin:gridRowNumColumn/>
						<odin:gridColumn  header="" dataIndex="aaz001" width="70" hidden="true"/>
						<odin:gridColumn  header="单位编码" dataIndex="eab001" width="70" edited="false"/>
						<odin:gridColumn  header="单位名称" dataIndex="aae044" width="180" edited="false" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
							'totalCount':0,
		 					'data':[]	
						}
					</odin:gridJsonData>
				</odin:gridWithPagingTool>
			</td>			
			<td align="left" width="450" valign="top">
				<odin:groupBox title="基本信息" >
				   	<table width="400" height="350" cellpadding="0" cellspacing="0" >
				   	<odin:tabLayOut/>
						<tr> 
							<odin:textEdit property="eab001" label="单位编码" readonly="true"/>	
				    	</tr>
				   		<tr>
				    		<odin:textEdit property="aae044" label="单位名称" readonly="true" colspan="4" size="72"/>
				   		</tr>
				   		<tr>
				   		 	<odin:select property="aab019" label="单位类型" codeType="AAB019" readonly="true"/>	
				   			<odin:select property="aaz313" label="所属乡镇" codeType="EAB009N" readonly="true"/>
				   		</tr>
				   		<tr>
							<odin:textEdit property="aae004" label="联系人"  readonly="true" />
							<odin:textEdit property="aae005" label="联系电话"  readonly="true"/>
						</tr>
						<tr>
							<odin:textEdit property="aae006" label="地址"  readonly="true" colspan="4" size="72"/>
						</tr>
				   </table>
				</odin:groupBox>
			</td>
		</tr>
	   </table>
   </odin:tabCont>		
   
   <odin:tabCont itemIndex="tab2" className="">		
   		<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
					<odin:gridSelectColJs name="aac008" codeType="aac008" ></odin:gridSelectColJs>  
		
					<odin:toolBar property="myToolBar">
 						<odin:fill></odin:fill>	
 						<odin:separator/>
 						<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 	
					</odin:toolBar>

					<odin:gridWithPagingTool property="grid1" title="在职人员列表" topToolBar="myToolBar" sm="row" rowDbClick="doDbClick1" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
							<odin:gridDataCol name="aac001"/>
							<odin:gridDataCol name="eac001"/>
		  					<odin:gridDataCol name="aac003"/>
		  					<odin:gridDataCol name="aac004"/>
		  					<odin:gridDataCol name="aae135"/>
		  					<odin:gridDataCol name="aac006"/>
		  					<odin:gridDataCol name="aac008"/>
		  					<odin:gridDataCol name="aae058"/>
		  					<odin:gridDataCol name="eae046"/>
		  					<odin:gridDataCol name="aae006"/>
		  					<odin:gridDataCol name="aae013" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
							<odin:gridRowNumColumn/>
							<odin:gridColumn  header="" dataIndex="aac001" width="70" hidden="true" edited="false"/>
							<odin:gridColumn  header="社保编码" dataIndex="eac001" width="90" edited="false"/>
							<odin:gridColumn  header="姓名" dataIndex="aac003" width="70" edited="false"/>
							<odin:gridColumn  header="性别" dataIndex="aac004" width="50" editor="select" codeType="AAC004" edited="false"/>
							<odin:gridColumn  header="证件号码" dataIndex="aae135" width="120" edited="false"/>
							<odin:gridColumn  header="出生日期" dataIndex="aac006" width="70" edited="false"/>
							<odin:gridColumn  header="参保状态" dataIndex="aac008" width="70" editor="select" codeType="AAC008" edited="false"/>	
							<odin:gridColumn  header="缴费金额" dataIndex="aae058" width="80" edited="false"/>
							<odin:gridColumn  header="缴费时间" dataIndex="eae046" width="80" edited="false"/>
							<odin:gridColumn  header="地址" dataIndex="aae006" width="140" edited="false"/>
							<odin:gridColumn  header="备注" dataIndex="aae013" width="100" edited="false" isLast="true"/>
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
					<odin:gridSelectColJs name="aac004s" codeType="aac004" ></odin:gridSelectColJs>  
					<odin:gridSelectColJs name="aic161s" codeType="aic161" ></odin:gridSelectColJs>  
					<odin:gridSelectColJs name="aae116s" codeType="aae116" ></odin:gridSelectColJs>
				
					<odin:gridWithPagingTool property="grid2" title="退休人员列表" sm="row" rowDbClick="doDbClick2" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
							<odin:gridDataCol name="aac001s"/>
							<odin:gridDataCol name="eac001s"/>
		  					<odin:gridDataCol name="aac003s"/>
		  					<odin:gridDataCol name="aac004s"/>
		  					<odin:gridDataCol name="aae135s"/>
		  					<odin:gridDataCol name="aac006s"/>
		  					<odin:gridDataCol name="aic161s" />
			  				<odin:gridDataCol name="aic162s" />
			  				<odin:gridDataCol name="eae007s" />
			  				<odin:gridDataCol name="aae116s" />
			  				<odin:gridDataCol name="aae005s"/>
		  					<odin:gridDataCol name="aae007s"/>
		  					<odin:gridDataCol name="aae006s"/>
		  					<odin:gridDataCol name="aae013s" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
							<odin:gridRowNumColumn/>
							<odin:gridColumn  header="" dataIndex="aac001s" width="70" hidden="true" edited="false"/>
							<odin:gridColumn  header="社保编码" dataIndex="eac001s" width="70" edited="false"/>
							<odin:gridColumn  header="姓名" dataIndex="aac003s" width="70" edited="false"/>
							<odin:gridColumn  header="性别" dataIndex="aac004s" width="50" editor="select" codeType="AAC004" edited="false"/>
							<odin:gridColumn  header="证件号码" dataIndex="aae135s" width="120" edited="false"/>
							<odin:gridColumn  header="出生日期" dataIndex="aac006s" width="70" edited="false"/>
							<odin:gridColumn  header="退休类别" dataIndex="aic161s" editor="select" codeType="AIC161" width="80"/>
							<odin:gridColumn  header="退休日期" dataIndex="aic162s" width="70"/>
							<odin:gridColumn  header="享受开始年月" dataIndex="eae007s" width="80"/>
							<odin:gridColumn  header="待遇发放状态" dataIndex="aae116s" editor="select" codeType="aae116" width="90"/>
							<odin:gridColumn  header="联系电话" dataIndex="aae005s" width="90" edited="false"/>
							<odin:gridColumn  header="邮政编码" dataIndex="aae007s" width="70" edited="false"/>
							<odin:gridColumn  header="地址" dataIndex="aae006s" width="140" edited="false"/>
							<odin:gridColumn  header="备注" dataIndex="aae013s" width="100" edited="false" isLast="true"/>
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

