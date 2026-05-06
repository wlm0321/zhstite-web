//ODA Generated JavaScript Stub for InsureDefinitionRulesVS.java.getSpecialLogo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSpecialLogoStub.js"></script>
function getSpecialLogo(aaz289,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetSpecialLogoAction.do?method=getSpecialLogo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

