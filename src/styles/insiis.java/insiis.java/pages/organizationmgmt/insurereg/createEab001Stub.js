//ODA Generated JavaScript Stub for InsureRegVS.java.createEab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createEab001Stub.js"></script>
function createEab001(aae044,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/CreateEab001Action.do?method=createEab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

