//ODA Generated JavaScript Stub for BenefitPayBalanceVS.java.payBalance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="payBalanceStub.js"></script>
function payBalance(aae002,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitpaybalance/PayBalanceAction.do?method=payBalance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

