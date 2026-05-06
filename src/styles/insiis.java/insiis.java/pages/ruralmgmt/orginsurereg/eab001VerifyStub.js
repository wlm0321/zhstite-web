//ODA Generated JavaScript Stub for OrgInsureRegVS.java.eab001Verify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="eab001VerifyStub.js"></script>
function eab001Verify(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/orginsurereg/Eab001VerifyAction.do?method=eab001Verify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

