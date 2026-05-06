//ODA Generated JavaScript Stub for UnemploymentBenefitConfirmVS.java.calcUnemploymentCheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcUnemploymentCheckStub.js"></script>
function calcUnemploymentCheck(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitconfirm/CalcUnemploymentCheckAction.do?method=calcUnemploymentCheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

