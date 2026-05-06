//ODA Generated JavaScript Stub for PersoninsurerulesVS.java.getPersonRules
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonRulesStub.js"></script>
function getPersonRules(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetPersonRulesAction.do?method=getPersonRules',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

