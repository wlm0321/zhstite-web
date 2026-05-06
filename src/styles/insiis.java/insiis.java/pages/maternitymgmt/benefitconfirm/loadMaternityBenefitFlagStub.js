//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.loadMaternityBenefitFlag
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadMaternityBenefitFlagStub.js"></script>
function loadMaternityBenefitFlag(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/LoadMaternityBenefitFlagAction.do?method=loadMaternityBenefitFlag',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

