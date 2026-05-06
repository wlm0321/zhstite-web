//ODA Generated JavaScript Stub for BenefitTransInVS.java.calcUnemploymentBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
function calcUnemploymentBenefit(aac001,aae041,aae042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefittransin/CalcUnemploymentBenefitAction.do?method=calcUnemploymentBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

