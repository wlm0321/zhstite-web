//ODA Generated JavaScript Stub for LandtransToSuburbiaVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(aac001,aaz159,eac070,eac061,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.eac070 = eac070;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtranstosuburbia/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

