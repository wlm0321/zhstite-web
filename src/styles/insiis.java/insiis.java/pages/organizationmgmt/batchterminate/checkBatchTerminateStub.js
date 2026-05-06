//ODA Generated JavaScript Stub for BatchTerminateVS.java.checkBatchTerminate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkBatchTerminateStub.js"></script>
function checkBatchTerminate(ab01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ab01Data = ab01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchterminate/CheckBatchTerminateAction.do?method=checkBatchTerminate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

