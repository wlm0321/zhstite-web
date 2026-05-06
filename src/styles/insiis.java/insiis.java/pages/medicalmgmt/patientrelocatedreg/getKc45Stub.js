//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getKc45
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc45Stub.js"></script>
function getKc45(prrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetKc45Action.do?method=getKc45',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

