//ODA Generated JavaScript Stub for PatientRelocatedRegVS.java.getHisPatientVerifyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHisPatientVerifyInfoStub.js"></script>
function getHisPatientVerifyInfo(chrDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.chrDTO = chrDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/GetHisPatientVerifyInfoAction.do?method=getHisPatientVerifyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

