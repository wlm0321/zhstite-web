//ODA Generated JavaScript Stub for OperationGuideQueryVS.java.deletePolicy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="deletePolicyStub.js"></script>
function deletePolicy(eae022,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae022 = eae022;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/operationguidequery/DeletePolicyAction.do?method=deletePolicy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

