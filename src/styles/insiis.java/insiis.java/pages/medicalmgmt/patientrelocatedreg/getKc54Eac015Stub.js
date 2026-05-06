//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getKc54Eac015
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc54Eac015Stub.js"></script>
function getKc54Eac015(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetKc54Eac015Action.do?method=getKc54Eac015',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

