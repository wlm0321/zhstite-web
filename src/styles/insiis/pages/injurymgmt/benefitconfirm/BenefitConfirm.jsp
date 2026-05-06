<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤待遇核定</title>
<odin:head/>
<script type="text/javascript" src="allPrArStub.js"></script>
<script type="text/javascript" src="BenefitConfirm.js"></script>
<script type="text/javascript" src="selectLocalavgStub.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="checkCollectIsSequentialStub.js"></script>
<script type="text/javascript" src="calculateAverageSalaryStub.js"></script>
<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
<script type="text/javascript" src="checkArrearageStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getCounteractFeeStub.js"></script>
<script type="text/javascript" src="loadCompanyInfoStub.js"></script>
<script type="text/javascript" src="getEad184Stub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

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

<tags:BasicInjuryInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/benefitconfirm/SaveAction.do?method=save" method="post">
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="待遇核定" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
		   			<odin:select property="ala041" editor="false" label="工伤待遇类别" codeType="ala041" required="true" filter="aaa105='0'" onchange="ala041Change"/>
		    		<odin:numberEdit property="elc001" label="缴费基数" required="true" onchange="elc001Change()" decimalPrecision="2"  />
		    		<odin:numberEdit property="elc001s" label="市平工资" readonly="true" />
		   		</tr>
		   		<tr>
		   		<odin:numberEdit property="eac046" label="支付总额" readonly="true" required="true" />
					<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" required="true" readonly="false" onchange="eae007Change()" />
		   			<odin:dateEdit property="eae008" label="待遇享受终止年月" format="Ym" onchange="eae008Change()"/>
		   		</tr>
		   		<tr>
		   			<odin:hidden property="elc013"   />
		   			<odin:hidden property="elc204"   />
					<odin:numberEdit property="eae007_hlf" label="护理费开始年月" readonly="false"  colspan="4"/>
		   			
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="4" width="423"/>
		   			<odin:numberEdit property="elc001a" label="人均可支配收入" readonly="true" />
		   			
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td>
		   							<odin:button handler="getBankAccount" text="获取绑定账号"></odin:button>
		   						</td><td></td>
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
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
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
		   						<odin:textEdit property="eaz049" label="开户银行" onchange="aae010Change()" />
		   						<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>
		   					<!--<tr>
		   						<odin:select property="eae055" label="所在省" codeType="eae055" onchange="eae055Change" size="24"/>
		   						<odin:select property="eae056" label="所在市" codeType="eae056" size="24"/>
		   						<td></td><td></td>
		   					</tr>	-->
		   				</table>
		   			</td>
		   		</tr>
		   		<tr>
		   			<td>
		   		 		<table id="eee" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="aae008dq" label="发放银行(定期)" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010dq" label="银行帐号(定期)"  />
		   						<odin:textEdit property="aae009dq" label="开户名(定期)"   />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   	</table>
		</odin:groupBox>
	</td>
</tr>
<odin:hidden property="elc054"/><!-- 是否交通事故 -->
<odin:hidden property="alc020"/><!-- 工伤发生时间 -->
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="alc021"/><!-- 工伤程度 -->
<odin:hidden property="alc040"/><!-- 工伤死亡时间 -->
<odin:hidden property="ala040"/><!-- 伤残等级 -->
<odin:hidden property="alc060"/><!-- 护理依赖等级 -->
<odin:hidden property="aaz127"/><!-- 工伤认定ID -->
<odin:hidden property="aaz001"/><!-- 工伤时所在单位 -->
<odin:hidden property="aab001"/><!-- 单位编码 -->
<odin:hidden property="aab004"/><!-- 单位名称 -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->
<odin:hidden property="alc034"/><!-- 伤残等级鉴定日期 -->
<odin:hidden property="alc031"/><!-- 工伤认定时间 -->
</table>
	

<table width="100%">
	<tr>
		<td width="800" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
</table>	

	

<odin:editgrid property="list" applyTo="grid1" title="待遇发放项目" height="150" width="790" sm="row">
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" />
 			<odin:gridDataCol name="eac062" />
 			<odin:gridDataCol name="eac063" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
 			<odin:gridColumn id="yes" header="待遇项目代码" width="300" dataIndex="aaa036" />
 			<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="300" />  
 			<odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" edited="true" width="230" />
 			<odin:gridColumn  header="补发月数" dataIndex="eac062" width="230" />
 			<odin:gridColumn  header="补发金额" dataIndex="eac063" width="230" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>

	
</odin:form>
</odin:base>
</body>
</html>

