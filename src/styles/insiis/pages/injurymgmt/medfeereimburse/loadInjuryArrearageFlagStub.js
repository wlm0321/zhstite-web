//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.loadInjuryArrearageFlag
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadInjuryArrearageFlagStub.js"></script>
function loadInjuryArrearageFlag(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/LoadInjuryArrearageFlagAction.do?method=loadInjuryArrearageFlag',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

