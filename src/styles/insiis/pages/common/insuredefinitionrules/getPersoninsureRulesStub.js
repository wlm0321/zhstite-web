//ODA Generated JavaScript Stub for PersoninsurerulesVS.java.getPersoninsureRules
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersoninsureRulesStub.js"></script>
function getPersoninsureRules(eac066,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetPersoninsureRulesAction.do?method=getPersoninsureRules',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

