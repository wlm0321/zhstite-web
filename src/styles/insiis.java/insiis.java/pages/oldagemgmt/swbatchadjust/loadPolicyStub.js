//ODA Generated JavaScript Stub for SWBatchAdjustVS.java.loadPolicy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadPolicyStub.js"></script>
function loadPolicy(eae022,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae022 = eae022;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/swbatchadjust/LoadPolicyAction.do?method=loadPolicy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

