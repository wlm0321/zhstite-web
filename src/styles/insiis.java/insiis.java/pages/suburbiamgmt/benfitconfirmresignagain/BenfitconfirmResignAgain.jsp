<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老退休待遇222重新核定</title>
<odin:head/>
<script type="text/javascript" src="searchpersonStub.js"></script>
<script type="text/javascript" src="BenfitconfirmResignAgain.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="search222personStub.js"></script>
<script type="text/javascript" src="countcalStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/benfitconfirmresignagain/SaveAction.do?method=save" method="post">


<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="compute"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>




<table width="98%" align="center" >      
<tr>
	<td>
	</td>
</tr>
<tr>		
	<td>
	   <odin:groupBox title="待遇核定" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
   				<tr>
   				
   				 <tr>
			   	 <tags:BasicCorpInfoSimple  dispWidth="246" required="true" selectSuccess="doChange"/>
			   	 <odin:select property="enc010"  codeType="enc010" label="人员类别"  required="true"></odin:select>
			   </tr>
   				<tr> 
					<odin:select property="enc001"  codeType="enc001" label="退休类别"  required="true" ></odin:select>
					<odin:dateEdit property="aic162t" label="退休时间"  required="true" onchange="aic162Change()" format="Ym"/>
     				<odin:hidden property="aic162"/>
     				<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" required="true" readonly="false" onchange="eae007Change()"/>
		   		</tr>	
		   		<tr>
		   		    <odin:textEdit property="enc002" label="虚拟账户" readonly="true" required="true"/> 
   					<odin:textEdit property="enc004" label="虚拟补贴账户" readonly="true" required="true"/>
		   			<odin:textEdit property="aac022" label="折算年限" value='0' required="true"/> 
		   		</tr>
		   		
    			<tr>
    				  <odin:textEdit property="eic009" label="核定养老金"   required="true"  onchange="eic009change()"/>
   					  <odin:textEdit property="eac062" label="补发月数" readonly="true" /> 
			        	<odin:textEdit property="eac063" label="补发金额" readonly="true" />
			      		
   				</tr>
 			   <tr>
 			  		 <odin:textEdit property="aae201" label="实际缴费年限" value='0' required="true"/> 
 			   
 			 	  <odin:select property="aac013" label="户口性质" required="true" 
							    codeType="AAC013"  />
		   			<odin:textEdit property="aae013" label="备注" />
		   				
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" value="11" required="true" filter="aaa102 in('11')"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 	<tr>
		   			<td>	
		   		 		<table id="aaa" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
				 				<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24" filter="aaa102 in ('2020','7000','1000','3000','5000','6000')"/>
			   	 				<odin:textEdit property="aae010" label="银行账号"/>
			   	 				<odin:textEdit property="eaz049" label="异地开户银行"/>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   	</table>
		</odin:groupBox>
<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	

<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="全部导出" handler="expExcelData" isLast="true"/>
</odin:toolBar>
<odin:editgrid property="list" applyTo="grid1" topBarId="myToolBar" title="待遇发放项目"  url="/common/pageQueryAction.do?method=query" height="370" width="774" sm="row"  groupCol="hz"  counting="true" grouping="true" >
	<odin:gridDataModel>
			<odin:gridDataCol name="hz" /> 
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="eac062" /> 
 			<odin:gridDataCol name="eac063" />
 			<odin:gridDataCol name="aae019old" />
 			<odin:gridDataCol name="aae019" isLast="true"/>
 			

	</odin:gridDataModel>
	<odin:gridColumnModel>
		   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
 			<odin:gridColumn id="yes" header="待遇项目代码" width="100" dataIndex="aaa036" />			
 			<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="400" />
 			<odin:gridColumn  header="原待遇金额" dataIndex="aae019old" editor="number" countType="sum" decimalPrecision="2" edited="false" width="150" renderer="defaultSumRender" />
 			<odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" countType="sum" decimalPrecision="2" edited="false" width="150" renderer="defaultSumRender" />
			<odin:gridColumn  header="补发月数" dataIndex="eac062" width="100"/>
 		    <odin:gridColumn  header="补发金额" dataIndex="eac063" width="200"  editor="number" countType="sum" decimalPrecision="2"  edited="false" isLast="true" renderer="defaultSumRender" />
 			
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>
<table width="98%" align="center">
			<tr>
				<td>			
					<odin:gridSelectColJs name="enc001" codeType="ENC001" ></odin:gridSelectColJs> 
					<odin:gridWithPagingTool property="grid4" title="历史申报时间" sm="row" rowDbClick="doDbClick" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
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





<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz159s"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->
<odin:hidden property="aic167"/><!-- 帐户中个人缴费部分所占比例 -->
<odin:hidden property="aic165"/>
<odin:hidden property="enc003"/>
<odin:hidden property="enc005"/>










</table>
</odin:form>
</odin:base>
</body>
</html>

<tags:SysParam/>
<tags:SysCalControl/>

