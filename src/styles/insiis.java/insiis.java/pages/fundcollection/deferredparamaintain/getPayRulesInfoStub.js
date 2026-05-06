//ODA Generated JavaScript Stub for DeferredPayRulesVS.java.getPayRulesInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPayRulesInfoStub.js"></script>
function getPayRulesInfo(aaa121,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredparamaintain/GetPayRulesInfoAction.do?method=getPayRulesInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

