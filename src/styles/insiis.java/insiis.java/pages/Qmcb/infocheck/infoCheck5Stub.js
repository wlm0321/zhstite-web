//ODA Generated JavaScript Stub for Qmcb_TradeInfoCheckVS.java.infoCheck5
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoCheck5Stub.js"></script>
function infoCheck5(aae145,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae145 = aae145;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/qmcbInfoSelect/InfoCheck5Action.do?method=infoCheck5',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

