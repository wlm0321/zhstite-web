<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老终止一次性支付</title>
<odin:head/>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/findEac044Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/selectIc30Stub.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="tradeStop.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/calculateBenefitStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/checkAlreadyConfirmStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getBankAccountInfo1Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getEad184Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getCalcAvgWageIndexStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/checkPersonIsOldageTransferOrNotStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/checkUnemployStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getInsureEventInfoFromAc05Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getAae140KeyAndValueStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/getAaz159Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/computeMedAccountStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/terminationpayment/takeBindingBankCardStub.js"></script>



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

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/tradeStop/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae140"/><!-- 险种类型 -->
<odin:hidden property="aac008"/><!-- 人员参保状态 -->
<odin:hidden property="eac070"/><!-- 享受待遇状态 -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac007"/><!-- 参加工作日期 -->
<odin:hidden property="eac045"/><!-- 死亡类型 -->
<odin:hidden property="eic014"/><!-- 指数化月平均缴费工资 -->
<odin:hidden property="aae200"/><!-- 视同缴费月数 -->
<odin:hidden property="aae201"/><!-- 实际缴费月数 --> 	
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="aic281"/><!-- 冒领养老金月数 -->
<odin:hidden property="aic282"/><!-- 冒领养老金金额 -->
<odin:hidden property="aae116"/>
<odin:hidden property="tueixi"/><!--判断该人员是否到了退休年龄 -->
<odin:hidden property="aac006"/>
<odin:hidden property="aac004"/>
<odin:hidden property="eie999"/><!--被征收地接续人员退休时间在06年之前-->
<odin:hidden property="eic022"/><!--累积缴费月数 -->

<tags:SysParam/>

<table width="98%" align="center">
  <tr id="hide" >
    <td>
     <odin:groupBox title="退休信息">
		<table   align="center" width="100%"  cellpadding="0" cellspacing="0"   border="0">
		<odin:tabLayOut/>
				<tr>
					   <tags:BasicCorpInfoSimple  dispWidth="230"/>
			   </tr>
		   	<tr> 
	   			<odin:select property="aic161" label="离退休类别"  codeType="aic161" readonly="true"></odin:select>
     			<odin:dateEdit property="aic162" label="退休时间"  readonly="true"/> 
     			<odin:dateEdit property="eae007" label="享受开始年月" format="Ym"   readonly="true"/>   
   			</tr>
		</table>
     </odin:groupBox>     
   </td>
  </tr>		
  <tr>
    <td>
     <odin:groupBox title="录入信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		   <tr> 
		   		<odin:select property="eac044" label="终止类型" required="true" codeType="EAC044" value='11'/>
   			 	<odin:dateEdit property="aae042" label="终止年月" format="Ym" required="true" onchange="aae042Change()"/>
   			 	<odin:numberEdit property="eic008" label="专户应支付" readonly="true"/>
		   </tr>
		   
		</table>
     </odin:groupBox>     
   </td>
  </tr>
  


</table>

</odin:form>


</odin:base>
</body>
</html>


