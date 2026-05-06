//ODA Generated JavaScript Stub for TerminationPaymentVS.java.computeMedAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computeMedAccountStub.js"></script>
function computeMedAccount(aac001,eae020,aae241,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae020 = eae020;
  ODA_TRANSMIT_OBJECT.aae241 = aae241;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/terminationpayment/ComputeMedAccountAction.do?method=computeMedAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

