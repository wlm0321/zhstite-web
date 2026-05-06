//ODA Generated JavaScript Stub for BenefitConfirmVS.java.checkInsurance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInsuranceStub.js"></script>
function checkInsurance(eac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/CheckInsuranceAction.do?method=checkInsurance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

