//ODA Generated JavaScript Stub for InsureRegVS.java.createAab002
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createAab002Stub.js"></script>
function createAab002(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/CreateAab002Action.do?method=createAab002',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

