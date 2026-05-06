//ODA Generated JavaScript Stub for PayforespecialoutpacientVS.java.isEspPacient
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isEspPacientStub.js"></script>
function isEspPacient(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialoutpacient/IsEspPacientAction.do?method=isEspPacient',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

