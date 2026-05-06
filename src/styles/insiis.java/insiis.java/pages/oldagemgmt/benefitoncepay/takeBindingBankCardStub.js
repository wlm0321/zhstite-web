//ODA Generated JavaScript Stub for BenefitOncePayVS.java.takeBindingBankCard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeBindingBankCardStub.js"></script>
function takeBindingBankCard(aae136,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae136 = aae136;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepay/TakeBindingBankCardAction.do?method=takeBindingBankCard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

