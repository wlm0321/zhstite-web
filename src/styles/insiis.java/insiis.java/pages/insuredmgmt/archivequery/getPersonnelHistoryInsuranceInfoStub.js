//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getPersonnelHistoryInsuranceInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelHistoryInsuranceInfoStub.js"></script>
function getPersonnelHistoryInsuranceInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetPersonnelHistoryInsuranceInfoAction.do?method=getPersonnelHistoryInsuranceInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

