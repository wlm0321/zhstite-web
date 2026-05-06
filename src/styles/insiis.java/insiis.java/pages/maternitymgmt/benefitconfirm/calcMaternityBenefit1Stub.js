//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.calcMaternityBenefit1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcMaternityBenefit1Stub.js"></script>
function calcMaternityBenefit1(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/CalcMaternityBenefit1Action.do?method=calcMaternityBenefit1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

