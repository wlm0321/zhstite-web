//ODA Generated JavaScript Stub for DisabilityRegisterVS.java.createAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createAac001Stub.js"></script>
function createAac001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/disbility/CreateAac001Action.do?method=createAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

