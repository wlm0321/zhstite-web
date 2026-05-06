//ODA Generated JavaScript Stub for MedTransoutApply_xsVS.java.checkPersonMedicalInsureState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonMedicalInsureStateStub.js"></script>
function checkPersonMedicalInsureState(aac001,aga001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/medtransoutapply/CheckPersonMedicalInsureStateAction.do?method=checkPersonMedicalInsureState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

