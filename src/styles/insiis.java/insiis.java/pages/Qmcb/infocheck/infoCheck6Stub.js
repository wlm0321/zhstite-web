//ODA Generated JavaScript Stub for Qmcb_TradeInfoCheckVS.java.infoCheck6
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoCheck6Stub.js"></script>
function infoCheck6(aae145,aae147b,aae147e,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae145 = aae145;
  ODA_TRANSMIT_OBJECT.aae147b = aae147b;
  ODA_TRANSMIT_OBJECT.aae147e = aae147e;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/qmcbInfoSelect/InfoCheck6Action.do?method=infoCheck6',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

