//ODA Generated JavaScript Stub for PersonArchiveQueryVS.java.getMedicalAccountByAccountState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalAccountByAccountStateStub.js"></script>
function getMedicalAccountByAccountState(aac001,medicalAccountState,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.medicalAccountState = medicalAccountState;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/nsofz/personarchivequery/GetMedicalAccountByAccountStateAction.do?method=getMedicalAccountByAccountState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

