//ODA Generated JavaScript Stub for DeferredTransferRulesVS.java.getPayRule
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPayRuleStub.js"></script>
function getPayRule(aaz314,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz314 = aaz314;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredparamaintain/GetPayRuleAction.do?method=getPayRule',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

