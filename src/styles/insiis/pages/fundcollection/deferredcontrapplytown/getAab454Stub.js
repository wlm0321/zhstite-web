//ODA Generated JavaScript Stub for DeferredContrApplyTownVS.java.getAab454
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab454Stub.js"></script>
function getAab454(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredcontrapplytown/GetAab454Action.do?method=getAab454',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

