//ODA Generated JavaScript Stub for DependantParamVS.java.retriveDependantParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveDependantParamStub.js"></script>
function retriveDependantParam(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/dependantparammgmt/RetriveDependantParamAction.do?method=retriveDependantParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

