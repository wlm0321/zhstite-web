<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>城乡居民养老退休终止支付</title>
<odin:head/>

<script type="text/javascript" src="RetireBenefitTerminate1.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="checkJubaoArrearsStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/retirebenefitterminate1/SaveAction.do?method=save" method="post">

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

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="eac157"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eic009"/>

<tags:SysParam/>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="退休信息">
			<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut/>
   				<tr>  
   					<odin:dateEdit property="aic162" label="退休时间" readonly="true" />
		    		<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true" />
		   			<odin:numberEdit property="aic165" label="个人账户总额" readonly="true" decimalPrecision="2" />
   				</tr> 
   				<tr>  
   					<odin:numberEdit property="aic167" label="个人部分比例" readonly="true" decimalPrecision="2"/>
		    		<odin:numberEdit property="aic167_1" label="个人部分" readonly="true" decimalPrecision="2"/>
		    		<odin:numberEdit property="aic167_2" label="财政部分" readonly="true" decimalPrecision="2"/>
   				</tr> 
   				
   				
   				
   				
   				<tr> 
		    		<odin:numberEdit property="elc001" label="基础养老金" readonly="true"  />
		    		<odin:numberEdit property="elc002" label="个人账户养老金" readonly="true"  />
		    		
		   		</tr>
		   		<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false"  readonly="true"
							 onchange="getEab009()"/>
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  onchange="getEab030()" readonly="true"/>
							<odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false"  readonly="true"/>
							
				</tr>
				<tr>
					<odin:select property="enc010" label="有无缴费"  readonly="true" codeType="ENC010"  />
				<odin:select property="aac013" label="户口性质"  readonly="true" codeType="AAC013"  />
			</table>
		</odin:groupBox> 
	</td>
</tr>
</table>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform4" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:select property="eac060" label="终止原因" required="true" value='800315' codeType="eac060" filter="aaa105='8003'"></odin:select>
	  			<odin:dateEdit property="eac061" label="终止年月" format="Ym"  required="true" onchange="eac061Change()"/> 
   			</tr>
			</table>
		</odin:groupBox> 
	</td>
</tr>




			
	
	 	<tr>
	 		 <td>
	 			 <odin:groupBox title="收支人员基本信息" >
	 		 	<table cellpadding="0" cellspacing="0" width="">
		   			 <odin:tabLayOut/>	 	
		   			 		<tr>							
								<odin:select property="eic023" label="收回类型" required="true"  codeType="eic023"  value='16' filter=" aaa102 in (16)"></odin:select>									
		  			
		   						<odin:textEdit property="aae013" label="备注" />
								
		   					</tr>
		   					<tr>
								<odin:textEdit property="eic005sss" label="其中个人账户" value='0' required="true" readonly="true"/>
								<odin:textEdit property="eic006sss" label="其中统筹养老金" value='0'readonly="true" required="true"/>						
		   						<odin:textEdit property="eac046sss" label="收回金额"  required="true"  value='0' readonly="true"/>
		   					</tr>
		   		</table>
		   		</odin:groupBox>
		   	 </td>
		 </tr>



<tr>
	<td>
		<odin:groupBox title="支付金额信息">
			<table border="0" id="myform5" align="center" width="100%"  cellpadding="0" cellspacing="0">
   			<tr> 
      			<odin:numberEdit property="eic007" label="个帐支付"  decimalPrecision="2" onchange="eic007Change()"/>		
	  			<odin:numberEdit property="eic006" label="缴费补贴支付"  decimalPrecision="2" onchange="eic0071Change()"/>
	  			<odin:numberEdit property="eic015" label="系统欠款"  decimalPrecision="2" onchange="eic0071Change()" value='0' />
   			</tr>
   			<tr> 
   					
		   			<odin:numberEdit property="eac046" label="支付总额" />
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
		   						<odin:select property="aae145" label="支付方式" value='21' codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   		<tr>
		   			<td>
		   		 		<table id="bbb" style="display: none;"   cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc"  cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa"  cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" />
		   						<odin:textEdit property="aae005" label="领取人电话" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049" label="开户银行" />
		   						<odin:textEdit property="aae009" label="开户名" />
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
 							<odin:gridDataCol name="eic013" />
  							<odin:gridDataCol name="aae008" />
  							<odin:gridDataCol name="aae010" isLast="true"/>
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  	<odin:gridColumn  header="" dataIndex="eaz047" hidden="true"/>
						  	<odin:gridColumn  header="业务期" dataIndex="aae002" width="80"/>
						  	<odin:gridColumn  header="应支付年月" dataIndex="eac064" width="80" hidden="true"/>
						  	<odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
						  	<odin:gridColumn  header="个帐扣除" dataIndex="eic013" width="100"/>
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
	</td>
</tr>

  
</table>
</odin:form>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

