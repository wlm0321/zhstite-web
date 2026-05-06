//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.checkBlack
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBlackStub.js"></script>
function checkBlack(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/CheckBlackAction.do?method=checkBlack',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

