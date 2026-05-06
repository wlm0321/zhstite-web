//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getPersonnelNaturalInsuranceInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelNaturalInsuranceInfoStub.js"></script>
function getPersonnelNaturalInsuranceInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetPersonnelNaturalInsuranceInfoAction.do?method=getPersonnelNaturalInsuranceInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

