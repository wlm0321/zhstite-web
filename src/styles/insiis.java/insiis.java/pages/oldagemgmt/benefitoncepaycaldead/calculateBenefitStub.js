//ODA Generated JavaScript Stub for BenefitOncePayCalDeadVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(benefitOncePayCalcDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.benefitOncePayCalcDTO = benefitOncePayCalcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaycaldead/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

