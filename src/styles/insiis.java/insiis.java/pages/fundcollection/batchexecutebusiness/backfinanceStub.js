//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.backfinance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="backfinanceStub.js"></script>
function backfinance(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/BackfinanceAction.do?method=backfinance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

