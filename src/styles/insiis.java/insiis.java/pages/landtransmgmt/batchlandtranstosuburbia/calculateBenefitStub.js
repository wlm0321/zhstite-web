//ODA Generated JavaScript Stub for BatchLandtransToSuburbiaVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(grid,eac061,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid = grid;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/batchlandtranstosuburbia/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

