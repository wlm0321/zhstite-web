//ODA Generated JavaScript Stub for BenefitConfirmVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(aac001,eae007,elc001,ala041,ala040,alc060,alc040,alc020,aae019,alc034,alc031,eae007_hlf,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.elc001 = elc001;
  ODA_TRANSMIT_OBJECT.ala041 = ala041;
  ODA_TRANSMIT_OBJECT.ala040 = ala040;
  ODA_TRANSMIT_OBJECT.alc060 = alc060;
  ODA_TRANSMIT_OBJECT.alc040 = alc040;
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  ODA_TRANSMIT_OBJECT.aae019 = aae019;
  ODA_TRANSMIT_OBJECT.alc034 = alc034;
  ODA_TRANSMIT_OBJECT.alc031 = alc031; 
  ODA_TRANSMIT_OBJECT.eae007_hlf = eae007_hlf;  
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitconfirm/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

