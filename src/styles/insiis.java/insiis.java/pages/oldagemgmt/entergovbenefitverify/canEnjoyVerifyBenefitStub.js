//ODA Generated JavaScript Stub for EnterGovBenefitVerifyVS.java.canEnjoyVerifyBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canEnjoyVerifyBenefitStub.js"></script>
function canEnjoyVerifyBenefit(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/entergovbenefitverify/CanEnjoyVerifyBenefitAction.do?method=canEnjoyVerifyBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

