//ODA Generated JavaScript Stub for AlertRetireVS.java.checkTradeRepead
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkTradeRepeadStub.js"></script>
function checkTradeRepead(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/CheckTradeRepeadAction.do?method=checkTradeRepead',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

