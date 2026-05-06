//ODA Generated JavaScript Stub for BenefitTerminateVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(eac060,eac061,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac060 = eac060;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitterminate/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

