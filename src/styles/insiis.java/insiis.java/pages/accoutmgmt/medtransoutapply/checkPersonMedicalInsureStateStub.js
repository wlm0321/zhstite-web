//ODA Generated JavaScript Stub for MedTransoutApplyVS.java.checkPersonMedicalInsureState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonMedicalInsureStateStub.js"></script>
function checkPersonMedicalInsureState(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/medtransoutapply/CheckPersonMedicalInsureStateAction.do?method=checkPersonMedicalInsureState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

