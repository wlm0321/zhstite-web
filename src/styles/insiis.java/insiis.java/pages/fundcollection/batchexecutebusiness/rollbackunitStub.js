//ODA Generated JavaScript Stub for BatchExecuteBusinessVS.java.rollbackunit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="rollbackunitStub.js"></script>
function rollbackunit(aaz001,aae002,eaz083,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eaz083 = eaz083;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/batchexecutebusiness/RollbackunitAction.do?method=rollbackunit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

