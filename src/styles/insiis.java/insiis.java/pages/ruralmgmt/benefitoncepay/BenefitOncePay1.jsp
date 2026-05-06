<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保退休待遇一次性支付</title>
<odin:head/>

<script type="text/javascript" src="BenefitOncePay.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="takeBindingBankCardStub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/benefitoncepay/SaveAction.do?method=save" method="post">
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

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
 					<tags:BasicCorpInfoSimple  dispWidth="255" required="true" selectSuccess="doChange"/>
 					<odin:textEdit property="enc110" label="老农保编号" readonly="true" />
		   			
		   		</tr>

		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="退休信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
		    		<odin:dateEdit property="aic162" label="退休时间" required="true" format="Ym" onchange="aic162Change(this)"/>
		   			<odin:numberEdit property="eac046_1" label="历史领取总额" readonly="true" decimalPrecision="2" />
		   			<odin:textEdit property="aae002s" label="首次领取时间"  />
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>   

<tr>
	<td>
	   <odin:groupBox title="终止信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:select property="eac060" label="终止原因" required="true" codeType="eac060" filter="aaa105='9003'" ></odin:select>				    
		    		<odin:dateEdit property="eac061" label="终止年月" format="Ym" required="true"/> 
		   			<odin:numberEdit property="eac046" label="支付总额" readonly="true" decimalPrecision="2" />
		   			<td></td><td></td>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="eac157" label="死亡时间"  />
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
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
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
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021"  size="23" onchange="eae021Change"/>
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


<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aac006"/>
<odin:hidden property="aac004"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="eac001"/>
<odin:hidden property="eac046S"/>
</table>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


