//ODA Generated JavaScript Stub for RuralRegVS.java.eac001Verify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="eac001VerifyStub.js"></script>
function eac001Verify(eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/ruralreg/Eac001VerifyAction.do?method=eac001Verify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

