<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保221号文件在职终止一次性支付</title>
<odin:head/>
<script type="text/javascript" src="jbbenefitonline221.js"></script>
<script type="text/javascript" src="checkPersonInsureStub.js"></script>
<script type="text/javascript" src="calculateBenefitOnlineStub.js"></script>
<script type="text/javascript" src="getCheckPersonStub.js"></script>
<script type="text/javascript" src="getac10Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/suburbiamgmt/retirebenefitterminate1/retirebenefitterminate1.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/oldagemgmt/jbbenefitonlinepay/cheakStateStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbbenefitonline221/SaveAction.do?method=save" method="post">
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aae140"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aac004"/>
<odin:hidden property="aac006"/>

<tags:SysParam/>
<table width="98%" align="center">				
  <tr>
    <td>
     <odin:groupBox title="录入信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
		   <tr> 
		   		<odin:select property="eac044" label="终止类型" required="true" codeType="EAC044" filter="aaa105='12'" filter="aaa102 ='18'" onchange="eac044Change"/>
   			 	<odin:dateEdit property="aae042" label="终止年月" format="Ym" required="true" onchange="aae042Change()"/>
   			 	<odin:numberEdit property="aae041" label="缴费截止日期" readonly="true" />
		   </tr>
		   <tr>  
		   		<odin:numberEdit property="aae020" label="个人帐户应本息" readonly="true"  />
		   		<odin:numberEdit property="aae022" label="财政补贴账户本息" readonly="true"/>	
		   		<odin:numberEdit property="eac046" label="总额" readonly="true" />	
		   </tr>
		   <tr>
		   	<odin:textEdit property="aae013" label="备注"/>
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
		   						<odin:select property="aae145" label="支付方式" data="['21','社保直接发放']" required="true" onchange="aae145Change"/>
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
		   						<odin:select property="aae008" label="开户银行"codeType="aae008" size="24" />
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
		odin.setSelectValue("eac044","18");	
		document.all.aae140.value ='12';
		odin.setSelectValue('aae145','21');
		aae145Change();
		document.all.aae042.value = SysParam.pjym;
		odin.setSelectValue('eae021','01');
	});
</script>
</odin:base>
</body>
</html>


