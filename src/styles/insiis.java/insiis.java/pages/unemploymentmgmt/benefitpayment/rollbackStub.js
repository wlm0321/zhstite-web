//ODA Generated JavaScript Stub for BenefitPaymentVS.java.rollback
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="rollbackStub.js"></script>
function rollback(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitpayment/RollbackAction.do?method=rollback',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

