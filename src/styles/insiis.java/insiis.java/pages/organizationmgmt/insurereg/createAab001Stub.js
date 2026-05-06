//ODA Generated JavaScript Stub for InsureRegVS.java.createAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createAab001Stub.js"></script>
function createAab001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/CreateAab001Action.do?method=createAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

