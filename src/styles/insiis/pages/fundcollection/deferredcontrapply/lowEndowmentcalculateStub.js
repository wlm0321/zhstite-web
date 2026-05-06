//ODA Generated JavaScript Stub for LowEndowmentPayVS.java.lowEndowmentcalculate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="lowEndowmentcalculateStub.js"></script>
function lowEndowmentcalculate(grid,aaa121,aaa115,eaa035,eaz133,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid = grid;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aaa115 = aaa115;
  ODA_TRANSMIT_OBJECT.eaa035 = eaa035;
  ODA_TRANSMIT_OBJECT.eaz133 = eaz133;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredcontrapply/LowEndowmentcalculateAction.do?method=lowEndowmentcalculate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

