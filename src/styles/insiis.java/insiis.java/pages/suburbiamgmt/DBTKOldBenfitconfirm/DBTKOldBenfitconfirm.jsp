<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老退休待遇核定</title>
<odin:head/>
<script type="text/javascript" src="DBTKOldBenfitconfirm.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="searchpersonStub.js"></script>
<script type="text/javascript" src="calCommonStub.js"></script>
<script type="text/javascript" src="calCommon_1Stub.js"></script>
<script type="text/javascript" src="calSoldierStub.js"></script>
<script type="text/javascript" src="takeBindingBankCardStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/dbtkoldbenfitconfirm/SaveAction.do?method=save" method="post">

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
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
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>




<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false"  readonly="true"
							 onchange="getEab009()"/>
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  onchange="getEab030()" readonly="true"/>
							<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false"  readonly="true"/>
							
				</tr>
				<tr>
				<odin:select property="aac013" label="户口性质" required="true" 
							    codeType="AAC013"  />
				</tr>
					   		
		   </table>
		</odin:groupBox>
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
					<odin:select property="enc001"  codeType="enc001" label="退休类别"  required="true" value='00'></odin:select>
					<odin:dateEdit property="aic162t" label="退休时间" readonly="true" required="true" onchange="aic162Change()" format="Ym"/>
     				<odin:hidden property="aic162"/>
     				<odin:dateEdit property="eae007" label="待遇享受开始年月"  format="Ym" required="true" onchange="eae007Change()"/>
		   		</tr>	
 				<tr>
 					<odin:dateEdit property="aac022_start" label="参军开始"   onchange="aac022Change()" format="Ym"/>
    				<odin:dateEdit property="aac022_end" label="参军结束"   onchange="aac022Change()" format="Ym"/>
    
		   			<odin:textEdit property="aac022" label="军龄" /> 			
		   		</tr>
    			<tr>
    				  <odin:textEdit property="eic009" label="核定养老金"   required="true"  onchange="eic009change()"/>
   					  <odin:textEdit property="eac062" label="补发月数" readonly="true" /> 
			        	<odin:textEdit property="eac063" label="补发金额" readonly="true" />
			      		
   				</tr>
 			   <tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="6" size="75"/>
		   			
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


<odin:editgrid property="list" applyTo="grid1" title="待遇发放项目" height="220" width="774" sm="row"  groupCol="hz"  counting="true" grouping="true" >
	<odin:gridDataModel>
			<odin:gridDataCol name="hz" /> 
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="eac062" /> 
 			<odin:gridDataCol name="eac063" />
 			<odin:gridDataCol name="aae019" isLast="true"/>
 			

	</odin:gridDataModel>
	<odin:gridColumnModel>
		   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
 			<odin:gridColumn id="yes" header="待遇项目代码" width="300" dataIndex="aaa036" />			
 			<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="500" /> 	
 			<odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" countType="sum" decimalPrecision="2" edited="false" width="230" renderer="defaultSumRender" />
			<odin:gridColumn  header="补发月数" dataIndex="eac062" width="100"/>
 		    <odin:gridColumn  header="补发金额" dataIndex="eac063" width="100"  editor="number" countType="sum" decimalPrecision="2"  edited="false" isLast="true" renderer="defaultSumRender" />
 			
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
</table>
</odin:form>
</odin:base>
</body>
</html>

<tags:SysParam/>
<tags:SysCalControl/>

