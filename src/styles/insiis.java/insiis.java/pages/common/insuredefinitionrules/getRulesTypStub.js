//ODA Generated JavaScript Stub for InsureDefinitionRulesVS.java.getRulesTyp
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRulesTypStub.js"></script>
function getRulesTyp(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetRulesTypAction.do?method=getRulesTyp',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

