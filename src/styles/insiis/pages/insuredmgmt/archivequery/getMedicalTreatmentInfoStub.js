//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getMedicalTreatmentInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalTreatmentInfoStub.js"></script>
function getMedicalTreatmentInfo(aac001,medicalAccountState,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.medicalAccountState = medicalAccountState;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetMedicalTreatmentInfoAction.do?method=getMedicalTreatmentInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

