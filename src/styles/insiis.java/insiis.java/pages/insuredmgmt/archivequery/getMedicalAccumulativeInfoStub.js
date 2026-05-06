//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getMedicalAccumulativeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalAccumulativeInfoStub.js"></script>
function getMedicalAccumulativeInfo(aac001,year,medicalAccountState,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.year = year;
  ODA_TRANSMIT_OBJECT.medicalAccountState = medicalAccountState;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetMedicalAccumulativeInfoAction.do?method=getMedicalAccumulativeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

