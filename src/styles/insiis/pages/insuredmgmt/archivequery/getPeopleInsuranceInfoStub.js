//ODA Generated JavaScript Stub for RecordQueryVS.java.getPeopleInsuranceInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPeopleInsuranceInfoStub.js"></script>
function getPeopleInsuranceInfo(aac001,eac070,queryFlag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac070 = eac070;
  ODA_TRANSMIT_OBJECT.queryFlag = queryFlag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetPeopleInsuranceInfoAction.do?method=getPeopleInsuranceInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

