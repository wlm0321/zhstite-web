//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getHisPatientInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHisPatientInfoStub.js"></script>
function getHisPatientInfo(chrDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.chrDTO = chrDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetHisPatientInfoAction.do?method=getHisPatientInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

