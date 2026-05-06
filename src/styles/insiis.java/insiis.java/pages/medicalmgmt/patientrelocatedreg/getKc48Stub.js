//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getKc48
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc48Stub.js"></script>
function getKc48(prrdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.prrdto = prrdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetKc48Action.do?method=getKc48',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

