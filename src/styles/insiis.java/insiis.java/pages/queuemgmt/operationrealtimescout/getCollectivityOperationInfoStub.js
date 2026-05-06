//ODA Generated JavaScript Stub for OperationRealtimeScoutVS.java.getCollectivityOperationInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectivityOperationInfoStub.js"></script>
function getCollectivityOperationInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/queuemgmt/operationrealtimescout/GetCollectivityOperationInfoAction.do?method=getCollectivityOperationInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

