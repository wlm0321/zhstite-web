//ODA Generated JavaScript Stub for SendCycleMgmVS.java.getSendCycle
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSendCycleStub.js"></script>
function getSendCycle(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/shortmessageplatform/sendcyclemgm/GetSendCycleAction.do?method=getSendCycle',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

