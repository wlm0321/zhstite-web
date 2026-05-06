//ODA Generated JavaScript Stub for EnterPauseBenefitConfirmVS.java.calcBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcBenefitStub.js"></script>
function calcBenefit(iaa1Lst,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.iaa1Lst = iaa1Lst;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterpausebenefitconfirm/CalcBenefitAction.do?method=calcBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

