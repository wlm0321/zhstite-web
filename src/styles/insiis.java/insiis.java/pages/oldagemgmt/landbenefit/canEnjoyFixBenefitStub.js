//ODA Generated JavaScript Stub for LandbenefitVS.java.canEnjoyFixBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
function canEnjoyFixBenefit(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/landbenefit/CanEnjoyFixBenefitAction.do?method=canEnjoyFixBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

