//ODA Generated JavaScript Stub for OldAgInsToEmpPensionVS.java.takeCalParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeCalParamStub.js"></script>
function takeCalParam(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/oldaginstoemppension/TakeCalParamAction.do?method=takeCalParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

