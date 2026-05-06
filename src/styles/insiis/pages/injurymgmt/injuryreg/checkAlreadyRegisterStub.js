//ODA Generated JavaScript Stub for InjuryRegVS.java.checkAlreadyRegister
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAlreadyRegisterStub.js"></script>
function checkAlreadyRegister(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryreg/CheckAlreadyRegisterAction.do?method=checkAlreadyRegister',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

