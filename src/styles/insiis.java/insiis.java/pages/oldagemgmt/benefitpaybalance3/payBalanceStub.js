//ODA Generated JavaScript Stub for BenefitPayBalance3VS.java.payBalance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="payBalanceStub.js"></script>
function payBalance(aae002,aaa036s,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.aaa036s = aaa036s;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitpaybalance3/PayBalanceAction.do?method=payBalance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

