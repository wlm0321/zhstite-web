<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>交通事故补差</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Accident.js"></script>
<script type="text/javascript" src="selectStub.js"></script>
<script type="text/javascript" src="countStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>

</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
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
	<odin:buttonForToolBar text="计算(<U>C</U>)" handler="doCount" iconCls="iconToolBarBtnCompute" />
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:form action="com/insigma/siis/local/module/injurymgmt/accident/SaveAction.do?method=save" method="post">
<odin:hidden property="aaz127"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aae002"/>
<odin:hidden property="aac003"/><!-- 姓名 -->
<odin:hidden property="aae135"/><!-- 身份证号 -->
<odin:hidden property="alc020s"/>
<!--<odin:hidden property="elc075"/> 鉴定费 -->
<odin:groupBox title="基金支出">			
<table width="100%">
	<tr> 
		<odin:numberEdit property="elc055" label="医疗补助费用" decimalPrecision="2" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="alc178" label="器具补助费用" decimalPrecision="2" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc056" label="伤残补助费用" decimalPrecision="2" readonly="true"></odin:numberEdit>
	</tr>
	<tr> 
		<odin:numberEdit property="elc063" label="供养费" decimalPrecision="2" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc064" label="丧葬补助金" decimalPrecision="2" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc065" label="工亡补助金" decimalPrecision="2" readonly="true"></odin:numberEdit>
	</tr>
	<tr> 
		<odin:numberEdit property="elc090" label="住院伙食费" decimalPrecision="2" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc093" label="途中补助费用" decimalPrecision="2" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc096" label="先行支付项" decimalPrecision="2" readonly="true"></odin:numberEdit>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="赔偿金额">			
<table width="100%">
	<tr> 
		<odin:numberEdit property="elc057" label="医疗赔偿费用"></odin:numberEdit>
		<odin:numberEdit property="elc058" label="器具赔偿费用"></odin:numberEdit>
		<odin:numberEdit property="elc059" label="伤残赔偿费用"></odin:numberEdit>
	</tr>
	<tr> 
		<odin:numberEdit property="elc066" label="供养费" ></odin:numberEdit>
		<odin:numberEdit property="elc067" label="丧葬赔偿金" ></odin:numberEdit>
		<odin:numberEdit property="elc068" label="工亡赔偿金" ></odin:numberEdit>
	</tr>
	<tr> 
		<odin:numberEdit property="elc091" label="住院伙食费" ></odin:numberEdit>
		<odin:numberEdit property="elc094" label="途中补助费用" ></odin:numberEdit>
		<odin:numberEdit property="elc097" label="先行支付项" ></odin:numberEdit>
	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="鉴定费">			
<table width="100%"   cellpadding="0" cellspacing="0" >
<odin:tabLayOut/>
<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   			 		<odin:numberEdit property="elc075" label="鉴定费" readonly="true"></odin:numberEdit>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
</table>
</odin:groupBox>
<odin:groupBox title="补差金额">			
<table width="100%">
	<tr> 
		<odin:numberEdit property="elc060" label="医疗补差费用" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc061" label="器具补差费用" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc062" label="伤残补差费用" readonly="true"></odin:numberEdit>
	</tr>
	<tr> 
		<odin:numberEdit property="elc069" label="供养费补差" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc070" label="丧葬补助金补差" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc071" label="工亡补助金补差" readonly="true"></odin:numberEdit>
	</tr>
	<tr> 
		<odin:numberEdit property="elc092" label="住院伙食费补差" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc095" label="途中补助费用补差" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="elc098" label="先行支付项补差" readonly="true"></odin:numberEdit>
	</tr>
	<tr>
		<odin:numberEdit property="elc072" label="补差总额" readonly="true"></odin:numberEdit>
		<odin:numberEdit property="eac046" label="支付金额" readonly="true"></odin:numberEdit>
		<odin:textEdit property="aae013" label="备注" ></odin:textEdit>
	</tr>

</table>
</odin:groupBox>
<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td><odin:button handler="getBankAccount" text="获取绑定账号"></odin:button></td><td></td>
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
		   				</table>
		   			</td>
		   		</tr>
		   		
		   	</table>
		</odin:groupBox>
</odin:form>     	   	
</odin:base>
</body>
</html>


