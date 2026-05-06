//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.selectBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectBenefitStub.js"></script>
function selectBenefit(aac001,amc020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/SelectBenefitAction.do?method=selectBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

