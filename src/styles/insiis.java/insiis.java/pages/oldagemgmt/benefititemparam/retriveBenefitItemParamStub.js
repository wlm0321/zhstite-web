//ODA Generated JavaScript Stub for BenefitItemParamVS.java.retriveBenefitItemParam
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveBenefitItemParamStub.js"></script>
function retriveBenefitItemParam(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefititemparam/RetriveBenefitItemParamAction.do?method=retriveBenefitItemParam',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

