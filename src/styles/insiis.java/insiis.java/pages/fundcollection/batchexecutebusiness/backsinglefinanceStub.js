//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.backsinglefinance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="backsinglefinanceStub.js"></script>
function backsinglefinance(aaz001,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/BacksinglefinanceAction.do?method=backsinglefinance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

