//ODA Generated JavaScript Stub for OrgDeferredContrApplyVS.java.getPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonStub.js"></script>
function getPerson(aaz001,aae140,aae041,aae042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/orgdeferredcontrapply/GetPersonAction.do?method=getPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

