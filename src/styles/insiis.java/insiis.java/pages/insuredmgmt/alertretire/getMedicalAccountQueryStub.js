//ODA Generated JavaScript Stub for UnitsMedicalAccountQueryVS.java.getMedicalAccountQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalAccountQueryStub.js"></script>
function getMedicalAccountQuery(aac001,aaz001,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretire/GetMedicalAccountQueryAction.do?method=getMedicalAccountQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

