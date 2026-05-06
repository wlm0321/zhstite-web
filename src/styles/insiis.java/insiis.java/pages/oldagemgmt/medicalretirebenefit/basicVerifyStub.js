//ODA Generated JavaScript Stub for MedicalRetireBenefitVS.java.basicVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="basicVerifyStub.js"></script>
function basicVerify(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/medicalretirebenefit/BasicVerifyAction.do?method=basicVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

