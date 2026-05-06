//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getKc49
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc49Stub.js"></script>
function getKc49(prrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetKc49Action.do?method=getKc49',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

