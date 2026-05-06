//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getEffectAae030
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEffectAae030Stub.js"></script>
function getEffectAae030(aae030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetEffectAae030Action.do?method=getEffectAae030',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

