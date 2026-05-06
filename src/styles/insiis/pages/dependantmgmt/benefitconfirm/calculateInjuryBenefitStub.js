//ODA Generated JavaScript Stub for BenefitConfirmVS.java.calculateInjuryBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateInjuryBenefitStub.js"></script>
function calculateInjuryBenefit(eac049,eae007,aae144,aic333,aaz253,eie001,aac006,elc001,alc040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac049 = eac049;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.aae144 = aae144;
  ODA_TRANSMIT_OBJECT.aic333 = aic333;
  ODA_TRANSMIT_OBJECT.aaz253 = aaz253;
  ODA_TRANSMIT_OBJECT.eie001 = eie001;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.elc001 = elc001;
  ODA_TRANSMIT_OBJECT.alc040 = alc040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/CalculateInjuryBenefitAction.do?method=calculateInjuryBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

