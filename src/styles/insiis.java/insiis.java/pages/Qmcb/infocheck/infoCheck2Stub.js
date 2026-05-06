//ODA Generated JavaScript Stub for Qmcb_TradeInfoCheckVS.java.infoCheck2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoCheck2Stub.js"></script>
function infoCheck2(aae144,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae144 = aae144;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/qmcbInfoSelect/InfoCheck2Action.do?method=infoCheck2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

