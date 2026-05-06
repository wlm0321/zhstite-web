<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土地流转综合查询</title>
<odin:head/>

<script type="text/javascript" src="AllAroundQuery.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="loadBenefitPayMessageStub.js"></script>
<script type="text/javascript" src="loadRetireMessageStub.js"></script>
<script type="text/javascript" src="loadRetrieAccountInfoStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:hidden property="aac001"/><!-- 人员ID -->	

<odin:tab id="tab" width="100%" height="550" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="退休信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="支付信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="账户信息" id="tab4" isLast="true"></odin:tabItem>		
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1" className="tab1">
       <tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
   	   <table width="98%" align="center" >      
		<tr>
			<td>
			   <odin:groupBox title="基本信息" >
				   <table width="100%"  cellpadding="0" cellspacing="0" >
				   <odin:tabLayOut/>
				   		<tr> 
							<odin:textEdit property="eab001" label="单位编码" readonly="true"/>	
		    				<odin:textEdit property="aae044" label="单位名称" colspan="4" size="78" readonly="true"/>
		   				</tr>
						<tr> 
				    		<odin:textEdit property="aac033" label="土地流转时间" readonly="true" />
							<odin:dateEdit property="aae036" label="申报时间" readonly="true" format="Ym" />
				    		<odin:select property="eac070" label="享受待遇状态" codeType="eac070" readonly="true" />
				    	</tr>	
				   		<tr> 
				    		<odin:select property="aac008" label="人员参保状态" codeType="aac008" readonly="true"/>
							<odin:select property="aaz289" label="缴费档次" codeType="aaz289" readonly="true" />
							<odin:numberEdit property="aaa041" label="缴费总额" readonly="true" />
						</tr>
						<tr>
							<odin:textEdit property="aae005" label="联系电话"  readonly="true"/>
							<odin:textEdit property="aae007" label="邮政编码"  readonly="true" />
							<odin:textEdit property="aae006" label="地址"  readonly="true"/> 
						</tr>
						<tr>
							<odin:textEdit property="aae013" label="备注" colspan="4" width="408"  readonly="true"/>
						</tr>
				   </table>
				</odin:groupBox>
			</td>
		</tr>
		   
		<tr>
			<td>
				<odin:gridSelectColJs name="aae078" codeType="aae078" ></odin:gridSelectColJs> 
		   		<odin:gridSelectColJs name="aaa115" codeType="aaa115" ></odin:gridSelectColJs> 
		   		<odin:editgrid  property="grid1" title="缴费信息" autoFill="false"  width="773" height="170" >
					<odin:gridJsonDataModel>
					  	<odin:gridDataCol name="aae002"/>
					  	<odin:gridDataCol name="aae003"/>	
					  	<odin:gridDataCol name="aae078"/>
					  	<odin:gridDataCol name="aae180"/>
					  	<odin:gridDataCol name="eac003"/>
					  	<odin:gridDataCol name="aae058"/>
					  	<odin:gridDataCol name="aae020"/>
					  	<odin:gridDataCol name="aae022"/>
					  	<odin:gridDataCol name="aae021"/>
					  	<odin:gridDataCol name="aae023"/>	
					  	<odin:gridDataCol name="aaa115"/>
					  	<odin:gridDataCol name="aae079s" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>	
				    	<odin:gridRowNumColumn />
						<odin:gridColumn  header="应缴年月" dataIndex="aae003" edited="false" width="60"/>
						<odin:gridColumn  header="费款所属期" dataIndex="aae002" edited="false" width="90"/>
					  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="aae078" edited="false"/>
				        <odin:gridColumn  header="人员缴费基数" dataIndex="aae180" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>
				        <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="60"/>
				        <odin:gridColumn  header="总金额" dataIndex="aae058" width="60"/>
					  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" width="90"/>
					  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" width="90"/>
					  	<odin:gridColumn  header="单位应缴划账户金额" dataIndex="aae021" width="120"/> 	
					  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" width="110"/>
					  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="aaa115" editor="select" edited="false"/>
					  	<odin:gridColumn  header="到账年月" dataIndex="aae079s" width="80" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					 		data:[]	
						}
					</odin:gridJsonData>
				</odin:editgrid>	
			</td>
		</tr>
	</table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2" className="">		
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
					    		<odin:numberEdit property="eic009" label="基本养老金" readonly="true"  />
					   			<odin:select property="aae116" label="待遇发放状态" readonly="true" codeType="aae116" width="143"/>
					    		<odin:textEdit property="aae013s" label="备注"  readonly="true" />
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
					   						<odin:select property="aae145" label="支付方式" codeType="aae145" filter="aaa102 in('1','2','3','4')"  readonly="true" width="143" />
					   						<td></td><td></td>
					   						<td></td><td></td>
					   					</tr>
					   				</table>
					   			</td>
					   	 	</tr>
					   	 
					   		<tr>
					   			<td>
					   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
					   	 	 		<odin:tabLayOut/>
					   	 	 			<tr>
					   						<odin:textEdit property="eac014"label="收款人姓名"  readonly="true" />
					   						<odin:textEdit property="eac015" label="收款人地址"  readonly="true" />
					   						<odin:numberEdit property="eac016" label="收款人邮编"  readonly="true" />
					   					</tr>
					   				</table>
					   			</td>	
					   		</tr>
					   	
					   		<tr>
					   			<td>
					   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
					   	 	 		<odin:tabLayOut/>
					   	 	 			<tr>
					   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" width="141"  readonly="true" />
					   						<odin:textEdit property="aae133" label="领取人姓名"  readonly="true"  />
					   						<odin:textEdit property="aae136" label="证件号码"  readonly="true"  />
					   					</tr>
					   				</table>	
					   			</td>	
					   		</tr>
					   		
					   		<tr>
					   			<td>	
					   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
					   			 	<odin:tabLayOut/>
					   			 		<tr>
					   						<odin:select property="aae008" label="发放银行" codeType="aae008" width="143" readonly="true" />
					   						<odin:textEdit property="aae010" label="银行帐号"  readonly="true" />
					   						<td></td><td></td>
					   					</tr>	
					   				</table>
					   			</td>
					   		</tr>
					   		
					   		<tr>
					   			<td>	
					   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
					   			 	<odin:tabLayOut/>
					   					<tr>
					   						<odin:textEdit property="eaz049" label="开户银行"  readonly="true" />
					   						<odin:textEdit property="aae009" label="开户名"  readonly="true" />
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
					<odin:grid property="grid2" title="待遇信息" width="778" height="150" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aaa036" />
						<odin:gridDataCol name="aaa037"/>
						<odin:gridDataCol name="aae019" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	<odin:gridColumn header="待遇项目代码" width="100" dataIndex="aaa036" />
					  	<odin:gridColumn header="待遇项目名称" width="150" dataIndex="aaa037" />
					  	<odin:gridColumn header="待遇金额" width="100" dataIndex="aae019" isLast="true" />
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
		
		
   <odin:tabCont itemIndex="tab3" className="">
   		<table width="98%" align="center">
			<tr>
				<td>
					<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid3" title="支付信息" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
						width="778" height="410" url="/common/pageQueryAction.do?method=query" >
						<odin:gridJsonDataModel root="data" totalProperty="totalCount">
  							<odin:gridDataCol name="eaz047" />
  							<odin:gridDataCol name="aae002" />
  							<odin:gridDataCol name="eac064" />
  							<odin:gridDataCol name="eac046" />
 							<odin:gridDataCol name="aae145" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae010" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  	<odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="80"/>
						  	<odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
						  	<odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="发放银行" dataIndex="aae008" codeType="AAE008" editor="select" edited="false" width="100"/>
						  	<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="150" isLast="true"/>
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
   
   <odin:tabCont itemIndex="tab4" className="">
   		<table width="98%" align="center">
   			<tr>
				<td>
	   				<odin:editgrid property="grid4" title="在职帐户信息" width="778" height="250" autoFill="false">	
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
					<odin:grid property="grid5" title="退休账户信息" width="778" height="250" autoFill="false">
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
   
</odin:tab>   

</odin:base>
</body>
</html>

