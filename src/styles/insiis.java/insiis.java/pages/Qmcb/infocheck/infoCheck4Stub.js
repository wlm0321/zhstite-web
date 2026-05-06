//ODA Generated JavaScript Stub for Qmcb_TradeInfoCheckVS.java.infoCheck4
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoCheck4Stub.js"></script>
function infoCheck4(aae150b,aae150e,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae150b = aae150b;
  ODA_TRANSMIT_OBJECT.aae150e = aae150e;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/qmcbInfoSelect/InfoCheck4Action.do?method=infoCheck4',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

