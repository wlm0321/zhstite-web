//ODA Generated JavaScript Stub for OldAgInsToEmpPensionVS.java.basicVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="basicVerifyStub.js"></script>
function basicVerify(aac001,aac006,aac004,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.aac004 = aac004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/oldaginstoemppension/BasicVerifyAction.do?method=basicVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

