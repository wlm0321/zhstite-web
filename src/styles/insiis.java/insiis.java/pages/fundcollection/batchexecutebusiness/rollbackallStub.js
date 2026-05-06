//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.rollbackall
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="rollbackallStub.js"></script>
function rollbackall(aae002,eaz083,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eaz083 = eaz083;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/RollbackallAction.do?method=rollbackall',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

