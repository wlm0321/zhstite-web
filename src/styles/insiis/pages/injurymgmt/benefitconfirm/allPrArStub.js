//ODA Generated JavaScript Stub for BenefitConfirmVS.java.allPrAr
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="allPrArStub.js"></script>
function allPrAr(alc020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitconfirm/AllPrArAction.do?method=allPrAr',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

