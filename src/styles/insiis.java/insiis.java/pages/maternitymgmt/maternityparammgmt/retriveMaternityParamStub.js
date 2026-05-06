//ODA Generated JavaScript Stub for MaternityParamVS.java.retriveMaternityParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveMaternityParamStub.js"></script>
function retriveMaternityParam(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/maternityparammgmt/RetriveMaternityParamAction.do?method=retriveMaternityParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

