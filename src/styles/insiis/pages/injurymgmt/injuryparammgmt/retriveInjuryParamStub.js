//ODA Generated JavaScript Stub for InjuryparamVS.java.retriveInjuryParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveInjuryParamStub.js"></script>
function retriveInjuryParam(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryparammgmt/RetriveInjuryParamAction.do?method=retriveInjuryParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

