//ODA Generated JavaScript Stub for Qmcb_TradeInfoCheckVS.java.infoCheck3
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoCheck3Stub.js"></script>
function infoCheck3(aae147b,aae147e,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae147b = aae147b;
  ODA_TRANSMIT_OBJECT.aae147e = aae147e;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/qmcbInfoSelect/InfoCheck3Action.do?method=infoCheck3',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

