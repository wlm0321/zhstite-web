//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.sendfinance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sendfinanceStub.js"></script>
function sendfinance(aae002,aaz001,eaz083,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eaz083 = eaz083;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/SendfinanceAction.do?method=sendfinance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

