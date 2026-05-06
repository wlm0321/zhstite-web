//ODA Generated JavaScript Stub for ComInsPayVS.java.trial
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="trialStub.js"></script>
function trial(cipDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cipDTO = cipDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/commercialinsurancepay/TrialAction.do?method=trial',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

