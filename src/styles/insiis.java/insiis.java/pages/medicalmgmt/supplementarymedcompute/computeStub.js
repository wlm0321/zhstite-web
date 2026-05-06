//ODA Generated JavaScript Stub for SupplementaryMedComputeVS.java.compute
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computeStub.js"></script>
function compute(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/supplementarymedcompute/ComputeAction.do?method=compute',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

