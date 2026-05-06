//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.sendTax
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sendTaxStub.js"></script>
function sendTax(aae002,grid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.grid = grid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/SendTaxAction.do?method=sendTax',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

