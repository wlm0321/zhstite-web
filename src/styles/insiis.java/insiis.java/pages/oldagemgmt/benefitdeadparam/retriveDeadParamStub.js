//ODA Generated JavaScript Stub for BenefitDeadParamVS.java.retriveDeadParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveDeadParamStub.js"></script>
function retriveDeadParam(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitdeadparam/RetriveDeadParamAction.do?method=retriveDeadParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

