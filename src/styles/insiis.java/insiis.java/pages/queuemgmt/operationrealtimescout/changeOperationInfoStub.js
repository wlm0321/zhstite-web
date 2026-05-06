//ODA Generated JavaScript Stub for OperationRealtimeScoutVS.java.changeOperationInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="changeOperationInfoStub.js"></script>
function changeOperationInfo(jklx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.jklx = jklx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/queuemgmt/operationrealtimescout/ChangeOperationInfoAction.do?method=changeOperationInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

