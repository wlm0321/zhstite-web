//ODA Generated JavaScript Stub for TerminationPaymentVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(TerminationPaymentCalcDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.TerminationPaymentCalcDTO = TerminationPaymentCalcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/terminationpayment/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

