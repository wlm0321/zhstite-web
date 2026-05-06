//ODA Generated JavaScript Stub for DeferredContrApplyTownVS.java.getEab014
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEab014Stub.js"></script>
function getEab014(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredcontrapplytown/GetEab014Action.do?method=getEab014',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

