//ODA Generated JavaScript Stub for MedicalRetirebenefitVS.java.basicVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="basicVerifyStub.js"></script>
function basicVerify(sdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sdto = sdto;
  
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalretirebenefit/BasicVerifyAction.do?method=basicVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

