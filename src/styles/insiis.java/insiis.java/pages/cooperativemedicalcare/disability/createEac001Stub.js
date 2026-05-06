//ODA Generated JavaScript Stub for DisabilityRegisterVS.java.createEac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createEac001Stub.js"></script>
function createEac001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/disbility/CreateEac001Action.do?method=createEac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

