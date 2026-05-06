//ODA Generated JavaScript Stub for InsureDefinitionRulesVS.java.getRules
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRulesStub.js"></script>
function getRules(eab014,aab019,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab014 = eab014;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetRulesAction.do?method=getRules',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

