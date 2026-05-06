//ODA Generated JavaScript Stub for Qmcb_TradeInfoCheckVS.java.infoCheck1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="infoCheck1Stub.js"></script>
function infoCheck1(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/qmcbInfoSelect/InfoCheck1Action.do?method=infoCheck1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

