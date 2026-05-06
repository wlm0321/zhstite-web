//ODA Generated JavaScript Stub for UnemploymentBenefitConfirmVS.java.calcUnemploymentBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
function calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.ajc092 = ajc092;
  ODA_TRANSMIT_OBJECT.ajc059 = ajc059;
  ODA_TRANSMIT_OBJECT.ejc006 = ejc006;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitconfirm/CalcUnemploymentBenefitAction.do?method=calcUnemploymentBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

