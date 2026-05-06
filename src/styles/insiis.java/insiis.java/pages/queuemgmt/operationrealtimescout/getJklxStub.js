//ODA Generated JavaScript Stub for OperationRealtimeScoutVS.java.getJklx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getJklxStub.js"></script>
function getJklx(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/queuemgmt/operationrealtimescout/GetJklxAction.do?method=getJklx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

