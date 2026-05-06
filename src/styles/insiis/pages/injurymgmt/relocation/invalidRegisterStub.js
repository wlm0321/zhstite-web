//ODA Generated JavaScript Stub for RelocationVS.java.invalidRegister
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="invalidRegisterStub.js"></script>
function invalidRegister(aa,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aa = aa;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/relocation/InvalidRegisterAction.do?method=invalidRegister',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

