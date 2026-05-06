//ODA Generated JavaScript Stub for TerminationPaymentVS.java.checkUnemploy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkUnemployStub.js"></script>
function checkUnemploy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/terminationpayment/CheckUnemployAction.do?method=checkUnemploy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

