//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.checkJoinInsurance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
function checkJoinInsurance(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/CheckJoinInsuranceAction.do?method=checkJoinInsurance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

