//ODA Generated JavaScript Stub for UnemploymentReg1VS.java.calcUnemploymentBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
function calcUnemploymentBenefit(aac001,ajc092,ajc059,ejc006,eje002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.ajc092 = ajc092;
  ODA_TRANSMIT_OBJECT.ajc059 = ajc059;
  ODA_TRANSMIT_OBJECT.ejc006 = ejc006;
  ODA_TRANSMIT_OBJECT.eje002 = eje002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg1/CalcUnemploymentBenefitAction.do?method=calcUnemploymentBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

