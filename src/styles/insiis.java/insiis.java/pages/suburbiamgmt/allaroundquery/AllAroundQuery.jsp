<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老综合查询</title>
<odin:head/>

<script type="text/javascript" src="AllAroundQuery.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="loadBenefitPayMessageStub.js"></script>
<script type="text/javascript" src="loadRetireMessageStub.js"></script>
<script type="text/javascript" src="loadRetrieAccountInfoStub.js"></script>
<script type="text/javascript" src="findbacksuccessStub.js"></script>
<script type="text/javascript" src="search222personStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<tags:SysParam/>
<odin:hidden property="aac001"/><!-- 人员ID -->	

<odin:tab id="tab" width="100%" height="920" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="退休信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="支付信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="账户信息" id="tab3"></odin:tabItem>	
       <odin:tabItem title="扣回信息" id="tab4"></odin:tabItem>	
       <odin:tabItem title="多重人员信息" id="tab6"></odin:tabItem>	
       <odin:tabItem title="变动记录" id="tab5" isLast="true"></odin:tabItem>	
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="tab1">		
   <tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
   		<table width="98%" align="center" >      
			<tr>
				<td>
				   <odin:groupBox title="退休信息" >
					   	<table width="100%"  cellpadding="0" cellspacing="0" >
					   	<odin:tabLayOut/>
							<tr> 
					    		<odin:dateEdit property="aic162" label="退休时间"  readonly="true" width="143" />
					    		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  readonly="true" width="143"/>
					   			<odin:numberEdit property="aic165" label="个人账户总额" readonly="true" decimalPrecision="2" />
					   		</tr>
					   		<tr> 
					    		<odin:numberEdit property="eic009" label="养老金" readonly="true"  />
					   			<odin:select property="aae116" label="待遇发放状态" readonly="true" codeType="aae116" width="143"/>
					    		<odin:textEdit property="aae013s" label="备注"  readonly="true" />
					   		</tr>
						    <tr>
									   <tags:BasicCorpInfoSimple  />
									   <odin:select property="aac013" label="户口性质"  readonly="true" codeType="AAC013"  />
					    
			  				 </tr>
			  				 <tr>
									   <odin:select property="enc001" label="退休类型"  readonly="true" codeType="ENC001"  />
					  				   <odin:select property="enc010" label="人员类型"  readonly="true" codeType="ENC010"  />
					  				   <odin:textEdit property="aae006" label="地址"  readonly="true" />
			  				 </tr>
					   </table>
					</odin:groupBox>
				</td>
			</tr>	   
			<tr>
				<td>		   
					<odin:groupBox title="支付信息" >
						<table width="100%"  cellpadding="0" cellspacing="0" >
				 		<odin:tabLayOut/>
				 			<tr>
				 		 		<td>
				 		 			<table cellpadding="0" cellspacing="0" width="100%">
					   			 	<odin:tabLayOut/>
					   			 		<tr>
					   						<odin:select property="aae145" label="支付方式" codeType="aae145"  readonly="true" width="143" />
					   						<odin:numberEdit property="counteac046" label="居保发放总额"  readonly="true" />
					   						<odin:numberEdit property="eic013s" label="个帐扣减总额"  readonly="true" />
					   					</tr>
					   				</table>
					   			</td>
					   	 	</tr>
					   	 
					   	
					   		<tr>
					   			<td>	
					   		 		<table id="aaa" cellpadding="0" cellspacing="0" width="100%">
					   			 	<odin:tabLayOut/>
					   			 		<tr>
					   						<odin:select property="aae008" label="发放银行" codeType="aae008" width="143" readonly="true" />
					   						<odin:textEdit property="aae010" label="银行帐号"  readonly="true" />
					   						
					   						<td></td><td></td>
					   					</tr>	
					   				</table>
					   			</td>
					   		</tr>
					   		
					  
					   		
					   	</table>
					</odin:groupBox>
				</td>
			</tr>
			<tr>
				<td>
					<odin:gridSelectColJs name="eae005" codeType="eae005" ></odin:gridSelectColJs>
					<odin:grid property="grid2" title="待遇信息" width="778" height="750" counting="true" grouping="true" groupCol="hz" title="待遇信息" width="770" height="520"    >
					<odin:gridJsonDataModel>
						  <odin:gridDataCol name="aaa036" />
						  <odin:gridDataCol name="aaa037" />  
						  <odin:gridDataCol name="hz" /> 
						  <odin:gridDataCol name="aae041" />
						  <odin:gridDataCol name="aae042" />
						  <odin:gridDataCol name="aae019" />
						  <odin:gridDataCol name="eae005" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>								  
							  <odin:gridColumn  header="项目名称" dataIndex="aaa037" width="120"/>
							  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
							  <odin:gridColumn  header="开始年月" dataIndex="aae041" width="80"/>
							  <odin:gridColumn  header="结束年月" dataIndex="aae042" width="80"/>
							  <odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" edited="false" countType="sum" decimalPrecision="2" renderer="defaultSumRender" width="80" />
							  <odin:gridColumn  header="统筹类型" dataIndex="eae005" editor="select" edited="false" codeType="eae005" width="80" />
							  <odin:gridColumn  header="备注" dataIndex="aae013" width="180" isLast="true"/>
				  	
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					        data:[]
					    }
					</odin:gridJsonData>		
					</odin:grid>
				</td>
			</tr>
   		</table>
   </odin:tabCont>	
		
		
   <odin:tabCont itemIndex="tab2" className="">
   		<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="eaz999" codeType="EAZ999" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid3" title="支付信息" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  							<odin:gridDataCol name="eaz047" />
  							<odin:gridDataCol name="aae002" />
  							<odin:gridDataCol name="eac064" />
  							<odin:gridDataCol name="eac046" />
  							<odin:gridDataCol name="eic013" />
 							<odin:gridDataCol name="aae145" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae010" />
  							<odin:gridDataCol name="eaz999" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  	<odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="80" hidden="true"/>
						  	<odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
						  	<odin:gridColumn  header="个人账户支出" dataIndex="eic013" width="100"/>
						  	<odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="发放银行" dataIndex="aae008" codeType="AAE008" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="150" />
						<odin:gridColumn  header="收支方式" dataIndex="eaz999"  isLast="true" codeType="EAZ999" editor="select"  edited="false" width="80" />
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
	   				<odin:editgrid property="grid4" title="参保帐户信息" width="778" height="250" autoFill="false">	
						<odin:gridJsonDataModel>
						  <odin:gridDataCol name="aae001" />   
						  <odin:gridDataCol name="lastyearmoney"/> 
						  <odin:gridDataCol name="lastyearaccrual"/>  
						  <odin:gridDataCol name="lastyearpersonaccrual"/>
						  <odin:gridDataCol name="lateryearmoney"/>
						  <odin:gridDataCol name="lateryearpersonmoney" />   
						  <odin:gridDataCol name="eia001"/> 
						  <odin:gridDataCol name="eac038" isLast="true" />  
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  <odin:gridRowNumColumn />
						  <odin:gridColumn  header="年度" width="50" dataIndex="aae001" />
						  <odin:gridColumn  header="上年末累计储存额" width="110" dataIndex="lastyearmoney" />
						  <odin:gridColumn  header="上年末累计储存额本年利息" width="160" dataIndex="lastyearaccrual" />
						  <odin:gridColumn  header="本年本金" width="60" dataIndex="lastyearpersonaccrual" />
						  <odin:gridColumn  header="本年本金利息" width="80" dataIndex="lateryearmoney"/>
						  <odin:gridColumn  header="本年末累计储存额" width="110" dataIndex="lateryearpersonmoney"/>
						  <odin:gridColumn  header="本年末累计储存额(利息部分)" width="150" dataIndex="thisyearmoney"/>
						  <odin:gridColumn  header="记账利率" width="60" dataIndex="eia001"/> 
						  <odin:gridColumn  header="结息截至年月" width="80" dataIndex="eac038" isLast="true"/>
						</odin:gridColumnModel>
						<odin:gridJsonData>
							{
						        data:[]
						    }
						</odin:gridJsonData>		
					</odin:editgrid>
   				</td>
   			</tr>	
			<tr>
				<td>
					<odin:grid property="grid5" title="享受人员账户信息" width="778" height="250" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aae001" />
						<odin:gridDataCol name="aic200" />
						<odin:gridDataCol name="aic201" /> 
						<odin:gridDataCol name="aic340" /> 
						<odin:gridDataCol name="aic202" />
						<odin:gridDataCol name="total" />  
						<odin:gridDataCol name="eia001" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	 <odin:gridColumn  header="年度" dataIndex="aae001" width="80"/>
  						 <odin:gridColumn  header="年初帐户存储额" dataIndex="aic200" width="100"/>
  						 <odin:gridColumn  header="本年帐户利息" dataIndex="aic201" width="90"/>
  						 <odin:gridColumn  header="本年帐户支出" dataIndex="aic340" width="90"/>
  						 <odin:gridColumn  header="年帐户支出额产生的利息" dataIndex="aic202" width="150"/>
  						 <odin:gridColumn  header="本年末帐户储存额" dataIndex="total" width="120"/>
  						 <odin:gridColumn  header="记帐利率" dataIndex="eia001" width="80" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					        data:[]
					    }
					</odin:gridJsonData>		
					</odin:grid>
				</td>
			</tr>
		</table>
   </odin:tabCont>
   
     <odin:tabCont itemIndex="tab4" className="">
   		<table width="98%" align="center">
  			<tr>
				<td>
				   <odin:groupBox title="扣回信息" >
					   	<table width="100%"  cellpadding="0" cellspacing="0" >
					   	<odin:tabLayOut/>
					   		<tr> 
					    		<odin:textEdit property="aaa036" label="待遇项目代码" readonly="true"  />				    	
					    		<odin:numberEdit property="aae019" label="当前扣发总额" readonly="true"  />
					   		</tr>
					   </table>
					</odin:groupBox>
				</td>
			</tr>
 
			<tr>
				<td>
					<odin:grid property="grid6" title="扣回信息" width="778" height="250" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aae002" />
						<odin:gridDataCol name="aae019" />
						<odin:gridDataCol name="aaz308" /> 	 
						<odin:gridDataCol name="aae013" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	 <odin:gridColumn  header="年度" dataIndex="aae002" width="80"/>
  						 <odin:gridColumn  header="金额" dataIndex="aae019" width="100"/>
  						 <odin:gridColumn  header="事件" dataIndex="aaz308" width="120"/>		
  						 <odin:gridColumn  header="备注" dataIndex="aae013" width="120" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					        data:[]
					    }
					</odin:gridJsonData>		
					</odin:grid>
				</td>
			</tr>
		</table>
   </odin:tabCont>
   
   		
   <odin:tabCont itemIndex="tab5" className="">
   		<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="eac059" codeType="EAC059" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="eac060" codeType="EAC060" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid9" title="变动记录"  width="778" height="410"  >
						<odin:gridJsonDataModel >							
  							<odin:gridDataCol name="aae002" />
  							<odin:gridDataCol name="eac059" />
  							<odin:gridDataCol name="eac060" />
 							<odin:gridDataCol name="eac061" />
  							<odin:gridDataCol name="aae013" isLast="true"/>						
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>					 
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="待遇变动类型" dataIndex="eac059" width="200" codeType="EAC059" editor="select"/>
						  	<odin:gridColumn  header="待遇变动原因" dataIndex="eac060" width="150" codeType="EAC060" editor="select"/>
						  	<odin:gridColumn  header="待遇变动年月" dataIndex="eac061"  width="150"/>
						  	<odin:gridColumn  header="备注" dataIndex="aae013"  width="150" isLast="true"/>			  	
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


   <odin:tabCont itemIndex="tab6" className="">
<table width="98%" align="center">
			<tr>
				<td>			
					<odin:gridSelectColJs name="enc001" codeType="ENC001" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid14" title="历史申报时间" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410"  >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  							<odin:gridDataCol name="aac001" />
  							<odin:gridDataCol name="aae007" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae009" />
 							<odin:gridDataCol name="enc001" />
  							<odin:gridDataCol name="aae036" />
  							<odin:gridDataCol name="aae011" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  	<odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
						  	<odin:gridColumn  header="开始年月" dataIndex="aae007" width="100"/>
						  	<odin:gridColumn  header="终止年月" dataIndex="aae008" width="100"/>
						  	<odin:gridColumn  header="申报时间月份和" dataIndex="aae009" width="100"/>
						  	<odin:gridColumn  header="退休人员类别" dataIndex="enc001" codeType="ENC001" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="经办时间" dataIndex="aae036"  edited="false" width="200"/>
						  	<odin:gridColumn  header="经办人" dataIndex="aae011" width="150" isLast="true"/>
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

