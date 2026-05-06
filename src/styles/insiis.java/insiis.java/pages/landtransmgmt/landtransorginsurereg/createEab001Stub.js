//ODA Generated JavaScript Stub for LandtransOrgInsureRegVS.java.createEab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createEab001Stub.js"></script>
function createEab001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransorginsurereg/CreateEab001Action.do?method=createEab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

