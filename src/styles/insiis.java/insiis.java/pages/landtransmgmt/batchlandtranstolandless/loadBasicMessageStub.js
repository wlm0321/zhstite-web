//ODA Generated JavaScript Stub for BatchLandtransToLandlessVS.java.loadBasicMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicMessageStub.js"></script>
function loadBasicMessage(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/batchlandtranstolandless/LoadBasicMessageAction.do?method=loadBasicMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

