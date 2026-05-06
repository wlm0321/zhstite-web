//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getMedicalDeskAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalDeskAccountInfoStub.js"></script>
function getMedicalDeskAccountInfo(aac001,eke054,ake010beg,ake010end,aka078,aka030,medicalAccountState,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eke054 = eke054;
  ODA_TRANSMIT_OBJECT.ake010beg = ake010beg;
  ODA_TRANSMIT_OBJECT.ake010end = ake010end;
  ODA_TRANSMIT_OBJECT.aka078 = aka078;
  ODA_TRANSMIT_OBJECT.aka030 = aka030;
  ODA_TRANSMIT_OBJECT.medicalAccountState = medicalAccountState;
  
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetMedicalDeskAccountInfoAction.do?method=getMedicalDeskAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

