//ODA Generated JavaScript Stub for BenefitPaymentVS.java.dochanges
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="dochangesStub.js"></script>
function dochanges(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitpayment/DochangesAction.do?method=dochanges',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

