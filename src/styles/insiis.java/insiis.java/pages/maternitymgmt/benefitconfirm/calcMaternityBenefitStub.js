//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.calcMaternityBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcMaternityBenefitStub.js"></script>
function calcMaternityBenefit(aac001,amc026,amc024,amc028,emc001,sum,amc020,amc030,aaz313,ekb020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc026 = amc026;
  ODA_TRANSMIT_OBJECT.amc024 = amc024;
  ODA_TRANSMIT_OBJECT.amc028 = amc028;
  ODA_TRANSMIT_OBJECT.emc001 = emc001;
  ODA_TRANSMIT_OBJECT.sum = sum;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  ODA_TRANSMIT_OBJECT.amc030 = amc030;
  ODA_TRANSMIT_OBJECT.aaz313 = aaz313;
  ODA_TRANSMIT_OBJECT.ekb020 = ekb020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/CalcMaternityBenefitAction.do?method=calcMaternityBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

