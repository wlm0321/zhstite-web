//ODA Generated JavaScript Stub for PaymentWageDeclareVS.java.savePaymentWageDeclare
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="savePaymentWageDeclareStub.js"></script>
function savePaymentWageDeclare(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwagedeclare/SavePaymentWageDeclareAction.do?method=savePaymentWageDeclare',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

