//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getMedicalAccountListInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalAccountListInfoStub.js"></script>
function getMedicalAccountListInfo(aac001,aae001,aae036beg,aae036end,medicalAccountState,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.aae036beg = aae036beg;
  ODA_TRANSMIT_OBJECT.aae036end = aae036end;
  ODA_TRANSMIT_OBJECT.medicalAccountState = medicalAccountState 
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetMedicalAccountListInfoAction.do?method=getMedicalAccountListInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

