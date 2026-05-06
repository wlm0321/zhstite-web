//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.isTheBody
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isTheBodyStub.js"></script>
function isTheBody(prrdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/IsTheBodyAction.do?method=isTheBody',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

