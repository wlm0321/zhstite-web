//ODA Generated JavaScript Stub for SendCycleMgmVS.java.updateCycle
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updateCycleStub.js"></script>
function updateCycle(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/shortmessageplatform/sendcyclemgm/UpdateCycleAction.do?method=updateCycle',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

