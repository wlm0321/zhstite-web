//ODA Generated JavaScript Stub for BenefitConfirmVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(eac049,eae007,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac049 = eac049;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

