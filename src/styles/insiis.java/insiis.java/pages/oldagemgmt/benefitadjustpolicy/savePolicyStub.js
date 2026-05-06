//ODA Generated JavaScript Stub for BenefitAdjustPolicyVS.java.savePolicy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="savePolicyStub.js"></script>
function savePolicy(benefitAdjustPolicyDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.benefitAdjustPolicyDTO = benefitAdjustPolicyDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjustpolicy/SavePolicyAction.do?method=savePolicy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

