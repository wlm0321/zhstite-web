//ODA Generated JavaScript Stub for InsureDefinitionRulesVS.java.getRulesByEab014AndAb019
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRulesByEab014AndAb019Stub.js"></script>
function getRulesByEab014AndAb019(eab014,aab019,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab014 = eab014;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetRulesByEab014AndAb019Action.do?method=getRulesByEab014AndAb019',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

