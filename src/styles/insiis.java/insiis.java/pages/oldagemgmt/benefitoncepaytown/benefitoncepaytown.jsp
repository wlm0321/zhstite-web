<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老终止一次性支付</title>
<odin:head/>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/findEac044Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/benefitoncepaytown.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/calculateBenefitStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/checkAlreadyConfirmStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getBankAccountInfo1Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getEad184Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getCalcAvgWageIndexStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/checkPersonIsOldageTransferOrNotStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/checkUnemployStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepay/getOtherInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getInsureEventInfoFromAc05Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getAae140KeyAndValueStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getAaz159Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/computeMedAccountStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/benefitoncepaytown/getReciAccStub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>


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
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/benefitoncepaytown/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->

<odin:hidden property="aaz159_2"/><!-- 人员参保关系ID (医保)-->

<odin:hidden property="aae140"/><!-- 险种类型 -->
<odin:hidden property="aac008"/><!-- 人员参保状态 -->
<odin:hidden property="eac070"/><!-- 享受待遇状态 -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac007"/><!-- 参加工作日期 -->
<odin:hidden property="eac045"/><!-- 死亡类型 -->
<odin:hidden property="eic014"/><!-- 指数化月平均缴费工资 -->
<odin:hidden property="flag"/>
<odin:hidden property="aae200"/><!-- 视同缴费月数 -->
<odin:hidden property="aae201"/><!-- 实际缴费月数 --> 	
<odin:hidden property="eac066"/>
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="aic281"/><!-- 冒领养老金月数 -->
<odin:hidden property="aic282"/><!-- 冒领养老金金额 -->
<odin:hidden property="param1"/>
<odin:hidden property="eac046_old"/>
<odin:hidden property="aae116"/>
<odin:hidden property="tueixi"/><!--判断该人员是否到了退休年龄 -->
<odin:hidden property="aac006"/>
<odin:hidden property="aac004"/>
<odin:hidden property="flag2"/>
<odin:hidden property="countnum"/><!--总共领取的月份和 -->
<odin:hidden property="eie999"/><!--被征收地接续人员退休时间在06年之前-->
<odin:hidden property="flag_szf"/>
<odin:hidden property="eic022"/><!--累积缴费月数 -->

<tags:SysParam/>

<table width="98%" align="center">
  <tr id="hide" style="display: none;">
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
  
  
  
  <tr id="hide10" style="display: none;">
    <td>
       <odin:groupBox title="被征地信息"   property="mygroupBox" >
   			<table align="center" width="100%"  title="被征地信息">  
       				<tr >
					<td colspan="2"><table><tr>
						<odin:dateEdit property="aae030" label="征地时间" width="75" format="Ym" readonly="true"/>
						<odin:dateEdit property="aae031" label="&nbsp—" width="75" format="Ym" readonly="true"/>
					</tr></table></td>
	   					<odin:select property="eic019" label="缴费类型" codeType="EIC019" size="23" readonly="true"/>
	   				<td colspan="2"><table><tr>
	   					<odin:hidden property="eic020"/>	
	   					<odin:textEdit property="eic020y" label="&nbsp&nbsp&nbsp征地缴费年限" width="65" readonly="true"/>
	   					<odin:textEdit property="eic020m" label="&nbsp年" width="50" readonly="true"/><td style="font:12px">月</td>
	   				</tr></table></td>
   					</tr>					
   			</table>
		</odin:groupBox>
   	 </td>
  </tr>			

        	
 <tr id="hide99"   style="display: none;">
    <td>
     <odin:groupBox  title="06年之前被征收地接续人员个帐录入" property="mygroupBox99">
		<table   align="center" width="100%" title="06年之前被征收地接续人员个帐录入" >
		<odin:tabLayOut/>
			<tr>
				<odin:numberEdit property="eis009" value="0"  label="[土征]个帐"  onchange="eis009Change()"/>			   		
				<odin:numberEdit property="eis010" value="0"  label="[养老]个帐"  onchange="eis009Change()"/>	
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
		   		<odin:select property="eac044" label="终止类型" required="true" codeType="EAC044"  onchange="eac044Change"/>
   			 	<odin:dateEdit property="aae042" label="终止年月" format="Ym" required="true" onchange="aae042Change()"/>
   			 	<odin:numberEdit property="eic008" label="专户应支付" readonly="true"/>
		   </tr>
		   <tr>		
		  		<odin:numberEdit property="eic005" label="帐户储存额" readonly="true"/>
		  		<odin:numberEdit property="eic006" label="帐户个人部分" readonly="true" />
		  		<odin:numberEdit property="eic007" label="帐户应支付" readonly="true"  />
		   </tr>
		   <tr>
		   		<odin:numberEdit property="aic249" label="丧葬费" required="true" onchange="aic249Change()" />	
		   		<odin:numberEdit property="aic250" label="抚恤金" required="true" onchange="aic249Change()" />
		   		<odin:numberEdit property="eic015" label="扣发养老金" readonly="true" />		
		   </tr>
		   <tr>
		   		<odin:numberEdit property="eac046" label="支付总额" readonly="true" />			   		
	 			<odin:dateEdit property="eac157" label="死亡时间" required="true"  onchange="doChangeDate(this)"/>				   					
		    	
		   </tr>
		   <tr>
		        <odin:textarea property="aae014" label="注:" readonly="true" rows="2" colspan="2"/>
		   		<odin:textarea property="aae013" label="备注" colspan="4" rows="2"></odin:textarea>
		   </tr>
		   
		   <tr id="hide2" style="display: none;">
		   		<odin:numberEdit property="aic251" label="年终补贴"  onchange="aic251change()" />			   		
	 			<td></td><td></td>
	 			<td></td><td></td>
		   </tr>
		   	<tr>
				   					
		   </tr>
		   <tr>
		   <td>
		   		 <table id="zshypjgz" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			<odin:tabLayOut/>
		   			<tr>
		   						<odin:numberEdit property="eic300" label="指数化月平均工资" readonly="true" />
		   						<td></td><td></td>
		   						<td></td><td></td>
		   						
		   					</tr>	
		   				</table>
		   				</td>
		   			<td></td><td></td>
		   						<td></td><td></td>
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
		   						<odin:select property="YHLX" codeType="YHLX" label="&nbsp&nbsp&nbsp发放银行选择" value="1003" data="['1001','社会保障卡银行帐户'],['1002','市民卡绑定银行帐户'],['1003','自定义帐户']" onchange="getYHLX()" />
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
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" filter="aaa102 not in ('01')" size="23" required="true" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" onchange="aae136change()"/>
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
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
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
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
  


</table>

</odin:form>
<script>
	Ext.onReady(function(){	
		document.all.param1.value = MDParam.param1;	
		if(MDParam.param1 == "RTTRMT_CALC_CORP_ONCEPAY"){
			odin.loadDataForSelectStore('eac044','EAC044',null,"aaa105='0'");
			odin.loadDataForSelectStore('aae145','AAE145',null,"aaa102='21'");
			odin.setSelectValue("eac044","01");
			document.getElementById("zshypjgz").style.display="";
			eac044Change();
			document.all.tueixi.value='0';
		}
		
		if(MDParam.param1 == "RTTRMT_CALC_CORP"){
			odin.loadDataForSelectStore('eac044','EAC044',null,"aaa105='1'");
			odin.setSelectValue("eac044","05");
			document.getElementById("hide").style.display="";
			document.getElementById("hide2").style.display="none";
			
			document.getElementById("hide111").style.display="";
		}
		
		if(MDParam.param1 == "RTTRMT_CALC_GOV"){
			odin.loadDataForSelectStore('eac044','EAC044',null,"aaa105='1'");
			odin.setSelectValue("eac044","05");
			document.getElementById("hide").style.display="";
			document.getElementById("hide2").style.display="";
		}
		
	});
</script>

</odin:base>
</body>
</html>


