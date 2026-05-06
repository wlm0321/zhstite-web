<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保保综合查询</title>
<odin:head/>

<script type="text/javascript" src="AllAroundQuery.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="loadBenefitPayMessageStub.js"></script>
<script type="text/javascript" src="loadRetireMessageStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:hidden property="aac001"/><!-- 人员ID -->		
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:tab id="tab" width="100%" height="550" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="退休信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="支付信息" id="tab3" isLast="true"></odin:tabItem>	
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1" className="tab1">
   	   <table width="98%" align="center" >      
		<tr>
			<td>
			   <odin:groupBox title="基本信息" >
				   	<table width="100%"  cellpadding="0" cellspacing="0" >
				   	<odin:tabLayOut/>
				   		<tr>
							<odin:select property="aac008" label="人员参保状态" codeType="aac008" readonly="true" />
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
			   <odin:grid property="grid3" title="缴费信息" width="778" height="250" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aae022" />
						<odin:gridDataCol name="aae024"/>
						<odin:gridDataCol name="aae058" />
						<odin:gridDataCol name="enc110"/>
						<odin:gridDataCol name="eae046" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	<odin:gridColumn header="个人应缴金额" width="80" dataIndex="aae022" />
					  	<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024" />
					  	<odin:gridColumn header="总金额" width="80" dataIndex="aae058" />
					  	<odin:gridColumn header="农保编号" width="180" dataIndex="enc110" />
					  	<odin:gridColumn header="缴费日期" width="100" dataIndex="eae046" isLast="true" />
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
   		<table width="98%" align="center" >      
			<tr>
				<td>
					<odin:groupBox title="农保退休信息">
						<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
						<odin:tabLayOut/>
						
							<tr>
						
							 <tags:BasicCorpInfoSimple  dispWidth="255" required="true" selectSuccess="doChange"/>
			   				</tr> 
			   				
			   				<tr> 
					    		<odin:dateEdit property="aic162" label="退休时间" readonly="true" width="143" />
					    		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true" width="143"/>
					    		<odin:numberEdit property="eic009" label="退休工资" required="true" decimalPrecision="1" readonly="true" />
					   		</tr>  
					   		<tr>
					   			<odin:numberEdit property="aic165" label="个人账户总额" readonly="true" decimalPrecision="2" />
					   			<odin:select property="aae116" label="待遇发放状态" readonly="true" codeType="aae116" width="143"/>
					   			<odin:textEdit property="aae013s" label="备注"  readonly="true" />
					   		</tr>
					   		<tr>
					   			<odin:select property="aae008" label="发放银行" codeType="aae008" size="24"/>
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   						<td></td><td></td>
					   		</tr>
						</table>
					</odin:groupBox> 
				</td>
			</tr> 
			<tr>
				<td>		   
				
				</td>
			</tr>
			<tr>
				<td>
					<odin:grid property="grid1" title="待遇信息" width="778" height="150" autoFill="false">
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
					<odin:gridSelectColJs name="eaz999" codeType="EAZ999" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs> 
					<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid2" title="支付信息" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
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
</odin:tab>  

<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
				document.all.aac001.value=aac001;
	    }	
	});
</script> 

</odin:base>
</body>
</html>

