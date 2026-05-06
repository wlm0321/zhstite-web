//ODA Generated JavaScript Stub for InjuryRegVS.java.loadInjuryTimeFlag
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadInjuryTimeFlagStub.js"></script>
function loadInjuryTimeFlag(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryreg/LoadInjuryTimeFlagAction.do?method=loadInjuryTimeFlag',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

