//ODA Generated JavaScript Stub for DeferredTransferRulesVS.java.getPayRules
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPayRulesStub.js"></script>
function getPayRules(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredparamaintain/GetPayRulesAction.do?method=getPayRules',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

