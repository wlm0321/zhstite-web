//ODA Generated JavaScript Stub for OperationGuideQueryVS.java.savePolicy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="savePolicyStub.js"></script>
function savePolicy(benefitAdjustPolicyDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.benefitAdjustPolicyDTO = benefitAdjustPolicyDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/operationguidequery/SavePolicyAction.do?method=savePolicy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

